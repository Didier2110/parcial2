package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.dto.ProjectDto;
import com.SIGPROD.app.model.*;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.TaskService;
import com.SIGPROD.app.service.UserService;
import com.SIGPROD.app.service.UserStoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final UserService userService;
    private final TaskService taskService;
    private final UserStoryService userStoryService;

    @Autowired
    public ProjectController(ProjectService projectService, UserService userService,
                             TaskService taskService, UserStoryService userStoryService) {
        this.projectService = projectService;
        this.userService = userService;
        this.taskService = taskService;
        this.userStoryService = userStoryService;
    }

    @GetMapping
    public String listProjects(Model model, Authentication auth) {
        String email = auth.getName();
        User currentUser = userService.findByEmail(email).orElseThrow();
        boolean isAdmin = hasRole(auth, "ROLE_ADMIN");
        boolean isPM = hasRole(auth, "ROLE_PROJECT_MANAGER");

        List<Project> projects = (isAdmin || isPM)
                ? projectService.findAll()
                : projectService.findProjectsForUser(currentUser.getId());

        model.addAttribute("projects", projects);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("isAdminOrPM", isAdmin || isPM);
        model.addAttribute("statuses", ProjectStatus.values());
        return "projects/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public String newProjectForm(Model model) {
        model.addAttribute("projectDto", new ProjectDto());
        model.addAttribute("metodologias", List.of("SCRUM", "KANBAN", "CASCADA"));
        model.addAttribute("statuses", ProjectStatus.values());
        model.addAttribute("users", userService.findActive());
        model.addAttribute("editMode", false);
        return "projects/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public String createProject(@Valid @ModelAttribute("projectDto") ProjectDto dto,
                                BindingResult result,
                                Authentication auth,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("metodologias", List.of("SCRUM", "KANBAN", "CASCADA"));
            model.addAttribute("statuses", ProjectStatus.values());
            model.addAttribute("users", userService.findActive());
            model.addAttribute("editMode", false);
            return "projects/form";
        }
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();
        Project created = projectService.create(dto, currentUser.getId());
        redirectAttributes.addFlashAttribute("successMsg",
                "Proyecto '" + created.getNombre() + "' creado exitosamente.");
        return "redirect:/projects";
    }

    @GetMapping("/{id}")
    public String viewProject(@PathVariable String id, Model model, Authentication auth) {
        Project project = projectService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado: " + id));
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();

        model.addAttribute("project", project);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("tasks", taskService.findByProject(id));
        model.addAttribute("stories", userStoryService.findByProject(id));
        model.addAttribute("teamMembers", project.getMiembrosIds().stream()
                .map(uid -> userService.findById(uid).orElse(null))
                .filter(u -> u != null).toList());
        model.addAttribute("taskStatuses", TaskStatus.values());
        model.addAttribute("doneCount", taskService.countByProjectAndStatus(id, TaskStatus.DONE));
        model.addAttribute("totalTasks", taskService.countByProject(id));
        return "projects/detail";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public String editProjectForm(@PathVariable String id, Model model) {
        Project project = projectService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado: " + id));
        ProjectDto dto = new ProjectDto();
        dto.setNombre(project.getNombre());
        dto.setDescripcion(project.getDescripcion());
        dto.setCliente(project.getCliente());
        dto.setFechaInicio(project.getFechaInicio());
        dto.setFechaFin(project.getFechaFin());
        dto.setPresupuesto(project.getPresupuesto());
        dto.setMetodologia(project.getMetodologia());
        dto.setEstado(project.getEstado());
        dto.setProductOwnerId(project.getProductOwnerId());
        dto.setProjectManagerId(project.getProjectManagerId());

        model.addAttribute("projectDto", dto);
        model.addAttribute("projectId", id);
        model.addAttribute("metodologias", List.of("SCRUM", "KANBAN", "CASCADA"));
        model.addAttribute("statuses", ProjectStatus.values());
        model.addAttribute("users", userService.findActive());
        model.addAttribute("editMode", true);
        return "projects/form";
    }

    @PostMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public String updateProject(@PathVariable String id,
                                @Valid @ModelAttribute("projectDto") ProjectDto dto,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("projectId", id);
            model.addAttribute("metodologias", List.of("SCRUM", "KANBAN", "CASCADA"));
            model.addAttribute("statuses", ProjectStatus.values());
            model.addAttribute("users", userService.findActive());
            model.addAttribute("editMode", true);
            return "projects/form";
        }
        projectService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMsg", "Proyecto actualizado exitosamente.");
        return "redirect:/projects/" + id;
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProject(@PathVariable String id, RedirectAttributes redirectAttributes) {
        projectService.delete(id);
        redirectAttributes.addFlashAttribute("successMsg", "Proyecto eliminado.");
        return "redirect:/projects";
    }

    private boolean hasRole(Authentication auth, String role) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(role));
    }
}

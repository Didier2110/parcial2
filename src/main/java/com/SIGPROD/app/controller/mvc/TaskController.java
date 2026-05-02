package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.model.*;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.TaskService;
import com.SIGPROD.app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final ProjectService projectService;
    private final UserService userService;

    @Autowired
    public TaskController(TaskService taskService, ProjectService projectService, UserService userService) {
        this.taskService = taskService;
        this.projectService = projectService;
        this.userService = userService;
    }

    @GetMapping
    public String listTasks(Model model, Authentication auth,
                            @RequestParam(required = false) String proyectoId,
                            @RequestParam(required = false) TaskStatus estado) {
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();
        boolean isAdmin = hasRole(auth, "ROLE_ADMIN");
        boolean isPM = hasRole(auth, "ROLE_PROJECT_MANAGER");

        java.util.List<Task> tasks;
        if (proyectoId != null && !proyectoId.isBlank()) {
            tasks = (estado != null)
                    ? taskService.findByProject(proyectoId).stream()
                        .filter(t -> t.getEstado() == estado).toList()
                    : taskService.findByProject(proyectoId);
        } else if (isAdmin || isPM) {
            tasks = taskService.findAll();
        } else {
            tasks = taskService.findByAssignee(currentUser.getId());
        }

        model.addAttribute("tasks", tasks);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("types", TaskType.values());
        model.addAttribute("selectedProyectoId", proyectoId);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("todoTasks", filterByStatus(tasks, TaskStatus.TODO));
        model.addAttribute("inProgressTasks", filterByStatus(tasks, TaskStatus.IN_PROGRESS));
        model.addAttribute("codeReviewTasks", filterByStatus(tasks, TaskStatus.CODE_REVIEW));
        model.addAttribute("testingTasks", filterByStatus(tasks, TaskStatus.TESTING));
        model.addAttribute("blockedTasks", filterByStatus(tasks, TaskStatus.BLOCKED));
        model.addAttribute("doneTasks", filterByStatus(tasks, TaskStatus.DONE));
        return "tasks/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER', 'BACKEND_DEV', 'FRONTEND_DEV', 'QA_ENGINEER')")
    public String newTaskForm(Model model,
                              @RequestParam(required = false) String proyectoId) {
        Task task = new Task();
        task.setProyectoId(proyectoId);
        model.addAttribute("task", task);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("users", userService.findActive());
        model.addAttribute("types", TaskType.values());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("editMode", false);
        return "tasks/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER', 'BACKEND_DEV', 'FRONTEND_DEV', 'QA_ENGINEER')")
    public String createTask(@Valid @ModelAttribute("task") Task task,
                             BindingResult result,
                             Authentication auth,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("projects", projectService.findAll());
            model.addAttribute("users", userService.findActive());
            model.addAttribute("types", TaskType.values());
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("priorities", Priority.values());
            model.addAttribute("editMode", false);
            return "tasks/form";
        }
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();
        task.setCreadoPorId(currentUser.getId());
        // Set assignee name if assignee id is provided
        if (task.getAsignadoAId() != null && !task.getAsignadoAId().isBlank()) {
            userService.findById(task.getAsignadoAId())
                    .ifPresent(u -> task.setAsignadoANombre(u.getNombreCompleto()));
        }
        taskService.create(task);
        redirectAttributes.addFlashAttribute("successMsg", "Tarea creada exitosamente.");
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/edit")
    public String editTaskForm(@PathVariable String id, Model model) {
        Task task = taskService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada: " + id));
        model.addAttribute("task", task);
        model.addAttribute("taskId", id);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("users", userService.findActive());
        model.addAttribute("types", TaskType.values());
        model.addAttribute("statuses", TaskStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("editMode", true);
        return "tasks/form";
    }

    @PostMapping("/{id}/edit")
    public String updateTask(@PathVariable String id,
                             @Valid @ModelAttribute("task") Task task,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("taskId", id);
            model.addAttribute("projects", projectService.findAll());
            model.addAttribute("users", userService.findActive());
            model.addAttribute("types", TaskType.values());
            model.addAttribute("statuses", TaskStatus.values());
            model.addAttribute("priorities", Priority.values());
            model.addAttribute("editMode", true);
            return "tasks/form";
        }
        if (task.getAsignadoAId() != null && !task.getAsignadoAId().isBlank()) {
            userService.findById(task.getAsignadoAId())
                    .ifPresent(u -> task.setAsignadoANombre(u.getNombreCompleto()));
        }
        taskService.update(id, task);
        redirectAttributes.addFlashAttribute("successMsg", "Tarea actualizada exitosamente.");
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable String id,
                               @RequestParam TaskStatus estado,
                               RedirectAttributes redirectAttributes) {
        taskService.updateStatus(id, estado);
        redirectAttributes.addFlashAttribute("successMsg", "Estado actualizado.");
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public String deleteTask(@PathVariable String id, RedirectAttributes redirectAttributes) {
        taskService.delete(id);
        redirectAttributes.addFlashAttribute("successMsg", "Tarea eliminada.");
        return "redirect:/tasks";
    }

    private boolean hasRole(Authentication auth, String role) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(role));
    }

    private java.util.List<Task> filterByStatus(java.util.List<Task> tasks, TaskStatus status) {
        if (tasks == null) {
            return java.util.List.of();
        }
        return tasks.stream()
                .filter(task -> task.getEstado() == status)
                .toList();
    }
}

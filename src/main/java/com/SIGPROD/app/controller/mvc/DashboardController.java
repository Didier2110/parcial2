package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.model.*;
import com.SIGPROD.app.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final UserService userService;
    private final ProjectService projectService;
    private final TaskService taskService;
    private final UserStoryService userStoryService;
    private final RequirementService requirementService;

    @Autowired
    public DashboardController(UserService userService, ProjectService projectService,
                               TaskService taskService, UserStoryService userStoryService,
                               RequirementService requirementService) {
        this.userService = userService;
        this.projectService = projectService;
        this.taskService = taskService;
        this.userStoryService = userStoryService;
        this.requirementService = requirementService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Authentication auth, Model model) {
        String email = auth.getName();
        User currentUser = userService.findByEmail(email).orElseThrow();
        String role = getRole(auth);

        model.addAttribute("currentUser", currentUser);
        model.addAttribute("role", role);

        // Stats comunes
        model.addAttribute("totalProyectos", projectService.count());
        model.addAttribute("totalUsuarios", userService.count());
        model.addAttribute("totalHistorias", userStoryService.findAll().size());
        model.addAttribute("totalRequisitos", requirementService.findAll().size());

        switch (role) {
            case "ROLE_ADMIN" -> loadAdminDashboard(model);
            case "ROLE_PRODUCT_OWNER" -> loadProductOwnerDashboard(model, currentUser);
            case "ROLE_PROJECT_MANAGER" -> loadProjectManagerDashboard(model, currentUser);
            case "ROLE_ANALYST" -> loadAnalystDashboard(model, currentUser);
            case "ROLE_FRONTEND_DEV" -> loadDevDashboard(model, currentUser, TaskType.FRONTEND);
            case "ROLE_BACKEND_DEV" -> loadDevDashboard(model, currentUser, TaskType.BACKEND);
            case "ROLE_QA_ENGINEER" -> loadQaDashboard(model, currentUser);
            case "ROLE_DEVOPS_ENGINEER" -> loadDevopsDashboard(model, currentUser);
            default -> loadGenericDashboard(model, currentUser);
        }

        return "dashboard";
    }

    private void loadAdminDashboard(Model model) {
        model.addAttribute("allUsers", userService.findAll());
        model.addAttribute("allProjects", projectService.findAll());
        model.addAttribute("recentProjects", projectService.findAll().stream().limit(5).toList());
    }

    private void loadProductOwnerDashboard(Model model, User user) {
        List<Project> myProjects = projectService.findProjectsForUser(user.getId());
        model.addAttribute("myProjects", myProjects);
        if (!myProjects.isEmpty()) {
            String pid = myProjects.get(0).getId();
            model.addAttribute("pendingAcceptance",
                    userStoryService.findPendingAcceptance(pid));
            model.addAttribute("backlogStories",
                    userStoryService.findByProjectAndStatus(pid, UserStoryStatus.BACKLOG));
            model.addAttribute("totalHistorias", userStoryService.countByProject(pid));
            model.addAttribute("aceptadas",
                    userStoryService.countByProjectAndStatus(pid, UserStoryStatus.ACEPTADO));
        }
        model.addAttribute("allProjects", myProjects);
    }

    private void loadProjectManagerDashboard(Model model, User user) {
        List<Project> myProjects = projectService.findProjectsForUser(user.getId());
        model.addAttribute("myProjects", myProjects);
        model.addAttribute("activeCount", projectService.countByStatus(ProjectStatus.ACTIVO));
        model.addAttribute("inProgressCount", projectService.countByStatus(ProjectStatus.EN_PROGRESO));
        model.addAttribute("allProjects", myProjects);
    }

    private void loadAnalystDashboard(Model model, User user) {
        List<Project> myProjects = projectService.findAll();
        model.addAttribute("allProjects", myProjects);
        if (!myProjects.isEmpty()) {
            String pid = myProjects.get(0).getId();
            model.addAttribute("requirements", requirementService.findByProject(pid));
            model.addAttribute("totalRequisitos", requirementService.countByProject(pid));
        }
    }

    private void loadDevDashboard(Model model, User user, TaskType tipo) {
        List<Task> myTasks = taskService.findByAssignee(user.getId());
        model.addAttribute("myTasks", myTasks);
        model.addAttribute("pendingTasks", myTasks.stream()
                .filter(t -> t.getEstado() != TaskStatus.DONE).toList());
        model.addAttribute("doneTasks", myTasks.stream()
                .filter(t -> t.getEstado() == TaskStatus.DONE).toList());
        model.addAttribute("allProjects", projectService.findAll());
    }

    private void loadQaDashboard(Model model, User user) {
        List<Task> myTasks = taskService.findByAssignee(user.getId());
        model.addAttribute("myTasks", myTasks);
        model.addAttribute("allProjects", projectService.findAll());
        model.addAttribute("tasksTesting", myTasks.stream()
                .filter(t -> t.getEstado() == TaskStatus.TESTING).toList());
    }

    private void loadDevopsDashboard(Model model, User user) {
        List<Project> projects = projectService.findAll();
        model.addAttribute("allProjects", projects);
        model.addAttribute("activeProjects", projectService.findActiveProjects());
        model.addAttribute("myTasks", taskService.findByAssignee(user.getId()));
    }

    private void loadGenericDashboard(Model model, User user) {
        model.addAttribute("myTasks", taskService.findByAssignee(user.getId()));
        model.addAttribute("allProjects", projectService.findProjectsForUser(user.getId()));
    }

    private String getRole(Authentication auth) {
        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_UNKNOWN");
    }
}

package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.model.*;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.UserService;
import com.SIGPROD.app.service.UserStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/stories")
public class UserStoryController {

    private final UserStoryService userStoryService;
    private final ProjectService projectService;
    private final UserService userService;

    @Autowired
    public UserStoryController(UserStoryService userStoryService, ProjectService projectService, UserService userService) {
        this.userStoryService = userStoryService;
        this.projectService = projectService;
        this.userService = userService;
    }

    @GetMapping
    public String listStories(Model model,
                              @RequestParam(required = false) String proyectoId) {
        java.util.List<UserStory> stories = (proyectoId != null && !proyectoId.isBlank())
                ? userStoryService.findByProject(proyectoId)
                : userStoryService.findAll();
        model.addAttribute("stories", stories);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("selectedProyectoId", proyectoId);
        model.addAttribute("moscowValues", MoscowPriority.values());
        model.addAttribute("storyStatuses", UserStoryStatus.values());
        return "stories/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER', 'PROJECT_MANAGER')")
    public String newStoryForm(Model model,
                               @RequestParam(required = false) String proyectoId) {
        UserStory story = new UserStory();
        story.setProyectoId(proyectoId);
        model.addAttribute("story", story);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("moscowValues", MoscowPriority.values());
        model.addAttribute("storyStatuses", UserStoryStatus.values());
        model.addAttribute("editMode", false);
        return "stories/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER', 'PROJECT_MANAGER')")
    public String createStory(@ModelAttribute("story") UserStory story,
                              Authentication auth,
                              RedirectAttributes redirectAttributes) {
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();
        story.setCreadoPorId(currentUser.getId());
        userStoryService.create(story);
        redirectAttributes.addFlashAttribute("successMsg", "Historia de usuario creada exitosamente.");
        return "redirect:/stories";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER', 'PROJECT_MANAGER')")
    public String editStoryForm(@PathVariable String id, Model model) {
        UserStory story = userStoryService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Historia no encontrada: " + id));
        model.addAttribute("story", story);
        model.addAttribute("storyId", id);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("moscowValues", MoscowPriority.values());
        model.addAttribute("storyStatuses", UserStoryStatus.values());
        model.addAttribute("editMode", true);
        return "stories/form";
    }

    @PostMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER', 'PROJECT_MANAGER')")
    public String updateStory(@PathVariable String id,
                              @ModelAttribute("story") UserStory story,
                              RedirectAttributes redirectAttributes) {
        userStoryService.update(id, story);
        redirectAttributes.addFlashAttribute("successMsg", "Historia actualizada exitosamente.");
        return "redirect:/stories";
    }

    @PostMapping("/{id}/accept")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER')")
    public String acceptStory(@PathVariable String id,
                              @RequestParam(required = false) String observaciones,
                              RedirectAttributes redirectAttributes) {
        userStoryService.acceptStory(id, observaciones);
        redirectAttributes.addFlashAttribute("successMsg", "Historia ACEPTADA.");
        return "redirect:/stories";
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER')")
    public String rejectStory(@PathVariable String id,
                              @RequestParam(required = false) String observaciones,
                              RedirectAttributes redirectAttributes) {
        userStoryService.rejectStory(id, observaciones);
        redirectAttributes.addFlashAttribute("warningMsg", "Historia RECHAZADA.");
        return "redirect:/stories";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'PRODUCT_OWNER')")
    public String deleteStory(@PathVariable String id, RedirectAttributes redirectAttributes) {
        userStoryService.delete(id);
        redirectAttributes.addFlashAttribute("successMsg", "Historia eliminada.");
        return "redirect:/stories";
    }
}

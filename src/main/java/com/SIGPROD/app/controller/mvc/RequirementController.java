package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.model.*;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.RequirementService;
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
@RequestMapping("/requirements")
public class RequirementController {

    private final RequirementService requirementService;
    private final ProjectService projectService;
    private final UserService userService;

    @Autowired
    public RequirementController(RequirementService requirementService, ProjectService projectService, UserService userService) {
        this.requirementService = requirementService;
        this.projectService = projectService;
        this.userService = userService;
    }

    @GetMapping
    public String listRequirements(Model model,
                                   @RequestParam(required = false) String proyectoId,
                                   Authentication auth) {
        java.util.List<Requirement> reqs = (proyectoId != null && !proyectoId.isBlank())
                ? requirementService.findByProject(proyectoId)
                : requirementService.findAll();
        model.addAttribute("requirements", reqs);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("selectedProyectoId", proyectoId);
        model.addAttribute("types", RequirementType.values());
        model.addAttribute("statuses", RequirementStatus.values());
        return "requirements/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'PROJECT_MANAGER')")
    public String newRequirementForm(Model model,
                                     @RequestParam(required = false) String proyectoId) {
        Requirement req = new Requirement();
        req.setProyectoId(proyectoId);
        model.addAttribute("requirement", req);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("types", RequirementType.values());
        model.addAttribute("modulos", ModuloSistema.values());
        model.addAttribute("statuses", RequirementStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("editMode", false);
        return "requirements/form";
    }

    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'PROJECT_MANAGER')")
    public String createRequirement(@Valid @ModelAttribute("requirement") Requirement req,
                                    BindingResult result,
                                    Authentication auth,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("projects", projectService.findAll());
            model.addAttribute("types", RequirementType.values());
            model.addAttribute("modulos", ModuloSistema.values());
            model.addAttribute("statuses", RequirementStatus.values());
            model.addAttribute("priorities", Priority.values());
            model.addAttribute("editMode", false);
            return "requirements/form";
        }
        User currentUser = userService.findByEmail(auth.getName()).orElseThrow();
        req.setCreadoPorId(currentUser.getId());
        req.setAnalistaId(currentUser.getId());
        requirementService.create(req);
        redirectAttributes.addFlashAttribute("successMsg", "Requisito creado exitosamente.");
        return "redirect:/requirements";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'PROJECT_MANAGER')")
    public String editRequirementForm(@PathVariable String id, Model model) {
        Requirement req = requirementService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Requisito no encontrado: " + id));
        model.addAttribute("requirement", req);
        model.addAttribute("reqId", id);
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("types", RequirementType.values());
        model.addAttribute("modulos", ModuloSistema.values());
        model.addAttribute("statuses", RequirementStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("editMode", true);
        return "requirements/form";
    }

    @PostMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'PROJECT_MANAGER')")
    public String updateRequirement(@PathVariable String id,
                                    @Valid @ModelAttribute("requirement") Requirement req,
                                    BindingResult result,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("reqId", id);
            model.addAttribute("projects", projectService.findAll());
            model.addAttribute("types", RequirementType.values());
            model.addAttribute("modulos", ModuloSistema.values());
            model.addAttribute("statuses", RequirementStatus.values());
            model.addAttribute("priorities", Priority.values());
            model.addAttribute("editMode", true);
            return "requirements/form";
        }
        requirementService.update(id, req);
        redirectAttributes.addFlashAttribute("successMsg", "Requisito actualizado exitosamente.");
        return "redirect:/requirements";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public String deleteRequirement(@PathVariable String id, RedirectAttributes redirectAttributes) {
        requirementService.delete(id);
        redirectAttributes.addFlashAttribute("successMsg", "Requisito eliminado.");
        return "redirect:/requirements";
    }
}

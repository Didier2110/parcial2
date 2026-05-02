package com.SIGPROD.app.controller.mvc;

import com.SIGPROD.app.dto.UserDto;
import com.SIGPROD.app.model.RoleEnum;
import com.SIGPROD.app.service.AuditService;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final ProjectService projectService;
    private final AuditService auditService;

    @Autowired
    public AdminController(UserService userService, ProjectService projectService, AuditService auditService) {
        this.userService = userService;
        this.projectService = projectService;
        this.auditService = auditService;
    }

    @GetMapping
    public String adminDashboard(Model model) {
        var recentLogs = auditService.findRecent();
        var users = userService.findAll();
        model.addAttribute("totalUsers", userService.count());
        model.addAttribute("totalProjects", projectService.count());
        model.addAttribute("activeUsers", userService.findActive().size());
        model.addAttribute("auditCount", recentLogs.size());
        model.addAttribute("recentLogs", recentLogs);
        model.addAttribute("recentUsers", users.stream().limit(6).toList());
        model.addAttribute("users", users);
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("roles", RoleEnum.values());
        return "admin/users";
    }

    @GetMapping("/users/new")
    public String newUserForm(Model model) {
        model.addAttribute("userDto", new UserDto());
        model.addAttribute("roles", RoleEnum.values());
        model.addAttribute("editMode", false);
        return "admin/user-form";
    }

    @PostMapping("/users/new")
    public String createUser(@Valid @ModelAttribute("userDto") UserDto dto,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            result.rejectValue("password", "NotBlank", "La contraseña es requerida");
        } else if (dto.getPassword().length() < 6) {
            result.rejectValue("password", "Size", "La contraseña debe tener al menos 6 caracteres");
        }
        if (result.hasErrors()) {
            model.addAttribute("roles", RoleEnum.values());
            model.addAttribute("editMode", false);
            return "admin/user-form";
        }
        try {
            userService.register(dto);
            redirectAttributes.addFlashAttribute("successMsg", "Usuario creado exitosamente.");
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("roles", RoleEnum.values());
            model.addAttribute("editMode", false);
            return "admin/user-form";
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/users/{id}/edit")
    public String editUserForm(@PathVariable String id, Model model) {
        var user = userService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        UserDto dto = new UserDto();
        dto.setNombre(user.getNombre());
        dto.setApellido(user.getApellido());
        dto.setCorreo(user.getCorreo());
        dto.setTelefono(user.getTelefono());
        dto.setRol(user.getRol());
        model.addAttribute("userDto", dto);
        model.addAttribute("userId", id);
        model.addAttribute("roles", RoleEnum.values());
        model.addAttribute("editMode", true);
        return "admin/user-form";
    }

    @PostMapping("/users/{id}/edit")
    public String updateUser(@PathVariable String id,
                             @Valid @ModelAttribute("userDto") UserDto dto,
                             BindingResult result,
                             @RequestParam(required = false) String confirmPassword,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        // Validar contraseña si se proporciona
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            if (dto.getPassword().length() < 6) {
                result.rejectValue("password", "Size", "La contraseña debe tener al menos 6 caracteres");
            }
            if (confirmPassword == null || !dto.getPassword().equals(confirmPassword)) {
                result.rejectValue("password", "Mismatch", "Las contraseñas no coinciden");
            }
        }
        
        if (result.hasErrors()) {
            model.addAttribute("userId", id);
            model.addAttribute("roles", RoleEnum.values());
            model.addAttribute("editMode", true);
            return "admin/user-form";
        }
        userService.update(id, dto);
        redirectAttributes.addFlashAttribute("successMsg", "Usuario actualizado exitosamente.");
        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/toggle")
    public String toggleUserActive(@PathVariable String id, RedirectAttributes redirectAttributes) {
        userService.toggleActive(id);
        redirectAttributes.addFlashAttribute("successMsg", "Estado del usuario actualizado.");
        return "redirect:/admin/users";
    }

    @GetMapping("/audit")
    public String auditLogs(Model model) {
        model.addAttribute("logs", auditService.findRecent());
        return "admin/audit";
    }
}

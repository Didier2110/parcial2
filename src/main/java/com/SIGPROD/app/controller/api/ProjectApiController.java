package com.SIGPROD.app.controller.api;

import com.SIGPROD.app.dto.ApiResponse;
import com.SIGPROD.app.dto.ProjectDto;
import com.SIGPROD.app.model.Project;
import com.SIGPROD.app.model.ProjectStatus;
import com.SIGPROD.app.service.ProjectService;
import com.SIGPROD.app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectApiController {

    private final ProjectService projectService;
    private final UserService userService;

    @Autowired
    public ProjectApiController(ProjectService projectService, UserService userService) {
        this.projectService = projectService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Project>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(projectService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Project>> getById(@PathVariable String id) {
        return projectService.findById(id)
                .map(p -> ResponseEntity.ok(ApiResponse.ok(p)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Proyecto no encontrado: " + id)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Project>>> getByStatus(@PathVariable ProjectStatus status) {
        return ResponseEntity.ok(ApiResponse.ok(projectService.findByStatus(status)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public ResponseEntity<ApiResponse<Project>> create(@Valid @RequestBody ProjectDto dto,
                                                        Authentication auth) {
        var user = userService.findByEmail(auth.getName()).orElseThrow();
        Project created = projectService.create(dto, user.getId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Proyecto creado exitosamente", created));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public ResponseEntity<ApiResponse<Project>> update(@PathVariable String id,
                                                        @Valid @RequestBody ProjectDto dto) {
        try {
            Project updated = projectService.update(id, dto);
            return ResponseEntity.ok(ApiResponse.ok("Proyecto actualizado", updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> updateStatus(@PathVariable String id,
                                                           @RequestParam ProjectStatus status) {
        projectService.updateStatus(id, status);
        return ResponseEntity.ok(ApiResponse.ok("Estado actualizado", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        projectService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Proyecto eliminado", null));
    }
}

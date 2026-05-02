package com.SIGPROD.app.controller.api;

import com.SIGPROD.app.dto.ApiResponse;
import com.SIGPROD.app.model.Task;
import com.SIGPROD.app.model.TaskStatus;
import com.SIGPROD.app.service.TaskService;
import com.SIGPROD.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskApiController {

    private final TaskService taskService;
    private final UserService userService;

    @Autowired
    public TaskApiController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Task>>> getAll(
            @RequestParam(required = false) String proyectoId) {
        List<Task> tasks = (proyectoId != null && !proyectoId.isBlank())
                ? taskService.findByProject(proyectoId)
                : taskService.findAll();
        return ResponseEntity.ok(ApiResponse.ok(tasks));
    }

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<Task>>> getMyTasks(Authentication auth) {
        var user = userService.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(ApiResponse.ok(taskService.findByAssignee(user.getId())));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> getById(@PathVariable String id) {
        return taskService.findById(id)
                .map(t -> ResponseEntity.ok(ApiResponse.ok(t)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Tarea no encontrada: " + id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Task>> create(@RequestBody Task task, Authentication auth) {
        var user = userService.findByEmail(auth.getName()).orElseThrow();
        task.setCreadoPorId(user.getId());
        Task created = taskService.create(task);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Tarea creada", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Task>> update(@PathVariable String id,
                                                     @RequestBody Task task) {
        try {
            Task updated = taskService.update(id, task);
            return ResponseEntity.ok(ApiResponse.ok("Tarea actualizada", updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> updateStatus(@PathVariable String id,
                                                           @RequestParam TaskStatus estado) {
        taskService.updateStatus(id, estado);
        return ResponseEntity.ok(ApiResponse.ok("Estado actualizado", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PROJECT_MANAGER')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        taskService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Tarea eliminada", null));
    }
}

package com.exemple.gestionprojetagile.controller;

import com.exemple.gestionprojetagile.dto.Task.TaskRequestDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskUpdateDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskResponseDTO;
import com.exemple.gestionprojetagile.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Ajouter une Task
    @PostMapping
    public ResponseEntity<TaskResponseDTO> ajouter(
            @RequestBody TaskRequestDTO dto) {

        return new ResponseEntity<>(
                taskService.ajouterTask(dto),
                HttpStatus.CREATED
        );
    }

    // Afficher toutes les Tasks
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> afficherTous() {

        return ResponseEntity.ok(
                taskService.afficherTasks()
        );
    }

    // Chercher une Task par ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> chercher(@PathVariable Long id) {

        return ResponseEntity.ok(
                taskService.chercherTask(id)
        );
    }

    // Modifier une Task
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> modifier(
            @PathVariable Long id,
            @RequestBody TaskUpdateDTO dto) {

        return ResponseEntity.ok(
                taskService.modifierTask(id, dto)
        );
    }

    // Supprimer une Task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        taskService.supprimerTask(id);

        return ResponseEntity.noContent().build();
    }
}

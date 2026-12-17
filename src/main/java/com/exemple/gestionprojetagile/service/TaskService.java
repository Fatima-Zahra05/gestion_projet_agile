
package com.exemple.gestionprojetagile.service;

import com.exemple.gestionprojetagile.dto.Task.TaskRequestDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskUpdateDTO;
import com.exemple.gestionprojetagile.dto.Task.TaskResponseDTO;

import com.exemple.gestionprojetagile.entity.Task;
import com.exemple.gestionprojetagile.entity.UserStory;
import com.exemple.gestionprojetagile.entity.SprintBacklog;
import com.exemple.gestionprojetagile.entity.Utilisateur;

import com.exemple.gestionprojetagile.mapper.TaskMapper;

import com.exemple.gestionprojetagile.repository.TaskRepository;
import com.exemple.gestionprojetagile.repository.UserStoryRepository;
import com.exemple.gestionprojetagile.repository.SprintBacklogRepository;
import com.exemple.gestionprojetagile.repository.UtilisateurRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintBacklogRepository sprintBacklogRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final TaskMapper taskMapper;

    public TaskService(
            TaskRepository taskRepository,
            UserStoryRepository userStoryRepository,
            SprintBacklogRepository sprintBacklogRepository,
            UtilisateurRepository utilisateurRepository,
            TaskMapper taskMapper) {

        this.taskRepository = taskRepository;
        this.userStoryRepository = userStoryRepository;
        this.sprintBacklogRepository = sprintBacklogRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.taskMapper = taskMapper;
    }

    // Ajouter une Task
    public TaskResponseDTO ajouterTask(TaskRequestDTO dto) {

        UserStory userStory = userStoryRepository
                .findById(dto.getUserStoryId())
                .orElseThrow(() -> new RuntimeException("UserStory introuvable"));

        SprintBacklog sprintBacklog = sprintBacklogRepository
                .findById(dto.getSprintBacklogId())
                .orElseThrow(() -> new RuntimeException("SprintBacklog introuvable"));

        Utilisateur developpeur = utilisateurRepository
                .findById(dto.getDeveloppeurId())
                .orElseThrow(() -> new RuntimeException("Développeur introuvable"));

        Task task = taskMapper.toEntity(dto, userStory, sprintBacklog, developpeur);

        task = taskRepository.save(task);

        return taskMapper.toResponseDTO(task);
    }

    // Afficher toutes les Tasks
    public List<TaskResponseDTO> afficherTasks() {

        return taskRepository.findAll()
                .stream()
                .map(taskMapper::toResponseDTO)
                .toList();
    }

    // Chercher une Task par ID
    public TaskResponseDTO chercherTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task introuvable"));

        return taskMapper.toResponseDTO(task);
    }

    // Modifier une Task
    public TaskResponseDTO modifierTask(Long id, TaskUpdateDTO dto) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task introuvable"));

        UserStory userStory = userStoryRepository
                .findById(dto.getUserStoryId())
                .orElseThrow(() -> new RuntimeException("UserStory introuvable"));

        SprintBacklog sprintBacklog = sprintBacklogRepository
                .findById(dto.getSprintBacklogId())
                .orElseThrow(() -> new RuntimeException("SprintBacklog introuvable"));

        Utilisateur developpeur = utilisateurRepository
                .findById(dto.getDeveloppeurId())
                .orElseThrow(() -> new RuntimeException("Développeur introuvable"));

        taskMapper.updateEntity(task, dto, userStory, sprintBacklog, developpeur);

        task = taskRepository.save(task);

        return taskMapper.toResponseDTO(task);
    }

    // Supprimer une Task
    public void supprimerTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task introuvable"));

        taskRepository.delete(task);
    }
}

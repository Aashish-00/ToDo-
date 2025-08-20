package com.example.ToDo.Controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.ToDo.Entity.ToDotasks;
import com.example.ToDo.Repository.ToDoRepository;





@RestController
@RequestMapping("/api/tasks")

public class ToDOController{
 
    private final ToDoRepository toDoRepository;

    public ToDOController(ToDoRepository toDoRepository){
            this.toDoRepository = toDoRepository;

    }
    @GetMapping
    public ResponseEntity<List<ToDotasks>> getallTasks() {
        return ResponseEntity.ok(toDoRepository.findAll());
    }
    
    @PostMapping
    public ResponseEntity<ToDotasks> createTasks(@RequestBody ToDotasks task) {
         ToDotasks saved = toDoRepository.save(task);
         return ResponseEntity.created(URI.create("/api/tasks/" + saved.getId())).body(saved);

    }
    @GetMapping("/{id}")
    public ResponseEntity<ToDotasks> getTasksById(@PathVariable Long id) {
        return toDoRepository.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
     }
    
     @PutMapping("/{id}")
     public ResponseEntity<ToDotasks> updateTask(@PathVariable Long id, @RequestBody ToDotasks taskDetails) {
         return toDoRepository.findById(id)
         .map(existingtasks ->{
          existingtasks.setDescription(taskDetails.getDescription());
          existingtasks.setCompleted(taskDetails.isCompleted());
          ToDotasks updated = toDoRepository.save(existingtasks);
          return ResponseEntity.ok(updated);
         }).orElse(ResponseEntity.notFound().build());
     }

@DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteTasks(@PathVariable Long id){
            if (toDoRepository.existsById(id)) {
                toDoRepository.deleteById(id);
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
     }
        
     @GetMapping("/completed")
     public ResponseEntity<List<ToDotasks>> getCompletedTasks() {
         List<ToDotasks> completedTasks = toDoRepository.findByCompletedTrue();
         return ResponseEntity.ok(completedTasks);
     }

     @GetMapping("/pending")
     public ResponseEntity<List<ToDotasks>> getPendingTasks() {
         List<ToDotasks> pendingTasks = toDoRepository.findByCompletedFalse();
         return ResponseEntity.ok(pendingTasks);
     }
}
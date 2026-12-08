package com.portfolio;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@SpringBootApplication
public class TaskApplication {
    public static void main(String[] args) { SpringApplication.run(TaskApplication.class,args); }
}
@RestController
@RequestMapping("/tasks")
class TaskController {
    record Input(@NotBlank @Size(max=200) String title, boolean completed) {}
    record Task(long id,String title,boolean completed) {}
    private final Map<Long,Task> tasks=new ConcurrentHashMap<>();
    private final AtomicLong ids=new AtomicLong();
    @GetMapping List<Task> all(){return tasks.values().stream().sorted(Comparator.comparingLong(Task::id)).toList();}
    @GetMapping("/{id}") Task get(@PathVariable long id){
        Task t=tasks.get(id);
        if(t==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found");
        return t;
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) Task create(@Valid @RequestBody Input input){
        long id=ids.incrementAndGet();
        Task t=new Task(id,input.title(),input.completed());
        tasks.put(id,t); return t;
    }
    @PutMapping("/{id}") Task update(@PathVariable long id,@Valid @RequestBody Input input){
        Task t=tasks.computeIfPresent(id,(key,old)->new Task(key,input.title(),input.completed()));
        if(t==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found");
        return t;
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) void delete(@PathVariable long id){
        if(tasks.remove(id)==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found");
    }
}

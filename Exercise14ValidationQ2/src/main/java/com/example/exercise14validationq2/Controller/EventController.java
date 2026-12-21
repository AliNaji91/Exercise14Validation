package com.example.exercise14validationq2.Controller;

import com.example.exercise14validationq2.API.ApiResponse;
import com.example.exercise14validationq2.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event add successfully"));
    }


    @GetMapping("/get")
    public ResponseEntity<?> display(){
        return ResponseEntity.status(200).body(events);
    }


    @PutMapping("/update/{index}")
    public ResponseEntity<?> update(@PathVariable int index , @RequestBody @Valid Event event , Errors errors){
        if (index < 0 || index >= events.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("Event update successfully"));
    }


    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> delete(@PathVariable int index){
        if (index < 0 || index >= events.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Event delete successfully"));
    }


    @PutMapping("/capacity/{index}/{newcapacity}")
    public ResponseEntity<?> changeCapacity(@PathVariable int index , @PathVariable int newcapacity){
        if (index < 0 || index >= events.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        if (newcapacity <= 25){
            return ResponseEntity.status(400).body("Capacity should be more than 25");
        }
        events.get(index).setCapacity(newcapacity);
        return ResponseEntity.status(200).body(new ApiResponse("Change capacity successfully"));
    }


    @GetMapping("/get/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id){
        for (Event event:events){
            if (event.getId().equals(id)){
                return ResponseEntity.status(200).body(event);
            }
        }
        return ResponseEntity.status(404).body("Event not found");
    }

}
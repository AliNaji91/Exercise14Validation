package com.example.exercise14validationq1.Controller;


import com.example.exercise14validationq1.API.ApiResponse;
import com.example.exercise14validationq1.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/project")
public class ProjectController {


    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/display")
    public ResponseEntity<?> display(){
        return ResponseEntity.status(200).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Project project , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        projects.add(project);
        return ResponseEntity.status(200).body(new ApiResponse("Project added"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> update(@PathVariable int index , @RequestBody @Valid Project project , Errors errors){
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        projects.set(index , project);
        return ResponseEntity.status(200).body("Project updated");
    }


    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> delete(@PathVariable int index){
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        projects.remove(index);
        return ResponseEntity.status(200).body("Project deleted");
    }


    @PutMapping("/status/{index}/{status}")
    public ResponseEntity<?> changeStatus(@PathVariable int index, @PathVariable String status) {
        if (index < 0 || index >= projects.size()) {
            return ResponseEntity.status(400).body("Invalid index");
        }
        if (!status.equals("Not started") &&
                !status.equals("In progress") &&
                !status.equals("Completed")) {

            return ResponseEntity.status(400).body(
                    "Status should be Not Started or In Progress or Completed"
            );
        }
        projects.get(index).setStatus(status);
        return ResponseEntity.status(200).body("Status changed successfully");
    }



    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchByName(@PathVariable String name){
        ArrayList<Project> CompanyName = new ArrayList<>();
        for (Project project : projects){
            if (project.getCompanyName().equalsIgnoreCase(name)){
                CompanyName.add(project);
            }
        }
        return ResponseEntity.status(200).body(CompanyName);
    }


}

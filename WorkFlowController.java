package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/workFlow")
@RequiredArgsConstructor

public class WorkFlowController {

    @Autowired
    private WorkFlowService workFlowService;


    @PostMapping("/create")
    public ResponseEntity<WorkFlow> create(@RequestParam String name, @RequestBody WorkFlowTransection transection){
        WorkFlow wf =  WorkFlowService.createworkFlow(name,transection);
        return ResponseEntity.ok(wf);
    }
    @GetMapping("/all")
    public ResponseEntity<List<WorkFlow>> getAll(){
        return ResponseEntity.ok(workFlowService).getAllworkFlow();
    }
}

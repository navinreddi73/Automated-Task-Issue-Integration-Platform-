package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class IssueLinkController {

    @Autowired
    private IssueLinkService issueLinkService;


    @PostMapping
    public ResponseEntity<IssueLink>create(@RequestBody issueLink link){
        return ResponseEntity.ok(issueLinkService.createLink(link.getSourceId(),link.get))
    }


    @GetMapping("/source/{issuesourceId}")
    public ResponseEntity<List<IssueLink>> getBySource(@PathVariable)


}


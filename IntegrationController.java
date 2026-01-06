package com.dev.project.dev.project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import  com.dev.project.dev.project.IntegrationService;

import java.util.Map;

@RestController
@RequestMapping("/api/integrations")
public class IntegrationController {

    @Autowired
    private IntegrationService integrationService;

    @PostMapping("/github")
    public ResponseEntity<?>processGithubEvent(@RequestHeader("GitHub_Event")String event, RequestBody Map<String,Object>payload){

        System.out.println("GitHub Event Received:"+event);

        integrationService.processGithubEvent(event.toUpperCase(),payload);
        return ResponseEntity.ok("GitHub Event Processed Successfully");

    }

    @PostMapping("/Jenkins")
    public ResponseEntity<?>processJenkinsEvent(@RequestBody Map<String,Object>payload){
        integrationService.processJenkinsEvent(payload);
        return ResponseEntity.ok("JenkinsEvent Processed Successfully");
    }
    @PostMapping("/docker")
    public ResponseEntity<?>processDockerEvent(@RequestBody Map<String,Object>payload){
        System.out.println("Docker Event Received");
        integrationService.precessDockerEvent(payload);
        return ResponseEntity.ok("Docker Event Processed Successfully");
    }
    @PostMapping("/commit")
    public ResponseEntity<?>handleCommit(@RequestParam String message ,@RequestParam String author){
        return ResponseEntity.ok("Commit processed");

    }
    @PostMapping(".pullRequest")
    public ResponseEntity<?>handlePR(@RequestParam String title,@RequestParam String author){
        integrationService.handlePullRequest(title,author);
        return ResponseEntity.ok("Pull request processed");
    }





}

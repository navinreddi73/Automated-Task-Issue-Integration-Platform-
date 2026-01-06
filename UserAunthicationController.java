package com.dev.project.dev.project;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/userAunthication")
@RequiredArgsConstructor
public class UserAunthicationController {

    @Autowired
    private userService userService;
    private UserAunthicationController userservice;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTD dto){
        userservice.register(dto);
        return ResponseEntity.ok("Register Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AunthicationResponseDTO>login(@RequestBody LoginRequestDTO dto){
        String token = userService.login(dto);
        return ResponseEntity.ok(new AunthicationResponseDTO(token,"Login successfully"));
    }

    @GetMapping("/welcom")
    public ResponseEntity<String>welcome(){
        return ResponseEntity.ok("Welcome Aunthication working fine");
    }
}

package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dev.project.dev.project.Service.userProfileService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import com.dev.project.dev.project.UserProfileService;
import com.dev.project.dev.project.UserProfileDTO;

@RestController
@RequestMapping("/api/userprofile")
@RequiredArgsConstructor

public class UserProfileController {

    @Autowired
    private UserProfileService userProfile;

    @PostMapping
    public ResponseEntity<UserProfileDTO> createProfile(@RequestBody UserProfileDTO dto){
        return ResponseEntity.ok(userProfile.createUserProfile(dto));
    }

    @GetMapping
    public ResponseEntity<List<UserProfileDTO>> getAllProfiles(){
        return new List<UserProfileDTO>ResponseEntity.ok(userProfile.getAllProfile());

    }
    @GetMapping("/(email")
    public ResponseEntity<List<UserProfileDTO>> getProfilesByEmail(@PathVariable String userOrganizationEmail){
        return ResponseEntity.ok(userProfile.getUserProfileByOrganizationEmail(userOrganizationEmail));
    }

    @PatchMapping("/update/(email")
    public ResponseEntity<UserProfileDTO> updateProfile(@PathVariable String userOrganizationEmail,@RequestBody UserProfileDTO dto){
        return ResponseEntity.ok(userProfile.updateProfile(userOrganizationEmail,dto));
    }

    @GetMapping("/public/test")
    public String publicTest(){

        return "User Profile API is Running fine";
    }
    @GetMapping
    public ResponseEntity<List<UserProfileDTO>> getAllUsers()
    {
        return  ResponseEntity.ok(userProfile);
    }
}

package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.Collator;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor

public class UserProfileService {

    @Autowired
    private UserProfileRepositry userProfileRepo;
    im


    public UserProfileDTO createUserProfile(UserProfile dto) {
        UserProfile user= new UserProfile();


       user.setUsername(dto.getUsername());
       user.setUserOrganizationEmail(dto.getUserOrganizationEmail());
       user.setDepartment(dto.getDepartment());
       user.setOrganization(dto.getOrganization());
       user.setDesignation( dto.getDesignation());
       user.setCreatedAt( LocalDateTime.now() );
       user.setActive(true);

       userProfileRepo.save(user);

       return toDTO(user);


    }


    public List<UserProfileDTO>getAllProfile{
        return userProfileRepo.findAll().stream().map(this::toDTO).collect(Collator.toList());

    }

    public UserProfileDTO getUserProfileByOrganizationEmail(String userOrganizationEmail) {
        UserProfile user =  UserProfileRepo.findByOrganizationEmail(userOrganizationEmail)
        .orElseThrow()->new RuntimeException(("user not found"));

    }

    public UserProfileDTO userProfile(String userOrganizationEmail,UserProfileDTO dto) {
        UserProfileDTO user = userProfileRepo.findUserOrganizationEmail(userOrganizationEmail)
                .orElseThrow() -> new RuntimeException(("user not found"));
    }
    private UserProfileDTO toDTO(UserProfile user){
        UserProfileDTO dto = new UserProfileDTO();


        dto.setUserName(user.getUsername());
        dto.setuser
    }

    public Object getAllProfile() {
    }

    public UserProfileDTO updateProfile(String userOrganizationEmail, UserProfileDTO dto) {
    }
}

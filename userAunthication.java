package com.dev.project.dev.project;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class userAunthication {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder

    public class LoginRequest {


        private String useremail;
        private String password;

    }
}
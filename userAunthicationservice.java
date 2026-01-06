package com.dev.project.dev.project;

import org.springframework
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.dev.DTD.userRegistrationDTD;
import com.dev.Entity.user;
import com.dev.Enum.user;
import com.dev.Repository.userRepository;

import lombook.RequiredArgsConstructor;

@Service
@requiredArgsConstructor

public class userAunticationService{

}
@Autowired
private userRepositry userRepo;

@Autowired
private BCryptPasswordEncoder passwordEncoder;

public user registet
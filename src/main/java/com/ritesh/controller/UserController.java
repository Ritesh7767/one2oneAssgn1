package com.ritesh.controller;

import com.ritesh.Entity.Address;
import com.ritesh.Entity.Profile;
import com.ritesh.Entity.User;
import com.ritesh.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostConstruct
    public void init(){
//        User ritesh = new User("ritesh");
//
//        Profile riteshProfile = new Profile();
//        riteshProfile.setHobbie("tracking");
//        riteshProfile.setWork("Software Engineer");
//
//        Address riteshAddress = new Address("Virar Road", "Mumbai", "Maharashtra");
//
//        ritesh.setProfile(riteshProfile);
//        riteshProfile.setAddress(riteshAddress);
//
//        userService.saveUserWithProfileAndAddress(ritesh);
//
//        System.out.println("User saved");


        User ritesh = userService.findByUsername("ritesh");
        System.out.println(ritesh);
        userService.removeUserProfile(ritesh);
        System.out.println("Profile removed");
    }
}

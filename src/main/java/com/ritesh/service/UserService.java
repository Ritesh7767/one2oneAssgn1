package com.ritesh.service;

import com.ritesh.Entity.Address;
import com.ritesh.Entity.Profile;
import com.ritesh.Entity.User;
import com.ritesh.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void saveUserWithProfileAndAddress(User user){
        userRepository.save(user);
    }

    public User findByUsername(String name){
        return userRepository.findByUsername(name);
    }

    public User findById(int id){
        return userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User does not exist"));
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public void removeUserProfile(User user){
        user.setProfile(null);
        userRepository.save(user);
    }
}

package com.murilodev.user_register.service;

import com.murilodev.user_register.infra.entities.User;
import com.murilodev.user_register.infra.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user){
        repository.saveAndFlush(user);
    }

    public User getUserById(Integer id){
        return repository.findById(id).orElse(null);
    }

    public User getUserByEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("User not found with email: " + email)
        );
    }

    public void deleteUserByEmail(String email){
        repository.deleteByEmail(email);
    }

    public void updateUserById(Integer id, User user) {
        User existingUser = repository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found with id: " + id)
        );

        User updatedUser = User.builder()
                .email(user.getEmail() != null ? user.getEmail() : existingUser.getEmail())
                .name(user.getName() != null ? user.getName() : existingUser.getName())
                .id(existingUser.getId())
                .build();

        repository.saveAndFlush(updatedUser);
    }
}

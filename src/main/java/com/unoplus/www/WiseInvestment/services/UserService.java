package com.unoplus.www.WiseInvestment.services;

import org.springframework.stereotype.Service;
import com.unoplus.www.WiseInvestment.entities.User;
import com.unoplus.www.WiseInvestment.dtos.CreateUserDTO;
import com.unoplus.www.WiseInvestment.dtos.UpdateUserDTO;
import com.unoplus.www.WiseInvestment.repositories.IUserRepository;

import java.util.UUID;
import java.util.List;
import java.time.Instant;
import java.util.Optional;

@Service
public class UserService {
    private final IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDTO createUserDTO) {
        var entity = new User(
                UUID.randomUUID(),
                createUserDTO.userName(),
                createUserDTO.userEmail(),
                createUserDTO.userPassword(),
                Instant.now(),
                null
        );

        var userSaved = userRepository.save(entity);

        return userSaved.getUserId();
    }

    public Optional<User> getUserById(String userId) {
        return userRepository.findById(UUID.fromString(userId));
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public void updateUserById(String userId, UpdateUserDTO updateUserDTO) {
        var id = UUID.fromString(userId);

        var userEntity = userRepository.findById(id);

        if(userEntity.isPresent()) {
            var user = userEntity.get();

            if(updateUserDTO.userName() != null) {
                user.setUsername(updateUserDTO.userName());
            }

            if(updateUserDTO.userPassword() != null) {
                user.setPassword(updateUserDTO.userPassword());
            }

            userRepository.save(user);
        }
    }

    public void deleteUserById(String userId) {
        var id = UUID.fromString(userId);

        var userExists = userRepository.existsById(id);

        if(userExists) {
            userRepository.deleteById(id);
        }
    }

    public void login(String userId, String userName, String userPassword) {
        var id = UUID.fromString(userId);

        var userExists = userRepository.existsById(id);

        if(userExists) {
            userRepository.findById(id);

        } else {
            System.out.println("User doesn't exists");
        }
    }
}
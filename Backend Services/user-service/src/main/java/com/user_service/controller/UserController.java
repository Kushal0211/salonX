package com.user_service.controller;

import com.user_service.exception.UserException;
import com.user_service.modal.User;
import com.user_service.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/users")
public class UserController {

    @Autowired
    public UserRepository userRepository;

    @PostMapping()
    public User createUser(@RequestBody @Valid User user){
        User user1 = userRepository.save(user);
        return user1;
    }

    @GetMapping()
    public List<User> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) throws Exception {
        Optional<User> opt =  userRepository.findById(id);
        if(opt.isPresent()){
            return opt.get();
        }
        throw new UserException("User with this id is not  found");
    }

    @PutMapping("/{id}")
    public User updateUser(@RequestBody User user, @PathVariable Long id) throws Exception {
        Optional<User> opt = userRepository.findById((id));
        if(opt.isEmpty()){
            throw new Exception("user not found");
        }

        User existingUser = new User();
        existingUser.setId(opt.get().getId());
        existingUser.setRole(user.getRole());
        existingUser.setMobile(user.getMobile());
        existingUser.setFullName(user.getFullName());
        existingUser.setEmail(user.getEmail());

        User updatedUser = userRepository.save(existingUser);

        return updatedUser;
    }
}

package com.ecommerce.user.services;

import com.ecommerce.user.models.User;
import com.ecommerce.user.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public List<User> getAll(){
        return userRepo.findAll();
    }


}


package com.finance.dashboard.service;

import com.finance.dashboard.entity.User;
import com.finance.dashboard.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo){
        this.repo=repo;
    }

    public User create(User u){
        return repo.save(u);
    }

    public List<User> getAll(){
        return repo.findAll();
    }
}

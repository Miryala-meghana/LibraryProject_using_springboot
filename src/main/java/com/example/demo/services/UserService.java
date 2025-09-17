package com.example.demo.services;

import com.example.demo.models.LibUser;
import com.example.demo.repositories.LibUserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public LibUserRepo libUserRepo;

    public UserService(LibUserRepo libUserRepo) {
        this.libUserRepo = libUserRepo;
    }
    public LibUser register(String username,String password)
    {
        if(libUserRepo.findUserByName(username) != null)
            return null;

        LibUser libUser=new LibUser();
        libUser.setUserName(username);
        libUser.setPassWord(password);
        libUserRepo.save(libUser);
        return libUser;

    }
    public boolean login(String username,String password)
    {
       LibUser libUser=libUserRepo.finduserbynameandpassword(username,password);
        return libUser != null;
    }

}

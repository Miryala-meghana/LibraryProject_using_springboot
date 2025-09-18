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
    public LibUser register(String userName,String passWord)
    {
        if(libUserRepo.findUserByName(userName) != null)
            return null;

        LibUser libUser=new LibUser();
        libUser.setUserName(userName);
        libUser.setPassWord(passWord);
        libUserRepo.save(libUser);
        return libUser;

    }
    public boolean login(String username,String password)
    {
       LibUser libUser=libUserRepo.finduserbynameandpassword(username,password);
        return libUser != null;
    }

}

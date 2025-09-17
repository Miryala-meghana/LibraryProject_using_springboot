package com.example.demo.repositories;

import com.example.demo.models.LibUser;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface LibUserRepo extends CrudRepository<LibUser, Long> {

    @Query(value = "select * from Library_users where userName=?1 and passWord=?2",nativeQuery = true)
  public LibUser finduserbynameandpassword(String username, String password);


    @Query(value = "select * from Library_users where username=?1",nativeQuery = true)
    public LibUser findUserByName(String username);

}

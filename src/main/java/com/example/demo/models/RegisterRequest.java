package com.example.demo.models;

import jakarta.persistence.*;
import lombok.Data;


@Data

public class RegisterRequest {

    private String userName;
    private String passWord;
}

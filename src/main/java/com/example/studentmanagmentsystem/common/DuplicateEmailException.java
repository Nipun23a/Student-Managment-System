package com.example.studentmanagmentsystem.common;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email){
        super("Email already use: "+ email);
    }

}

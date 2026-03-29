package com.yair.taskflow.exception;

public class InvalidTaskStateException extends RuntimeException{
    public InvalidTaskStateException(String message){
        super(message);
    }
}

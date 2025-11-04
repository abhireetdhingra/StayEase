package com.takehome.stayease.exception;

public class NoRoomsAvailableException extends RuntimeException{
    public NoRoomsAvailableException(String message){
        super(message);
    }

}

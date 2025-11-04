package com.takehome.stayease.exception;

public class InvalidBookingDateException extends RuntimeException{
    public InvalidBookingDateException(String message){
        super(message);
    }
}

package com.AirBnb.AirBnbClone.exceptions;

public class DataAlreadyExists extends RuntimeException{
    public DataAlreadyExists(String message){
        super(message);
    }
}

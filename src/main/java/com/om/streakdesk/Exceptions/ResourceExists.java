package com.om.streakdesk.Exceptions;

public class ResourceExists extends  RuntimeException{
    public ResourceExists(String message){
        super(message);
    }
}

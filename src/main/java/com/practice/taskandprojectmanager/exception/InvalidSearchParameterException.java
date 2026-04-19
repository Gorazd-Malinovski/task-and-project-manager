package com.practice.taskandprojectmanager.exception;

public class InvalidSearchParameterException extends RuntimeException
{
    public InvalidSearchParameterException(String message)
    {
        super(message);
    }
}
package com.practice.taskandprojectmanager.exception;

public class DuplicateEntityException extends RuntimeException
{
    public DuplicateEntityException(String message)
    {
        super(message);
    }
}
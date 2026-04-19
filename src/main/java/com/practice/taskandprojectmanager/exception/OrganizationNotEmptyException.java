package com.practice.taskandprojectmanager.exception;

public class OrganizationNotEmptyException extends RuntimeException
{
    public OrganizationNotEmptyException(String message)
    {
        super(message);
    }
}
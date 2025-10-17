package com.company.foodorderingsystem.exception;

import io.jmix.flowui.Notifications;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.beans.factory.annotation.Autowired;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Autowired
    private Notifications notifications;


    // Handle CartOperationException
    @ExceptionHandler(CartOperationException.class)
    public void handleCartOperationException(CartOperationException ex) {
        log.error("Cart operation error: {}", ex.getMessage(), ex);
        notifications.show(ex.getMessage()); // Show the custom message
    }



}

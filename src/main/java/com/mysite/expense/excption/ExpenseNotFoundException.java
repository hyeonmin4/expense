package com.mysite.expense.excption;

import lombok.Getter;

@Getter
public class ExpenseNotFoundException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    private String message;

    public ExpenseNotFoundException(String message) {
        this.message = message;
    }
}
package com.example.shortener.exception;

public class NotFoundException extends RuntimeException {
  public NotFoundException(String msg) { super(msg); }
}

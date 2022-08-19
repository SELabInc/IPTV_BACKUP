package com.selab.iptv.exception;

public class UserNameUniqueException extends RuntimeException {

    public UserNameUniqueException(String msg) {
        super(msg);
    }
}

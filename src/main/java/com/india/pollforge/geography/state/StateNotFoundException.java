package com.india.pollforge.geography.state;

import com.india.pollforge.common.error.ResourceNotFoundException;

public class StateNotFoundException extends ResourceNotFoundException {
    public StateNotFoundException(String message) {
        super(message);
    }
}

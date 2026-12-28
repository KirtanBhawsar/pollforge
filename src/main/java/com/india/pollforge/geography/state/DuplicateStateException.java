package com.india.pollforge.geography.state;

import com.india.pollforge.common.error.DuplicateResourceException;

public class DuplicateStateException extends DuplicateResourceException {
    public DuplicateStateException(String message) {
        super(message);
    }
}

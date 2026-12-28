package com.india.pollforge.geography.state;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateStateRequest(
        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @Pattern(regexp = "^[A-Z]{2,5}$")
        String code
) {
    public UpdateStateRequest{
        name = name == null ? null : name.trim();
        code = code == null ? null : code.trim();
    }
}

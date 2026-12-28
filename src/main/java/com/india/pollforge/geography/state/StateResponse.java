package com.india.pollforge.geography.state;

public record StateResponse(
        long id,
        String name,
        String code,
        StateType type
) {

    public static StateResponse from(State state) {
        return new StateResponse(
                state.getId(),
                state.getName(),
                state.getCode(),
                state.getType());
    }
}

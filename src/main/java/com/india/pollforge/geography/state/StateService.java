package com.india.pollforge.geography.state;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StateService {

    private final StateRepository stateRepository;
    public StateService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    @Transactional
    public StateResponse createState(CreateStateRequest createStateRequest) {
        if(stateRepository.existsByName(createStateRequest.name())){
            throw new DuplicateStateException("State with name " + createStateRequest.name() + " already exists");
        }
        if(stateRepository.existsByCode(createStateRequest.code())){
            throw new DuplicateStateException("State with code " + createStateRequest.code() + " already exists");
        }

        State state = new State(createStateRequest.name(), createStateRequest.code(), createStateRequest.type()) ;
        State savedState =  stateRepository.save(state);

        return StateResponse.from(savedState);
    }

    @Transactional(readOnly = true)
    public List<StateResponse> findAll() {
        List<State> states = stateRepository.findAll(Sort.by("name"));
        List<StateResponse> responses = new ArrayList<>();
        for (State state : states) {
            responses.add(StateResponse.from(state));
        }
        return responses;
    }

    @Transactional(readOnly = true)
    public StateResponse findById(long id) {
        State state = stateRepository.findById(id).orElseThrow(() -> new StateNotFoundException("State with id " + id + " not found"));
        return StateResponse.from(state);
    }

    @Transactional
    public StateResponse updateState(long id, UpdateStateRequest updateStateRequest) {
        State state = stateRepository.findById(id).orElseThrow(() -> new StateNotFoundException("State with id " + id + " not found"));

        if(stateRepository.existsByNameAndIdNot(updateStateRequest.name(), id)){
            throw new DuplicateStateException("State with name " + updateStateRequest.name() + " already exists");
        }
        if(stateRepository.existsByCodeAndIdNot(updateStateRequest.code(), id)){
            throw new DuplicateStateException("State with code " + updateStateRequest.code() + " already exists");
        }

        state.setName(updateStateRequest.name());
        state.setCode(updateStateRequest.code());
        return StateResponse.from(state);
    }

    @Transactional
    public void deleteState(long id){
        State state = stateRepository.findById(id).orElseThrow(() -> new StateNotFoundException("State with id " + id + " not found"));
        stateRepository.delete(state);
    }
}

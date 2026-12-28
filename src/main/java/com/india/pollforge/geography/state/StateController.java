package com.india.pollforge.geography.state;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/states")
public class StateController {

    private final StateService stateService;
    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @PostMapping
    public ResponseEntity<StateResponse> createState(@Valid @RequestBody CreateStateRequest createStateRequest) {
        StateResponse stateResponse = stateService.createState(createStateRequest);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(stateResponse.id())
                .toUri() ;

        return ResponseEntity.created(location).body(stateResponse);
    }

    @GetMapping
    public ResponseEntity<List<StateResponse>> getAllStates() {
        List<StateResponse> stateList = stateService.findAll() ;
        return ResponseEntity.ok().body(stateList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StateResponse> getStateById(@PathVariable long id) {
        StateResponse stateResponse = stateService.findById(id);
        return ResponseEntity.ok().body(stateResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteState(@PathVariable long id) {
        stateService.deleteState(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StateResponse> updateState(@PathVariable long id, @Valid @RequestBody UpdateStateRequest updateStateRequest) {
        StateResponse stateResponse = stateService.updateState(id, updateStateRequest);
        return ResponseEntity.ok().body(stateResponse) ;
    }
}

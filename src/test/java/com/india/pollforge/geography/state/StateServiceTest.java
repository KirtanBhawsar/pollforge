package com.india.pollforge.geography.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StateServiceTest {

    @Mock
    private StateRepository stateRepository;

    @InjectMocks
    private StateService stateService;

    @Test
    public void validUpdateTest(){
        long stateId = 1L;
        State state = new State("Madhya Pradesh", "MP", StateType.STATE) ;

        UpdateStateRequest updateStateRequest = new UpdateStateRequest("Maharashtra", "MH") ;

        when(stateRepository.findById(stateId)).thenReturn(Optional.of(state));
        when(stateRepository.existsByNameAndIdNot("Maharashtra", stateId)).thenReturn(false) ;
        when(stateRepository.existsByCodeAndIdNot("MH", stateId)).thenReturn(false) ;

        StateResponse stateResponse = stateService.updateState(stateId, updateStateRequest) ;

        assertThat(stateResponse.name()).isEqualTo("Maharashtra") ;
        assertThat(stateResponse.code()).isEqualTo("MH") ;
    }

    @Test
    public void duplicateStateTest(){
        long stateId = 1L;
        State state = new State("Madhya Pradesh", "MP", StateType.STATE) ;
        UpdateStateRequest updateStateRequest = new UpdateStateRequest("Madhya Pradesh", "MP") ;

        when(stateRepository.findById(stateId)).thenReturn(Optional.of(state));
        when(stateRepository.existsByNameAndIdNot("Madhya Pradesh", stateId)).thenReturn(true) ;

        assertThatThrownBy(() -> stateService.updateState(stateId, updateStateRequest)).isInstanceOf(DuplicateStateException.class) ;
    }

    @Test
    public void stateNotFoundTest(){
        long stateId = 1L;

        assertThatThrownBy(() -> stateService.findById(stateId)).isInstanceOf(StateNotFoundException.class) ;
    }

    @Test
    public void createStateTest(){
        CreateStateRequest createStateRequest = new CreateStateRequest("Madhya Pradesh", "MP",  StateType.STATE) ;

        when(stateRepository.existsByName("Madhya Pradesh")).thenReturn(false) ;
        when(stateRepository.existsByCode("MP")).thenReturn(false) ;
        when(stateRepository.save(any(State.class))).thenAnswer(invocation -> {
            State savedState = invocation.getArgument(0) ;
            ReflectionTestUtils.setField(savedState, "id", 1L) ;
            return savedState ;
        });

        StateResponse stateResponse = stateService.createState(createStateRequest) ;

        assertThat(stateResponse.name()).isEqualTo("Madhya Pradesh") ;
        assertThat(stateResponse.code()).isEqualTo("MP") ;

        verify(stateRepository).save(any(State.class));
    }

    @Test
    public void createDuplicateStateWithExistingNameShouldThrowException(){
        CreateStateRequest createStateRequest = new CreateStateRequest("Madhya Pradesh", "MP",  StateType.STATE) ;
        when(stateRepository.existsByName("Madhya Pradesh")).thenReturn(true) ;
        assertThatThrownBy(() -> stateService.createState(createStateRequest)).isInstanceOf(DuplicateStateException.class) ;

        verify(stateRepository, never()).save(any());
    }

    @Test
    public void createDuplicateStateWithExistingCodeShouldThrowException(){
        CreateStateRequest createStateRequest = new CreateStateRequest("Madhya Pradesh", "MP",  StateType.STATE) ;
        when(stateRepository.existsByCode("MP")).thenReturn(true) ;
        assertThatThrownBy(() -> stateService.createState(createStateRequest)).isInstanceOf(DuplicateStateException.class) ;

        verify(stateRepository, never()).save(any());
    }

    @Test
    public void deleteStateTest(){
        long stateId = 1L;
        State state = new State("Madhya Pradesh", "MP", StateType.STATE) ;
        when(stateRepository.findById(stateId)).thenReturn(Optional.of(state)) ;

        stateService.deleteState(stateId);

        verify(stateRepository).delete(state);
    }
}

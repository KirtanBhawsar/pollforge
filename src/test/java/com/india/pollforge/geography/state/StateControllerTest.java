package com.india.pollforge.geography.state;

import com.india.pollforge.common.error.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StateController.class)
public class StateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StateService stateService;

    @Test
    void shouldReturnCreatedStatusAndResponse() throws Exception {
        StateResponse response = new StateResponse(1L, "Madhya Pradesh", "MP", StateType.STATE) ;
        when(stateService.createState(new CreateStateRequest("Madhya Pradesh", "MP", StateType.STATE))).thenReturn(response) ;

        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP",
                 "type": "STATE"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(header().string(HttpHeaders.LOCATION, "http://localhost/api/states/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Madhya Pradesh"))
                .andExpect(jsonPath("$.code").value("MP"))
                .andExpect(jsonPath("$.type").value("STATE")) ;
    }

    @Test
    void shouldReturnListOfStates() throws Exception {
        StateResponse response1 = new StateResponse(1L, "Delhi", "DL", StateType.UNION_TERRITORY) ;
        StateResponse response2 = new StateResponse(2L, "Madhya Pradesh", "MP", StateType.STATE) ;

        List<StateResponse> responseList = new ArrayList<>();
        responseList.add(response1) ;
        responseList.add(response2) ;
        when(stateService.findAll()).thenReturn(responseList) ;

        mockMvc.perform(get("/api/states")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Delhi"))
                .andExpect(jsonPath("$[0].code").value("DL"))
                .andExpect(jsonPath("$[0].type").value("UNION_TERRITORY"))
        .andExpect(jsonPath("$[1].id").value(2))
        .andExpect(jsonPath("$[1].name").value("Madhya Pradesh"))
        .andExpect(jsonPath("$[1].code").value("MP"))
        .andExpect(jsonPath("$[1].type").value("STATE"));
    }

    @Test
    void shouldReturnOneState() throws Exception {
        StateResponse response = new StateResponse(1L, "Madhya Pradesh", "MP", StateType.STATE) ;
        when(stateService.findById(1L)).thenReturn(response) ;

        mockMvc.perform(get("/api/states/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Madhya Pradesh"))
                .andExpect(jsonPath("$.code").value("MP"))
                .andExpect(jsonPath("$.type").value("STATE")) ;
    }

    @Test
    void shouldDeleteState() throws Exception {
        mockMvc.perform(delete("/api/states/1"))
                .andExpect(status().isNoContent()) ;

        verify(stateService).deleteState(1L);
    }

    @Test
    void shouldUpdateState() throws Exception {
        UpdateStateRequest updatedState = new UpdateStateRequest("Madhya Desh", "MD") ;
        StateResponse response = new StateResponse(1L, "Madhya Desh", "MD", StateType.STATE) ;
        when(stateService.updateState(1L, updatedState)).thenReturn(response) ;

        String requestJson = """
                {
                 "name": "Madhya Desh",
                 "code": "MD"
                }
                """ ;

        mockMvc.perform(put("/api/states/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Madhya Desh"))
                .andExpect(jsonPath("$.code").value("MD"))
                .andExpect(jsonPath("$.type").value("STATE"));
    }

    @Test
    void shouldReturn400whenNameIsEmpty() throws Exception {
        String requestJson = """
                {
                 "name": "  ",
                 "code": "MP",
                 "type": "STATE"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").isNotEmpty());

        verifyNoInteractions(stateService);
    }

    @Test
    void shouldReturn400whenCodeIsWrong() throws Exception {
        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP09",
                 "type": "STATE"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.code").isNotEmpty()) ;

        verifyNoInteractions(stateService);
    }

    @Test
    void shouldReturn400whenTypeIsNull() throws Exception {
        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP",
                 "type": null
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.type").isNotEmpty());

        verifyNoInteractions(stateService);
    }

    @Test
    void shouldReturn400whenTypeIsWrong() throws Exception {
        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP",
                 "type": "PLANET"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest()) ;

        verifyNoInteractions(stateService);
    }

    @Test
    void shouldReturn400whenUpdateWithBlankName() throws Exception {
        String requestJson = """
                {
                 "name": " ",
                 "code": "MP"
                }
                """ ;

        mockMvc.perform(put("/api/states/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").isNotEmpty());

        verifyNoInteractions(stateService);
    }

    @Test
    void shouldReturn404WhenStateNotFound() throws Exception {
        when(stateService.findById(99L))
                .thenThrow(new StateNotFoundException("State not found with id: 99")) ;

        mockMvc.perform(get("/api/states/99")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.detail").value("State not found with id: 99"));
    }

    @Test
    void shouldReturn404WhenUnknownIdGivenForUpdate() throws Exception {
        UpdateStateRequest updateStateRequest = new UpdateStateRequest("Madhya Pradesh", "MP") ;
        when(stateService.updateState(99L, updateStateRequest))
                .thenThrow(new StateNotFoundException("State not found with id: 99"));

        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP"
                }
                """ ;

        mockMvc.perform(put("/api/states/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.detail").value("State not found with id: 99"));;
    }

    @Test
    void shouldReturn404WhenUnknownIdGivenForDelete() throws Exception {
        doThrow(new StateNotFoundException("State not found with id: 99"))
                .when(stateService).deleteState(99L) ;

        mockMvc.perform(delete("/api/states/99")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("404"))
                .andExpect(jsonPath("$.detail").value("State not found with id: 99"));
    }

    @Test
    void shouldReturn409WhenDuplicateStateCreated() throws Exception {
        when(stateService.createState(new CreateStateRequest("Madhya Pradesh", "MP", StateType.STATE))).thenThrow(new DuplicateStateException("State already exists")) ;

        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP",
                 "type": "STATE"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("409"))
                .andExpect(jsonPath("$.detail").value("State already exists"));
    }

    @Test
    void shouldReturn409WithSafeMessageWhenDatabaseConflict() throws Exception {

        when(stateService.createState(new CreateStateRequest("Madhya Pradesh", "MP", StateType.STATE))).thenThrow(new DataIntegrityViolationException("could not execute statement; SQL [n/a]; constraint [uk_states_code]"));

        String requestJson = """
                {
                 "name": "Madhya Pradesh",
                 "code": "MP",
                 "type": "STATE"
                }
                """ ;

        mockMvc.perform(post("/api/states")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isConflict())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("409"))
                .andExpect(jsonPath("$.detail").value("The operation could not be completed due to a data conflict."));
    }

    @Test
    void shouldReturn500OnUnexpectedError() throws Exception {
        when(stateService.findAll()).thenThrow(new RuntimeException("There is some unexpected error")) ;

        mockMvc.perform(get("/api/states")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value("500"))
                .andExpect(jsonPath("$.detail").value("An Unexpected error occurred"));
    }
}

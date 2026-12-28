package com.india.pollforge.common.status;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

@WebMvcTest(StatusController.class)
public class StatusControllerTest {

    @Autowired
    private MockMvcTester mockMvcTester;

    @Test
    void shouldReturnUpStatus() {
        MvcTestResult mvcTestResult = mockMvcTester.get()
                .uri("/api/status")
                .exchange();

        // Checking Status is OK
        assertThat(mvcTestResult).hasStatusOk();

        // Checking content type is JSON
        assertThat(mvcTestResult).hasContentType("application/json");

        // Checking if status is returning UP
        assertThat(mvcTestResult).bodyJson().extractingPath("$.status")
                .isEqualTo("UP");

        // Checking is applicationName returning Application Name
        assertThat(mvcTestResult).bodyJson().extractingPath("$.applicationName")
                .isEqualTo("pollforge");
    }

    @Test
    void shouldReturnMethodNotAllowedStatus() {
        MvcTestResult mvcTestResult = mockMvcTester.post()
                .uri("/api/status")
                .exchange();

        assertThat(mvcTestResult)
                .hasStatus(HttpStatus.METHOD_NOT_ALLOWED);

    }

    @Test
    void shouldReturnAnyOtherField() {
        MvcTestResult mvcTestResult = mockMvcTester.get()
                .uri("/api/status")
                .exchange();

        assertThat(mvcTestResult)
                .hasStatusOk()
                .bodyJson()
                .convertTo(StatusResponse.class)
                .hasOnlyFields("status", "applicationName");
    }

}

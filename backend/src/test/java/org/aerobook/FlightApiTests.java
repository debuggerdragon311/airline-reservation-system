package org.aerobook;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThan;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class FlightApiTests {

    @Autowired MockMvc mvc;

    @Test
    void listsAllSeededFlights() throws Exception {
        mvc.perform(get("/api/v1/flights"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.length()", greaterThan(100)));
    }

    @Test
    void filtersByOrigin() throws Exception {
        mvc.perform(get("/api/v1/flights").param("origin", "BLR"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.length()", greaterThan(0)));
    }

    @Test
    void unknownFlightReturnsProblemJson404() throws Exception {
        mvc.perform(get("/api/v1/flights/00000000-0000-0000-0000-000000000000"))
           .andExpect(status().isNotFound())
           .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
           .andExpect(jsonPath("$.title").value("Flight not found"));
    }
}

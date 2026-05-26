package com.example.b5;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ObservabilityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testCheckoutWithLogOutput() throws Exception {
        String jsonPayload = """
                {
                    "orderCode": "ORD-123",
                    "amount": 500000.0
                }
                """;

        // Yeu cau chu dong nay tao ra exception nen status code se la 500
        mockMvc.perform(post("/api/orders/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayload))
                .andExpect(status().isInternalServerError());
    }
}

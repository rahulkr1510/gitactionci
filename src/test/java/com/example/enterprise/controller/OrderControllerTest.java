package com.example.enterprise.controller;

import com.example.enterprise.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class OrderControllerTest {

    private OrderService orderService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        orderService = mock(OrderService.class);
        mockMvc = MockMvcBuilders
                .standaloneSetup(new OrderController(orderService))
                .build();
    }

    @Test
    void returnsCalculatedTotal() throws Exception {
        when(orderService.calculateTotal(100.0, 2)).thenReturn(200.0);

        mockMvc.perform(get("/api/orders/calculate")
                        .param("price", "100")
                        .param("quantity", "2"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().string("200.0"));

        verify(orderService).calculateTotal(100.0, 2);
    }

    @Test
    void rejectsRequestWhenQuantityIsMissing() throws Exception {
        mockMvc.perform(get("/api/orders/calculate")
                        .param("price", "100"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }
}

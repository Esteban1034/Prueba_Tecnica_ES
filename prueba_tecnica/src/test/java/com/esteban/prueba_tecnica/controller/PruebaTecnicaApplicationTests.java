package com.esteban.prueba_tecnica.controller;

import com.esteban.prueba_tecnica.service.TarjetaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TarjetaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // útil si quieres convertir objetos a JSON

    @Test
    void crearTarjeta_Exito() throws Exception {
        String jsonRequest = """
            {
                "pan": "1234567890123456",
                "titular": "Juan Perez",
                "cedula": "1234567890",
                "tipo": "Credito",
                "telefono": "3001234567"
            }
        """;

        mockMvc.perform(post("/api/tarjetas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
            .andExpect(status().isCreated()) // si tu controlador devuelve 201 CREATED
            .andExpect(jsonPath("$.codigoRespuesta").value("00"))
            .andExpect(jsonPath("$.mensaje").value("Éxito"))
            .andExpect(jsonPath("$.numeroValidacion").exists())
            .andExpect(jsonPath("$.panEnmascarado").exists())
            .andExpect(jsonPath("$.identificador").exists());
    }

}
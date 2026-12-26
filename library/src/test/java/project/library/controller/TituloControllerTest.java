package project.library.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import project.library.dto.AutorInformacion;
import project.library.dto.GeneroInformacion;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.exception.EntidadNoEncontradaException;
import project.library.service.TituloService;
import tools.jackson.databind.ObjectMapper;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.ContentResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(TituloController.class)
class TituloControllerTest {

    @Autowired
    private MockMvc mockMvc;


    @MockitoBean
    private TituloService tituloService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Get /titulo/{id} debe retornar 200 ok y el json del titulo cuando existe ")
    void findById_CuandoExiste_Retorna200yJson() throws Exception {

        // given

        Long id = 100L;
        AutorInformacion autorResponse = new AutorInformacion(1L,"james");
        GeneroInformacion generoResponse = new GeneroInformacion(10L,"drama");
        TituloResponse responseEsperado = new TituloResponse(
                id,
                Set.of(autorResponse),
                Set.of(generoResponse),
                "el olvido que seremos"
        );

        when(tituloService.findById(id)).thenReturn(responseEsperado);

        mockMvc.perform(get("/titulos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.nombreTitulo").value("el olvido que seremos"));

        verify(tituloService, times(1)).findById(id);

    }

    @Test
    @DisplayName("get /titulos/{id} debe ejecutar una excepcion cuando no se encuentra el id")
    void findById_CuandoNoExiste_Retorno404() throws Exception {

        //given
        Long id = 100L;

        //when and then
        when(tituloService.findById(id)).thenThrow(new EntidadNoEncontradaException("Titulo con id " + id + " no encontrado"));

        mockMvc.perform(get("/titulos/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Titulo con id 100 no encontrado"));

        verify(tituloService,times(1)).findById(id);

    }

    @Test
    @DisplayName("POST /titulo debe retornar 201 y el json del titulo cuando el request es valido")
    void crearTitulo_CuandoRequestEsValido_Retorno201 () throws Exception {
        // given

        TituloRequest request = new TituloRequest(Set.of(1L), Set.of(10L), "cambio de bandos");
        TituloResponse responseEsperado = new TituloResponse(
                100L,
                Set.of(new AutorInformacion(1L, "james")),
                Set.of(new GeneroInformacion(10L, "drama")),
                "cambio de bandos"
        );

        when(tituloService.crearTitulo(any(TituloRequest.class))).thenReturn(responseEsperado);

        //when adn then

        mockMvc.perform(post("/titulos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(100))
                .andExpect(jsonPath("$.nombreTitulo").value("cambio de bandos"));

        verify(tituloService, times(1)).crearTitulo(any(TituloRequest.class));

    }

    @Test
    @DisplayName("POST /titulos debe retornar 400 cuando el titulo este vacio (@Valid)")
    void crearTitulo_CuandoNombreEstaVacio_Retorna400() throws Exception {


        /// given
        TituloRequest requestInvalido = new TituloRequest(Set.of(1L), Set.of(10L),"");

        // when and then
        mockMvc.perform(post("/titulos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestInvalido)))
                .andExpect(status().isBadRequest());

        verify(tituloService, never()).crearTitulo(any());
    }


    @Test
    void crearTitulo() {
    }

    @Test
    void buscarUnTitulo() {
    }
}
package project.library.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import project.library.dto.AutorInformacion;
import project.library.dto.GeneroInformacion;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Autor;
import project.library.entity.Genero;
import project.library.entity.Titulo;
import project.library.exception.datosEnviadosEnCuerpoNoExisten;
import project.library.mapper.TituloMapper;
import project.library.repository.AutorRepository;
import project.library.repository.GeneroRepository;
import project.library.repository.TituloRepository;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class TituloServiceImplTest {

    @Mock
    private TituloMapper tituloMapper;

    @Mock
    private TituloRepository tituloRepository;
    @Mock
    private AutorRepository autorRepository;

    @InjectMocks
    private TituloServiceImpl tituloService;

    @Mock
    private GeneroRepository generoRepository;

    @Test
    void crearTitulo_CuandoTodosLosAutoresyGenerosExisten() {
        Set<Long> idAutoresSolicitados = Set.of(1L,2L);
        Set<Long> idGenerosSolicitados =Set.of(10L,20L);
        TituloRequest request = new TituloRequest(idAutoresSolicitados, idGenerosSolicitados, "clean code");

        Autor autor1 = new Autor();
        autor1.setNombre("antonio perez");
        autor1.setPaisDeNacimiento("costa rica");
        autor1.setId(1L);
        Autor autor2 = new Autor();
        autor2.setNombre("juanita del barrio");
        autor2.setPaisDeNacimiento("francia");
        autor2.setId(2L);
        List<Autor> autoresEncontrados = List.of(autor1,autor2);
        Set<Autor> autoresSet = new HashSet<>(autoresEncontrados);
    ///  upperbouns es un te,ma importante
        ///  averiguar ese vocabluaroio en ingles
        // multiplebounds  puede extener de varias intefaces
        /// wildcards =
        Genero genero1 =new Genero(10L,"terror");
        Genero genero2 = new Genero(20L,"fantasia");
        List<Genero> generosEncontrados = List.of(genero1,genero2);

        Set<Genero> generoSet = new HashSet<>(generosEncontrados);

        AutorInformacion autorInformacion1 = new AutorInformacion(1L,"antonio perez");
        AutorInformacion autorInformacion2 = new AutorInformacion(2L,"juanita del barrio");
        Set<AutorInformacion> listaAutores = Set.of(autorInformacion1,autorInformacion2);

        GeneroInformacion generoInformacion = new GeneroInformacion(10L,"terror");
        GeneroInformacion generoInformacion2 = new GeneroInformacion(20L,"fantasia");
        Set<GeneroInformacion> listaGeneros = Set.of(generoInformacion,generoInformacion2);

        Titulo tituloEntidad = new Titulo(
                200L,
                "clean code",
                autoresSet,
                generoSet
        );
        TituloResponse responseEsperado =new TituloResponse(200L, listaAutores, listaGeneros,"clean code");

        when(autorRepository.findAllById(idAutoresSolicitados)).thenReturn(autoresEncontrados);
        when(generoRepository.findAllById(idGenerosSolicitados)).thenReturn(generosEncontrados);
        when(tituloMapper.toEntity(eq("clean code"),eq(autoresSet),eq(generoSet))).thenReturn(tituloEntidad);
        when(tituloRepository.save(tituloEntidad)).thenReturn(tituloEntidad);
        when(tituloMapper.toResponse(tituloEntidad)).thenReturn(responseEsperado);


        TituloResponse resultado = tituloService.crearTitulo(request);
        verify(tituloMapper).toEntity("clean code",autoresSet,generoSet);

        assertEquals(responseEsperado, resultado);
        verify(tituloRepository,times(1)).save(tituloEntidad);

    }



    @Test
    void autor_inexistente_lanza_excepcionYNoGuarda() {
        Set<Long> id_Autores = new LinkedHashSet<>(List.of(1L,2L));
        Set<Long> id_generos = Set.of(10L,20L);
         TituloRequest tituloRequest = new TituloRequest(id_Autores,id_generos,"cambio de bandos");

         Autor autor2 = new Autor();
         autor2.setId(2L);
         autor2.setNombre("james rodriguez");
         autor2.setPaisDeNacimiento("colombia");


        when(autorRepository.findAllById(id_Autores)).thenReturn(List.of(autor2));

        assertThatThrownBy(() -> tituloService.crearTitulo(tituloRequest))
                .isInstanceOf(datosEnviadosEnCuerpoNoExisten.class)
                        .hasMessageContaining("Autor")
                                .hasMessageContaining("no se ha encontrado");


         verify(tituloRepository, never()).save(any());


    }

    @Test
    void genero_inexistente_lanza_excepcionYnoGuarda () {
        Set<Long> id_Autores = new LinkedHashSet<>(List.of(1L));
        Set<Long> id_generos = new LinkedHashSet<>(List.of(20L,30L));
        TituloRequest tituloRequest = new TituloRequest(id_Autores,id_generos,"cambio de bandos");

        Autor autor0 = new Autor();
        autor0.setId(1L);

        Genero genero0 = new Genero();
        genero0.setId(20L);

        when(autorRepository.findAllById(id_Autores)).thenReturn(List.of(autor0));

        when(generoRepository.findAllById(id_generos)).thenReturn(List.of(genero0));

        assertThatThrownBy(()-> tituloService.crearTitulo(tituloRequest))
                .isInstanceOf(datosEnviadosEnCuerpoNoExisten.class)
                .hasMessageContaining("Genero")
                .hasMessageContaining("no se ha encontrado");

        verify(tituloRepository, never()).save(any());



    }

    @Test
    void crearTitulo_CuandoDatosExisten_GuardaYRetornaTitulo() {


        ArgumentCaptor<Titulo> tituloArgumentCaptor = ArgumentCaptor.forClass(Titulo.class);

        /// given
        Set<Long> idAutores = new HashSet<>(Set.of(1L));
        Set<Long> idGeneros = new HashSet<>(Set.of(10L));

        TituloRequest tituloRequest = new TituloRequest(
                idAutores,
                idGeneros,
                "cambio de mandos"
        );

        Autor autor1 = new Autor();
        autor1.setId(1L);

        Genero genero1 = new Genero();
        genero1.setId(10L);

        Set<Autor> autores = Set.of(autor1);

        Set<Genero> generos = Set.of(genero1);

        AutorInformacion autorResponse = new AutorInformacion(1L,"james");
        Set<AutorInformacion> autorInformacions = new HashSet<>();
        autorInformacions.add(autorResponse);

        GeneroInformacion generoResponse = new GeneroInformacion(10L,"drama");
        Set<GeneroInformacion> generoInformacions = new HashSet<>();
        generoInformacions.add(generoResponse);


        Titulo tituloEntidad = new Titulo(100L,"cambio de mandos",autores,generos);
        TituloResponse responseEsperado = new TituloResponse(100L, autorInformacions,generoInformacions, "cambio de mandos");

        when(autorRepository.findAllById(idAutores)).thenReturn(List.of(autor1));

        when(generoRepository.findAllById(idGeneros)).thenReturn(List.of(genero1));

        when(tituloMapper.toEntity(tituloRequest.nombreTitulo(),autores,generos)).thenReturn(tituloEntidad);

        when(tituloRepository.save(tituloEntidad)).thenReturn(tituloEntidad);

        when(tituloMapper.toResponse(tituloEntidad)).thenReturn(responseEsperado);

        TituloResponse tituloResponse = tituloService.crearTitulo(tituloRequest);

        verify(tituloRepository,times(1)).save(tituloArgumentCaptor.capture());


        Titulo tituloEnviadoAGuardar = tituloArgumentCaptor.getValue();

        assertThat(tituloEnviadoAGuardar).isNotNull();
        assertThat(responseEsperado).isEqualTo(tituloResponse);

        assertThat(tituloEnviadoAGuardar.getNombreTitulo()).isEqualTo(tituloRequest.nombreTitulo());

        assertThat(tituloEnviadoAGuardar.getAutores()).isEqualTo(autores);
        assertThat(tituloEnviadoAGuardar.getGeneros()).isEqualTo(generos);



        assertThat(tituloEnviadoAGuardar.getId()).isEqualTo(100L);






    }


    @Test
    void findById_CuandoExiste_RetornoTituloResponse() {

        Long id = 100L;

        Autor autor = new Autor();
        autor.setId(1L);

        Genero genero = new Genero();
        genero.setId(10L);

        Set<Autor> idAutores = Set.of(autor);
        Set<Genero> idGeneros = Set.of(genero);


        Titulo tituloEncontrado = new Titulo(100L,"el olvido que seremos",idAutores,idGeneros);

        AutorInformacion autorResponse = new AutorInformacion(1L,"james");
        Set<AutorInformacion> autorInformacions = new HashSet<>();
        autorInformacions.add(autorResponse);

        GeneroInformacion generoResponse = new GeneroInformacion(10L,"drama");
        Set<GeneroInformacion> generoInformacions = new HashSet<>();
        generoInformacions.add(generoResponse);

        TituloResponse tituloResponse = new TituloResponse(100L,autorInformacions,generoInformacions,"el olvido que seremos");

        // GIVEN (Primero le enseñas a los mocks qué responder)
        when(tituloRepository.findById(id)).thenReturn(Optional.of(tituloEncontrado));
        when(tituloMapper.toResponse(tituloEncontrado)).thenReturn(tituloResponse);

        // WHEN (Después ejecutas el método real)
        TituloResponse tituloResponse1 = tituloService.findById(id);

        // THEN (Al final verificas las llamadas y el resultado)

        verify(tituloRepository,times(1)).findById(id);

        verify(tituloMapper,times(1)).toResponse(tituloEncontrado);

        assertThat(tituloResponse1).isEqualTo(tituloResponse);





    }


}
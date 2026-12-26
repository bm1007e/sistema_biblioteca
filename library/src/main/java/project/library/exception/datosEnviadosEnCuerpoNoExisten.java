package project.library.exception;

import java.util.List;

public class datosEnviadosEnCuerpoNoExisten extends RuntimeException {

    public datosEnviadosEnCuerpoNoExisten(String listaIds, Class<?> tipoEntidad, int size) {

        super (size > 1 ? "los siguientes %s del tipo %s no se han encontrado ".formatted( listaIds, tipoEntidad.getSimpleName())
        : "el id %s del tipo %s no se ha encontrado".formatted(listaIds,tipoEntidad.getSimpleName()));



    }
}

package co.com.crediya.model.estados.gateways;

import co.com.crediya.model.estados.Estados;
import reactor.core.publisher.Mono;

public interface EstadosRepository {

    Mono<Estados> findEstadosByNombre(String nombre);
}

package co.com.crediya.model.solicitud.gateways;

import co.com.crediya.model.solicitud.Solicitud;
import reactor.core.publisher.Flux;

public interface SolicitudRepository {

    Flux<Solicitud> getSolicitudesByEmail(String email);
}

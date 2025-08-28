package co.com.crediya.r2dbc.adapter;

import co.com.crediya.model.solicitud.Solicitud;
import co.com.crediya.model.solicitud.gateways.SolicitudRepository;
import co.com.crediya.r2dbc.repository.SolicitudAdapterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
@RequiredArgsConstructor
public class SolicitudAdapter implements SolicitudRepository {

    private final SolicitudAdapterRepository repository;

    @Override
    public Flux<Solicitud> getSolicitudesByEmail(String email) {
        return repository.findSolicitudesByEmail(email)
                .map(solicitudEntity -> Solicitud.builder()
                        .monto(solicitudEntity.getMonto())
                        .plazo(solicitudEntity.getPlazo())
                        .email(solicitudEntity.getEmail())
                        .build());
    }
}

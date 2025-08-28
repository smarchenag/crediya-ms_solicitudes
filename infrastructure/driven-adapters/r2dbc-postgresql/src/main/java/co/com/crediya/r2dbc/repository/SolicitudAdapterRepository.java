package co.com.crediya.r2dbc.repository;

import co.com.crediya.r2dbc.entity.SolicitudEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface SolicitudAdapterRepository extends ReactiveCrudRepository<SolicitudEntity,Long> {

    @Query("SELECT * FROM solicitud WHERE email = :email")
    Flux<SolicitudEntity> findSolicitudesByEmail (String email);
}

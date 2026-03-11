package forohub.domain.topico;

import io.micrometer.observation.ObservationFilter;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    // Retorna true si ya existe la combinación exacta de título y mensaje
    boolean existsByTituloDetalleTituloAndMensajeDetalleMensaje(String titulo, String mensaje);

    @Query("SELECT t FROM Topico t WHERE t.activo = 1")
    Page<Topico> findAllByActivoTrue(Pageable paginacion);
}


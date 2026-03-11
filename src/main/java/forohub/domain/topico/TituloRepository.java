package forohub.domain.topico;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TituloRepository extends JpaRepository<Titulo, Long> {
    Optional<Titulo> findByDetalleTitulo(String detalle);
}
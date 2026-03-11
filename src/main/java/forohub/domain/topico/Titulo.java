package forohub.domain.topico;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "titulos")
@Entity(name = "Titulo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Titulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "detalletitulo")
    private String detalleTitulo;

    public Titulo(String detalle) {
        this.detalleTitulo = detalle;
    }
}

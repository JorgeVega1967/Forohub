package forohub.domain.topico;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "mensajes")
@Entity(name = "Mensaje")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mensaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "detallemensaje")
    private String detalleMensaje;

    public Mensaje(String detalle) {
        this.detalleMensaje = detalle;
    }
}

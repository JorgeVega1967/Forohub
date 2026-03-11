package forohub.domain.topico;

import forohub.domain.curso.Curso;
import forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "idTitulo") // Verifica si en SQL es idTitulo o idtitulo
    private Titulo titulo;

    @OneToOne
    @JoinColumn(name = "idMensaje") // Verifica si en SQL es idMensaje o idmensaje
    private Mensaje mensaje;

    @Column(name = "fechaCreacion") // <--- ESTA ES LA LÍNEA CRUCIAL
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private Integer activo = 1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario") // Verifica si en SQL es idUsuario o idusuario
    private Usuario autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCurso") // Verifica si en SQL es idCurso o idcurso
    private Curso curso;

    public Topico(Titulo titulo, Mensaje mensaje, Usuario autor, Curso curso) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.autor = autor;
        this.curso = curso;
    }
    public void actualizarDatos(String nuevoTitulo, String nuevoMensaje) {
        if (nuevoTitulo != null) {
            // Aquí podrías implementar la lógica para buscar si el título existe
            // o simplemente actualizar el detalle del título actual
            this.titulo.setDetalleTitulo(nuevoTitulo);
        }
        if (nuevoMensaje != null) {
            this.mensaje.setDetalleMensaje(nuevoMensaje);
        }
    }

    public void desactivarTopico() {
        this.activo = 0;
    }
}
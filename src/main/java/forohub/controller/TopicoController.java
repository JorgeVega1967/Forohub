package forohub.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import forohub.domain.curso.Curso;
import forohub.domain.curso.CursoRepository;
import forohub.domain.topico.*;
import forohub.domain.usuario.Usuario;
import forohub.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private TituloRepository tituloRepository;
    @Autowired
    private MensajeRepository mensajeRepository;
    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos,
                                    @AuthenticationPrincipal Usuario logueado,
                                    UriComponentsBuilder uriBuilder) {

        // --- VALIDACIÓN DE DUPLICADOS ---
        var existeTopico = topicoRepository.existsByTituloDetalleTituloAndMensajeDetalleMensaje(
                datos.titulo(), datos.mensaje());

        if (existeTopico) {
            return ResponseEntity.badRequest().body("Error: Ya existe un tópico con el mismo título y mensaje.");
        }

        // 1. Lógica de normalización: Buscar o Crear en tablas maestras
        var titulo = tituloRepository.findByDetalleTitulo(datos.titulo())
                .orElseGet(() -> tituloRepository.save(new Titulo(datos.titulo())));

        var mensaje = mensajeRepository.findByDetalleMensaje(datos.mensaje())
                .orElseGet(() -> mensajeRepository.save(new Mensaje(datos.mensaje())));

        var curso = cursoRepository.findByNombre(datos.nombreCurso())
                .orElseGet(() -> cursoRepository.save(new Curso(datos.nombreCurso())));

        // 2. Crear el tópico vinculando los objetos creados
        var topico = new Topico(titulo, mensaje, logueado, curso);
        topicoRepository.save(topico);

        // 3. Generar respuesta DTO
        var detalle = new DatosDetalleTopico(topico);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(detalle);
    } // Esta llave cierra el método registrar

    @GetMapping
    public ResponseEntity<Page<DatosDetalleTopico>> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable paginacion) {
        var pagina = topicoRepository.findAllByActivoTrue(paginacion).map(DatosDetalleTopico::new);
        return ResponseEntity.ok(pagina);
    }

    @PutMapping
    @Transactional
    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizarTopico datos) {
        // 1. Verificar existencia
        var topico = topicoRepository.getReferenceById(datos.id());

        // 2. Ejecutar actualización lógica
        topico.actualizarDatos(datos.titulo(), datos.mensaje());

        // 3. Retornar los datos ya actualizados
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        // 1. Buscamos el tópico por su ID
        var topico = topicoRepository.getReferenceById(id);

        // 2. Ejecutamos el método de desactivación
        topico.desactivarTopico();

        // 3. Retornamos 204 No Content (estándar REST para borrados exitosos)
        return ResponseEntity.noContent().build();
    }
} // Esta es la ÚLTIMA llave del archivo, cierra la clase
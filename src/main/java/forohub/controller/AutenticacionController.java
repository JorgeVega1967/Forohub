package forohub.controller;

import forohub.domain.usuario.DatosAutenticacionUsuario;
import forohub.domain.usuario.Usuario;
import forohub.domain.usuario.UsuarioRepository;
import forohub.infra.security.DatosTokenJWT;
import forohub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository repository;

    @PostMapping
    public ResponseEntity autenticarUsuario(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        try {
            // DIAGNÓSTICO MANUAL
            var usuario = (Usuario) repository.findByEmail(datos.email());
            boolean coincide = new BCryptPasswordEncoder().matches(datos.contrasena(), usuario.getContrasena());

            System.out.println("DIAGNÓSTICO FINAL:");
            System.out.println("¿Coincide el hash?: " + coincide);
            System.out.println("Hash esperado: " + usuario.getContrasena());

            // PROCESO DE AUTENTICACIÓN
            Authentication authToken = new UsernamePasswordAuthenticationToken(datos.email(), datos.contrasena());
            var usuarioAutenticado = manager.authenticate(authToken);
            var tokenJWT = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

            return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));

        } catch (Exception e) {
            System.out.println("ERROR EN LOGIN: " + e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
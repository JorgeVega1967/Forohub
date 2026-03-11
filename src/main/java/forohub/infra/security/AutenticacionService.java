package forohub.infra.security;

import forohub.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var usuario = repository.findByEmail(username);
        if (usuario == null) {
            System.out.println("DIAGNÓSTICO: No se encontró al usuario con email: " + username);
        } else {
            System.out.println("DIAGNÓSTICO: Usuario encontrado. Hash en DB: " + usuario.getPassword());
        }
        return usuario;
    }
}

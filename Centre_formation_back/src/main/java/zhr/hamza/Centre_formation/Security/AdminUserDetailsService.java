package zhr.hamza.Centre_formation.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import zhr.hamza.Centre_formation.Entities.Utilisateur;
import zhr.hamza.Centre_formation.Repositories.UtilisateurRepository;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminUserDetailsService implements UserDetailsService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur=utilisateurRepository.findByNom(username);
        if (utilisateur==null){
            throw new UsernameNotFoundException("user not found");
        }

        List<SimpleGrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(utilisateur.getRole().name())
        );

        return new org.springframework.security.core.userdetails.User(utilisateur.getNom(), utilisateur.getPassword(),
                authorities);
    }
}

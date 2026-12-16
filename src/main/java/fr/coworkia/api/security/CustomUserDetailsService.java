
package fr.coworkia.api.security;

import fr.coworkia.api.entity.User;
import fr.coworkia.api.entity.UserSite;
import fr.coworkia.api.repository.UserRepository;
import fr.coworkia.api.repository.UserSiteRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final UserSiteRepository userSiteRepository;

    public CustomUserDetailsService(
        UserRepository userRepository,
        UserSiteRepository userSiteRepository
    ) {
        this.userRepository = userRepository;
        this.userSiteRepository = userSiteRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
        throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "Utilisateur introuvable : " + username
                )
            );
        // récupération de toutes les associations utilisateur / sites
        List<UserSite> userSites = userSiteRepository.findAllByUserUsername(username);
        if (userSites.isEmpty()) {
            throw new UsernameNotFoundException("Utilisateur non associé à un site");
        }
        // récupération du rôle unique de l'utilisateur
        String roleName = userSites.get(0).getRole().getName();
        // vérification de la cohérence des rôles
        boolean inconsistentRoles = userSites.stream()
            .anyMatch(userSite -> !roleName.equals(userSite.getRole().getName()));
        if (inconsistentRoles) {
            throw new IllegalStateException("L'utilisateur possède plusieurs rôles différents : " + username);
        }
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(roleName);
        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPasswordHash(),
            List.of(authority)
        );
    }
}

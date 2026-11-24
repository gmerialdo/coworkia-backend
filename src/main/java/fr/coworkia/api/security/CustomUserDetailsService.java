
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
    private final Long siteId;

    public CustomUserDetailsService(
        UserRepository userRepository,
        UserSiteRepository userSiteRepository,
        @Value("${coworkia.site-id}") Long siteId
    ) {
        this.userRepository = userRepository;
        this.userSiteRepository = userSiteRepository;
        this.siteId = siteId;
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
        UserSite userSite = userSiteRepository
            .findByUserUsernameAndSiteId(username, siteId)
            .orElseThrow(() ->
                new UsernameNotFoundException(
                    "Utilisateur non associé au site"
                )
            );
        String roleName = userSite.getRole().getName();
        SimpleGrantedAuthority authority =
            new SimpleGrantedAuthority(roleName);
        // construction de UserDetails avec username, password, authority (rôle sur le site)
        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPasswordHash(),
            List.of(authority)
        );
    }
}

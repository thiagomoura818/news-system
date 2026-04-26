package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.User;
import br.cefetmg.petshop.repository.UserRepository;
import br.cefetmg.petshop.security.UsersDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsersDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public UsersDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(login)
                .orElseThrow(()-> new UsernameNotFoundException("Usuario nao encontrado: " + login));
        return new UsersDetails(user);
    }
}

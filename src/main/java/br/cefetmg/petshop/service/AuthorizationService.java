package br.cefetmg.petshop.service;

import br.cefetmg.petshop.config.security.TokenService;
import br.cefetmg.petshop.dto.LoginRequest;
import br.cefetmg.petshop.dto.LoginResponse;
import br.cefetmg.petshop.dto.RegisterRequest;
import br.cefetmg.petshop.model.security.Perfil;
import br.cefetmg.petshop.model.security.Token;
import br.cefetmg.petshop.model.security.Usuario;
import br.cefetmg.petshop.repository.PerfilRepository;
import br.cefetmg.petshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthorizationService implements UserDetailsService {

    private final UserRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    private static final String lockedExceptionMessage = "Email não verificado, acessar a caixa de correios e clicar no link de validação.";
    private static final String DisabledExceptionMessage = "Usuario desabilitado, procure o suporte técnico.";
    private static final String AuthenticationExceptionMessage = "Login ou senha não conferem.";

    public LoginResponse login(
            LoginRequest data,
            AuthenticationManager authenticationManager)
    {
        //Criar este objeto utilizado para a autenticação.
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.getLogin(), data.getSenha());

        //Buscar o usuario no banco para logar na base de sessions autorizadas e não autorizadas.
        var usuario = usuarioRepository.findByLogin(data.getLogin()).orElse(null);

        //Realiza a autenticação e se der erro captura o erro correto.
        Authentication auth = null;
        try{
            auth = authenticationManager.authenticate(usernamePassword);
        }catch(LockedException e){
            log.error(lockedExceptionMessage + " - " + e.getMessage());
            throw new ResponseStatusException(HttpStatus.LOCKED, lockedExceptionMessage, e);
        }catch(DisabledException e){
            log.error(DisabledExceptionMessage + " - " + e.getMessage());
            throw new ResponseStatusException(HttpStatus.LOCKED, DisabledExceptionMessage, e);
        }catch (AuthenticationException e){
            log.error(AuthenticationExceptionMessage + " - " + e.getMessage() + "(" + e.getClass().getName() + ")");
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, AuthenticationExceptionMessage, e);
        }

        Token token = tokenService.generateToken((Usuario) auth.getPrincipal());

        var loginResponseDto = new LoginResponse(token, usuario);

        //var defaultResponseDto = new DefaultResponseDto("Login efetuado com sucesso", 200, loginResponseDto);

        return loginResponseDto;
    }

    public Usuario register(RegisterRequest data) {
        if (usuarioRepository.existsByLogin(data.getLogin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Login já cadastrado.");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(data.getNome());
        usuario.setLogin(data.getLogin());
        usuario.setPassword(passwordEncoder.encode(data.getSenha()));
        usuario.setPerfis(resolvePerfis(data.getPerfis()));

        return usuarioRepository.save(usuario);
    }

    private List<Perfil> resolvePerfis(List<String> nomesPerfis) {
        List<String> nomes = nomesPerfis == null || nomesPerfis.isEmpty()
                ? List.of("USUARIO")
                : nomesPerfis;

        return nomes.stream()
                .map(nome -> nome.toUpperCase(Locale.ROOT))
                .map(nome -> perfilRepository.findByNome(nome)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil não encontrado: " + nome)))
                .toList();
    }

    /*
    public DefaultResponseDto sendRecoveryPassWordLink(AuthenticationDto data) {
        return null;
    }

    public DefaultResponseDto sendRecoveryPassWordEnd(AuthenticationDto data) {
        return null;
    }
    */

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        try{
            return usuarioRepository.findByLogin(login)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado pelo login: " + login));
        }catch (UsernameNotFoundException e){
            throw e;
        }catch (Throwable e){
            throw new UsernameNotFoundException("Erro ao consultar usuário pelo login: " + login + " - " + e.getMessage());
        }
    }
}

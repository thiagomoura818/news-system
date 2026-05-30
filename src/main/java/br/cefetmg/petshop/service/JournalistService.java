package br.cefetmg.petshop.service;

import java.util.List;

import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.security.Usuario;
import br.cefetmg.petshop.dto.JournalistDto;
import br.cefetmg.petshop.repository.JournalistRepository;
import br.cefetmg.petshop.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JournalistService {

    private final JournalistRepository journalistRepository;
    private final UserRepository userRepository;

    public Journalist findByIdJournalist(Long id){
        return journalistRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Informação não encontrada."));
    }

    public JournalistDto findById(Long id){
        Journalist journalist = findByIdJournalist(id);
        return toDto(journalist);
    }

    public List<JournalistDto> findAll(){
        return journalistRepository.findAll().stream().map(
                        this::toDto).toList();

    }

    public JournalistDto insert(JournalistDto journalistDto){
        Journalist journalist = Journalist.builder()
                .name(journalistDto.getName())
                .email(journalistDto.getEmail())
                .usuario(findUsuario(journalistDto.getUsuarioId(), null))
                .build();

        journalist = journalistRepository.save(journalist);
        return toDto(journalist);
    }

    public JournalistDto update(JournalistDto journalistDto){
        Journalist existingJournalist = findByIdJournalist(journalistDto.getId());

        existingJournalist.setName(journalistDto.getName());
        existingJournalist.setEmail(journalistDto.getEmail());
        existingJournalist.setUsuario(findUsuario(journalistDto.getUsuarioId(), existingJournalist.getId()));

        return toDto(journalistRepository.save(existingJournalist));
    }

    public void deleteById(Long id){
        Journalist journalist = findByIdJournalist(id);

        journalistRepository.deleteById(id);
    }

    private Usuario findUsuario(Long usuarioId, Long currentJournalistId) {
        if (usuarioId == null) {
            return null;
        }

        validateUsuarioNotLinked(usuarioId, currentJournalistId);

        return userRepository.findById(usuarioId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));
    }

    private void validateUsuarioNotLinked(Long usuarioId, Long currentJournalistId) {
        journalistRepository.findByUsuarioId(usuarioId)
                .ifPresent(journalist -> {
                    if (journalist.getId().equals(currentJournalistId)) {
                        return;
                    }

                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuário já associado a outro jornalista.");
                });
    }

    private JournalistDto toDto(Journalist journalist) {
        Long usuarioId = journalist.getUsuario() == null ? null : journalist.getUsuario().getId();

        return JournalistDto.builder()
                .id(journalist.getId())
                .email(journalist.getEmail())
                .name(journalist.getName())
                .usuarioId(usuarioId)
                .build();
    }
}

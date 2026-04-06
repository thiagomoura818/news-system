package br.cefetmg.petshop.service;

import java.util.List;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.dto.CategoryDto;
import br.cefetmg.petshop.model.dto.JournalistDto;
import br.cefetmg.petshop.repository.JournalistRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JournalistService {

    private final JournalistRepository journalistRepository;

    public Journalist findByIdJournalist(Long id){
        return journalistRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Informação não encontrada."));
    }

    public JournalistDto findById(Long id){
        Journalist journalist = findByIdJournalist(id);
        JournalistDto journalistDto = JournalistDto.builder()
                .id(journalist.getId())
                .email(journalist.getEmail())
                .name(journalist.getName()).build();
        return journalistDto;
    }

    public List<JournalistDto> findAll(){
        return journalistRepository.findAll().stream().map(
                        journalist-> JournalistDto.builder()
                                .id(journalist.getId())
                                .email(journalist.getEmail())
                                .name(journalist.getName())
                                .build()).toList();

    }

    public JournalistDto insert(JournalistDto journalistDto){
        Journalist journalist = Journalist.builder()
                .name(journalistDto.getName())
                .email(journalistDto.getEmail())
                .build();

        journalist = journalistRepository.save(journalist);
        journalistDto.setId(journalist.getId());

        return journalistDto;
    }

    public JournalistDto update(JournalistDto journalistDto){
        Journalist existingJournalist = findByIdJournalist(journalistDto.getId());

        existingJournalist.setName(journalistDto.getName());
        existingJournalist.setEmail(journalistDto.getEmail());

        journalistRepository.save(existingJournalist);
        return journalistDto;
    }

    public void deleteById(Long id){
        Journalist journalist = findByIdJournalist(id);

        journalistRepository.deleteById(id);
    }

}

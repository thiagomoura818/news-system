package br.cefetmg.petshop.service;

import java.util.List;

import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.repository.JournalistRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JournalistService {

    private final JournalistRepository journalistRepository;

    public Journalist findById(Long id){
        Journalist journalist = journalistRepository.findById(id).orElse(null);
        if (journalist == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Informação não encontrada.");
        }
        return journalist;
    }

    public List<Journalist> findAll(){
        return journalistRepository.findAll();
    }

    public Journalist insert(Journalist journalist){
        journalist.setId(null);
        journalistRepository.save(journalist);
        return journalist;
    }

    public Journalist update(Long id, Journalist journalist){
        Journalist existingJournalist = this.findById(id);

        existingJournalist.setNome(journalist.getNome());
        existingJournalist.setEmail(journalist.getEmail());

        return journalistRepository.save(existingJournalist);
    }

    public Journalist deleteById(Long id){
        Journalist journalist = this.findById(id);
        if (journalist == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado um jornalista com o id: " + id);
        }

        journalistRepository.deleteById(id);

        return journalist;
    }

}

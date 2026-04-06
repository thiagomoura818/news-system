package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.model.JournalistNewsId;
import br.cefetmg.petshop.repository.JournalistNewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JournalistNewsService {
    private final JournalistNewsRepository journalistNewsRepository;

    public JournalistNews findById(Long journalistId, Long newsId){
        JournalistNewsId journalistNewsId = new JournalistNewsId(journalistId, newsId);

        return journalistNewsRepository.findById(journalistNewsId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    /*
    public List<JournalistNews> findJournalistsByNewsId(Long newsId){
        return journalistNewsRepository.findById_NewsId(newsId);
    }*/
}

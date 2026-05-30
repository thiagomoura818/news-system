package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.*;
import br.cefetmg.petshop.dto.NewsDto;
import br.cefetmg.petshop.repository.JournalistNewsRepository;
import br.cefetmg.petshop.repository.NewsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;
    private final JournalistNewsRepository journalistNewsRepository;
    private final JournalistService journalistService;
    private final CategoryService categoryService;

    public News findByIdNews(Long id){
        return newsRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Informação não encontrada."));
    }

    public NewsDto findById(Long id){
        News news = findByIdNews(id);

        return NewsDto.builder()
                .id(news.getId())
                .title(news.getTitle())
                .content(news.getContent())
                .createdAt(news.getCreatedAt())
                .updatedAt(news.getUpdatedAt())
                .publicatedAt(news.getPublicatedAt())
                .categoryId(news.getCategory().getId())
                .journalists(
                        news.getJournalists().stream()
                                .map(Journalist::getId)
                                .toList()
                )
                .build();

    }

    public List<NewsDto> findAll(){
        return newsRepository.findAll().stream()
                .map(news -> NewsDto.builder()
                .id(news.getId())
                .title(news.getTitle())
                .content(news.getContent())
                .createdAt(news.getCreatedAt())
                .updatedAt(news.getUpdatedAt())
                .publicatedAt(news.getPublicatedAt())
                .categoryId(news.getCategory().getId())
                .journalists(
                        news.getJournalists().stream()
                                .map(Journalist::getId)
                                .toList()
                )
                .build()
                )
                .toList();
    }

    public NewsDto insert(NewsDto newsDto){

        News news = News.builder()
                .title(newsDto.getTitle())
                .content(newsDto.getContent())
                .category(categoryService.findByIdCategory(newsDto.getCategoryId()))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .publicated(false)
                .build();

        News savedNews = newsRepository.save(news);
        newsDto.setId(savedNews.getId());
        return newsDto;
    }

    @Transactional
    public NewsDto publicate(Long id){
        News news = findByIdNews(id);

        if(Boolean.TRUE.equals(news.getPublicated()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

        news.setPublicated(true);
        news.setPublicatedAt(LocalDateTime.now());
        news.setUpdatedAt(news.getPublicatedAt());

        newsRepository.save(news);

        return NewsDto.builder()
                .id(news.getId())
                .title(news.getTitle())
                .content(news.getContent())
                .createdAt(news.getCreatedAt())
                .updatedAt(news.getUpdatedAt())
                .publicatedAt(news.getPublicatedAt())
                .categoryId(news.getCategory().getId())
                .journalists(
                        news.getJournalists().stream()
                                .map(Journalist::getId)
                                .toList()
                )
                .build();
    }

    public NewsDto update(NewsDto newsDto){

        News existingNews = this.findByIdNews(newsDto.getId());

        existingNews.setTitle(newsDto.getTitle());
        existingNews.setCategory(categoryService.findByIdCategory(newsDto.getCategoryId()));
        existingNews.setContent(newsDto.getContent());
        existingNews.setUpdatedAt(LocalDateTime.now());

        newsRepository.save(existingNews);
        return newsDto;

    }

    public void deleteById(Long id){
        if(!newsRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Noticia nao encontrada");

        newsRepository.deleteById(id);
    }

    @Transactional
    public JournalistNews addJournalistNews(Long newsId, Long journalistId){
        News news = this.findByIdNews(newsId);
        Journalist journalist = journalistService.findByIdJournalist(journalistId);

        JournalistNewsId relationId = new JournalistNewsId(journalistId, newsId);
        if(journalistNewsRepository.existsById(relationId)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A relacao entre noticia e jornailsta já existe");
        }

        JournalistNews journalistNews = new JournalistNews(relationId, journalist, news);
        return journalistNewsRepository.save(journalistNews);
    }

    @Transactional
    public void removeJournalistFromNews(Long newsId, Long journalistId){
        this.findById(newsId);
        journalistService.findById(journalistId);

        JournalistNewsId relationId = new JournalistNewsId(journalistId, newsId);
        if(!journalistNewsRepository.existsById(relationId)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "A relação entre o jornalista e noticia não existe.");
        }

        journalistNewsRepository.deleteById(relationId);
    }

}

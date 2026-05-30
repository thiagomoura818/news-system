package br.cefetmg.petshop.controller;


import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.dto.NewsDto;
import br.cefetmg.petshop.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/{id}")
    public ResponseEntity<NewsDto> findById(@PathVariable Long id) {
        NewsDto news = newsService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(news);
    }

    @GetMapping("")
    public ResponseEntity<List<NewsDto>> findAll() {
        List<NewsDto> news = newsService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(news);
    }

    @PostMapping("")
    public ResponseEntity<NewsDto> insert(@RequestBody @Valid NewsDto news) {
        NewsDto createdNews = newsService.insert(news);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNews);
    }

    @PutMapping("")
    public ResponseEntity<NewsDto> update(@RequestBody NewsDto news) {
        NewsDto updatedNews = newsService.update(news);
        return ResponseEntity.status(HttpStatus.OK).body(updatedNews);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        newsService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/{newsId}/journalists/{journalistId}")
    public ResponseEntity<JournalistNews> addJournalistNews(@PathVariable Long newsId, @PathVariable Long journalistId) {
        JournalistNews journalistNews = newsService.addJournalistNews(newsId, journalistId);
        return ResponseEntity.status(HttpStatus.CREATED).body(journalistNews);
    }

    @DeleteMapping("/{newsId}/journalists/{journalistId}")
    public ResponseEntity<Void> removeJournalistFromNews(@PathVariable Long newsId, @PathVariable Long journalistId) {
        newsService.removeJournalistFromNews(newsId, journalistId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/publicate/{id}")
    public ResponseEntity<NewsDto> publicate(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(newsService.publicate(id));
    }
}

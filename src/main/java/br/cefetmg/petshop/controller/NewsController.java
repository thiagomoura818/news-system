package br.cefetmg.petshop.controller;


import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.model.News;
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
    public ResponseEntity<News> findById(@PathVariable Long id) {
        News news = newsService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(news);
    }

    @GetMapping("")
    public ResponseEntity<List<News>> findAll() {
        List<News> news = newsService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(news);
    }

    @PostMapping("")
    public ResponseEntity<News> insert(@RequestBody @Valid News news) {
        News createdNews = newsService.insert(news);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdNews);
    }

    @PutMapping("/{id}")
    public ResponseEntity<News> update(@PathVariable Long id, @RequestBody News news) {
        News updatedNews = newsService.update(id, news);
        return ResponseEntity.status(HttpStatus.OK).body(updatedNews);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        newsService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/{newsId}/journalists/{journalistId}")
    public ResponseEntity<JournalistNews> addAlunoToDisciplina(@PathVariable Long newsId, @PathVariable Long journalistId) {
        JournalistNews journalistNews = newsService.addJournalistNews(newsId, journalistId);
        return ResponseEntity.status(HttpStatus.CREATED).body(journalistNews);
    }

    @DeleteMapping("/{newsId}/journalists/{journalistId}")
    public ResponseEntity<Void> removeAlunoFromDisciplina(@PathVariable Long newsId, @PathVariable Long journalistId) {
        newsService.removeJournalistFromNews(newsId, journalistId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.model.JournalistNewsId;
import br.cefetmg.petshop.model.News;
import br.cefetmg.petshop.repository.JournalistNewsRepository;
import br.cefetmg.petshop.repository.NewsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepository;
    private final JournalistNewsRepository journalistNewsRepository;
    private final JournalistService journalistService;
    private final CategoryService categoryService;

    public News findById(Long id){
        return newsRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Informação não encontrada."));
    }

    public List<News> findAll(){
        return newsRepository.findAll();
    }

    public News insert(News news){

        List<JournalistNews> relationsFromRequest = news.getJournalistNews();

        news.setId(null);
        news.setJournalistNews(null);

        News savedNews = newsRepository.save(news);

        if(relationsFromRequest == null || relationsFromRequest.isEmpty()) return savedNews;

        relationsFromRequest.forEach(relations->{
            Long journalistId = relations.getJournalist().getId();
            Journalist journalist = journalistService.findById(journalistId);

            JournalistNewsId relationId = new JournalistNewsId(journalistId, savedNews.getId());
            JournalistNews journalistNews = new JournalistNews(relationId, journalist, savedNews);

            JournalistNews savedJournalistNews = journalistNewsRepository.save(journalistNews);
        });

        return savedNews;
    }

    public News update(Long id, News news){

        News existingNews = this.findById(id);

        existingNews.setTitle(news.getTitle());
        existingNews.setCategory(news.getCategory());
        existingNews.setContent(news.getContent());

        return newsRepository.save(existingNews);

    }

    public void deleteById(Long id){
        if(!newsRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Noticia nao encontrada");

        newsRepository.deleteById(id);
    }

    @Transactional
    public JournalistNews addJournalistNews(Long newsId, Long journalistId){
        News news = this.findById(newsId);
        Journalist journalist = journalistService.findById(journalistId);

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

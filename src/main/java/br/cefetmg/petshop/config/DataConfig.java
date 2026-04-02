package br.cefetmg.petshop.config;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.News;
import br.cefetmg.petshop.repository.JournalistRepository;
import br.cefetmg.petshop.repository.NewsRepository;
import br.cefetmg.petshop.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataConfig implements CommandLineRunner {
    private final JournalistRepository journalistRepository;
    private final NewsRepository newsRepository;
    private final NewsService newsService;

    @Override
    public void run(String... args) throws Exception{
        if(journalistRepository.count()==0 && newsRepository.count()==0){
            Journalist journalist1 = Journalist.builder().nome("Thiago").email("thiagovjmoura@gmail.com").build();
            Journalist journalist2 = Journalist.builder().nome("Cristiano").email("cr7@gmail.com").build();

            journalistRepository.saveAll(List.of(journalist1, journalist2));

            Category category = Category.builder().categoryName("Esportes").build();
            News news = News.builder()
                    .title("Cruzeiro finalmente ganha a primeira partida do brasileirão 2026").build();

            News savedNews = newsService.insert(news);
            newsService.addAlunoDisciplina(savedNews.getId(), journalist1.getId());

            System.out.println("Feito!");
        }
    }

}

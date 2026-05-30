package br.cefetmg.petshop.config;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.News;
import br.cefetmg.petshop.model.security.Perfil;
import br.cefetmg.petshop.model.security.Permissao;
import br.cefetmg.petshop.repository.CategoryRepository;
import br.cefetmg.petshop.repository.JournalistRepository;
import br.cefetmg.petshop.repository.NewsRepository;
import br.cefetmg.petshop.repository.PerfilRepository;
import br.cefetmg.petshop.repository.PermissaoRepository;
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
    private final CategoryRepository categoryRepository;
    private final PerfilRepository perfilRepository;
    private final PermissaoRepository permissaoRepository;

    @Override
    public void run(String... args) throws Exception{
        seedSecurity();

        if(journalistRepository.count()==0 && newsRepository.count()==0){
            Journalist journalist1 = Journalist.builder().name("Thiago").email("thiagovjmoura@gmail.com").build();
            Journalist journalist2 = Journalist.builder().name("Cristiano").email("cr7@gmail.com").build();

            journalistRepository.saveAll(List.of(journalist1, journalist2));

            Category category = Category.builder().categoryName("Esportes").build();
            category = categoryRepository.save(category);
            News news = News.builder()
                    .title("Cruzeiro finalmente ganha a primeira partida do brasileirão 2026")
                    .content("Cruzeiro finalmente ganhou!")
                    .category(category).build();

            News savedNews = newsRepository.save(news);
            newsService.addJournalistNews(savedNews.getId(), journalist1.getId());

            System.out.println("Feito!");
        }
    }

    private void seedSecurity() {
        Permissao lerNoticias = findOrCreatePermissao("NOTICIA_LEITURA");
        Permissao escreverNoticias = findOrCreatePermissao("NOTICIA_ESCRITA");
        Permissao administrar = findOrCreatePermissao("ADMIN");

        findOrCreatePerfil("USUARIO", List.of(lerNoticias));
        findOrCreatePerfil("JORNALISTA", List.of(lerNoticias, escreverNoticias));
        findOrCreatePerfil("ADMIN", List.of(lerNoticias, escreverNoticias, administrar));
    }

    private Permissao findOrCreatePermissao(String nome) {
        return permissaoRepository.findByNome(nome).orElseGet(() -> {
            Permissao permissao = new Permissao();
            permissao.setNome(nome);
            return permissaoRepository.save(permissao);
        });
    }

    private Perfil findOrCreatePerfil(String nome, List<Permissao> permissoes) {
        return perfilRepository.findByNome(nome).orElseGet(() -> {
            Perfil perfil = new Perfil();
            perfil.setNome(nome);
            perfil.setPermissoes(permissoes);
            return perfilRepository.save(perfil);
        });
    }
}

package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.model.JournalistNewsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalistNewsRepository extends JpaRepository<JournalistNews, JournalistNewsId> {
    //List<JournalistNews> findById_NewsId(Long newsId);
}

package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.JournalistNews;
import br.cefetmg.petshop.model.JournalistNewsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JournalistNewsRepository extends JpaRepository<JournalistNews, JournalistNewsId> {

}

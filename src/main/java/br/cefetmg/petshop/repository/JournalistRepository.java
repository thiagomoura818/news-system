package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.Journalist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JournalistRepository extends JpaRepository<Journalist, Long> {

}

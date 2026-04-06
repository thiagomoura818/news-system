package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.Commentary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentaryRepository extends JpaRepository<Commentary, Long> {
    /*@Query("SELECT c FROM Commentary c WHERE c.news.id = :id")
    List<Commentary> findCommentariesByNewsId(@Param("id") Long id);*/
}

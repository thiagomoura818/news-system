package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.Commentary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommentaryRepository extends JpaRepository<Commentary, Long> {
    List<Commentary> findCommentariesByNewsId(Long id);

    @Query("SELECT c FROM commentary c WHERE c.approved = false")
    List<Commentary> findNotApproved();

    @Query("SELECT c FROM commentary c WHERE c.approved = true")
    List<Commentary> findApproved();
}

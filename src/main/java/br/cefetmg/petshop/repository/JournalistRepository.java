package br.cefetmg.petshop.repository;

import br.cefetmg.petshop.model.Journalist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JournalistRepository extends JpaRepository<Journalist, Long> {
    Optional<Journalist> findByUsuarioId(Long usuarioId);

}

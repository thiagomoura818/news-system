package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.Commentary;
import br.cefetmg.petshop.dto.CommentaryDto;
import br.cefetmg.petshop.repository.CommentaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentaryService {
    private final CommentaryRepository commentaryRepository;
    private final NewsService newsService;

    public Commentary findByIdCommentary(Long id){
       return commentaryRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public CommentaryDto findById(Long id){
        Commentary commentary = findByIdCommentary(id);

        return CommentaryDto.builder()
                .id(commentary.getId())
                .email(commentary.getEmail())
                .newsId(commentary.getNews().getId())
                .message(commentary.getMessage())
                .approved(commentary.getApproved())
                .name(commentary.getName()).build();
    }

    public List<CommentaryDto> findAll(){
        return commentaryRepository.findAll().stream().map(
                commentary -> CommentaryDto.builder()
                .id(commentary.getId())
                .name(commentary.getName())
                .email(commentary.getEmail())
                .message(commentary.getMessage())
                .approved(commentary.getApproved())
                .newsId(commentary.getNews().getId())
                .build()).toList();

    }

    public CommentaryDto insert(CommentaryDto commentaryDto){
        Commentary commentary = Commentary.builder()
                .name(commentaryDto.getName())
                .email(commentaryDto.getEmail())
                .message(commentaryDto.getMessage())
                .news(newsService.findByIdNews(commentaryDto.getNewsId()))
                .approved(false)
                .build();

        commentary = commentaryRepository.save(commentary);
        commentaryDto.setId(commentary.getId());
        return commentaryDto;
    }


    public CommentaryDto approveCommentary(Long id){
        Commentary commentary = findByIdCommentary(id);

        if(Boolean.TRUE.equals(commentary.getApproved())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O comentário já está aprovado.");
        }
        commentary.setApproved(true);
        commentaryRepository.save(commentary);
        return CommentaryDto.builder()
                .id(commentary.getId())
                .email(commentary.getEmail())
                .newsId(commentary.getNews().getId())
                .message(commentary.getMessage())
                .approved(commentary.getApproved())
                .name(commentary.getName()).build();

    }

    public CommentaryDto disapproveCommentary(Long id){
        Commentary commentary = findByIdCommentary(id);

        if(Boolean.FALSE.equals(commentary.getApproved())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O comentário não está aprovado");
        }
        commentary.setApproved(false);
        commentaryRepository.save(commentary);
        return CommentaryDto.builder()
                .id(commentary.getId())
                .email(commentary.getEmail())
                .newsId(commentary.getNews().getId())
                .message(commentary.getMessage())
                .approved(commentary.getApproved())
                .name(commentary.getName()).build();

    }

    public List<CommentaryDto> findCommentariesByNewsId(Long id){
        return commentaryRepository.findCommentariesByNewsId(id).stream().map(
                commentary -> CommentaryDto.builder()
                        .id(commentary.getId())
                        .newsId(id)
                        .name(commentary.getName())
                        .email(commentary.getEmail())
                        .message(commentary.getMessage())
                        .approved(commentary.getApproved())
                        .build()
        ).toList();
    }

    public List<CommentaryDto> findApprovedCommentaries(){
        return commentaryRepository.findApproved().stream().map(
                commentary -> CommentaryDto.builder()
                        .id(commentary.getId())
                        .newsId(commentary.getNews().getId())
                        .name(commentary.getName())
                        .email(commentary.getEmail())
                        .message(commentary.getMessage())
                        .approved(commentary.getApproved())
                        .build()
        ).toList();
    }

    public List<CommentaryDto> findNotApprovedCommentaries(){
        return commentaryRepository.findNotApproved().stream().map(
                commentary -> CommentaryDto.builder()
                        .id(commentary.getId())
                        .newsId(commentary.getNews().getId())
                        .name(commentary.getName())
                        .email(commentary.getEmail())
                        .message(commentary.getMessage())
                        .approved(commentary.getApproved())
                        .build()
        ).toList();
    }
}

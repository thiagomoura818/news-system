package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.dto.CommentaryDto;
import br.cefetmg.petshop.service.CommentaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/commentary")
public class CommentaryController {

    private final CommentaryService commentaryService;

    @GetMapping("")
    public ResponseEntity<List<CommentaryDto>> findAll(){
        List<CommentaryDto> commentaryDtoList = commentaryService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(commentaryDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentaryDto> findById(@PathVariable Long id){
        CommentaryDto commentaryDto = commentaryService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(commentaryDto);
    }

    @PostMapping("")
    public ResponseEntity<CommentaryDto> insert(@RequestBody @Valid CommentaryDto commentaryDto){
        CommentaryDto createdCommentary = commentaryService.insert(commentaryDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCommentary);
    }

    @PutMapping("/approve/{id}")
    public ResponseEntity<CommentaryDto> approve(@PathVariable Long id){
        CommentaryDto commentary = commentaryService.approveCommentary(id);
        return ResponseEntity.status(HttpStatus.OK).body(commentary);
    }

    @PutMapping("/disapprove/{id}")
    public ResponseEntity<CommentaryDto> disapprove(@PathVariable Long id){
        CommentaryDto commentary = commentaryService.disapproveCommentary(id);
        return ResponseEntity.status(HttpStatus.OK).body(commentary);
    }

    @GetMapping("/news/{id}")
    public ResponseEntity<List<CommentaryDto>> findCommentariesByNewsId(@PathVariable Long id){
        List<CommentaryDto> commentary = commentaryService.findCommentariesByNewsId(id);
        return ResponseEntity.status(HttpStatus.OK).body(commentary);
    }

    @GetMapping("/approved")
    public ResponseEntity<List<CommentaryDto>> findApprovedCommentaries(){
        List<CommentaryDto> commentary = commentaryService.findApprovedCommentaries();
        return ResponseEntity.status(HttpStatus.OK).body(commentary);
    }
    @GetMapping("/disapproved")
    public ResponseEntity<List<CommentaryDto>> findNotApprovedCommentaries(){
        List<CommentaryDto> commentary = commentaryService.findNotApprovedCommentaries();
        return ResponseEntity.status(HttpStatus.OK).body(commentary);
    }
}

package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.dto.JournalistDto;
import br.cefetmg.petshop.service.JournalistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/journalist")
public class JournalistController {

    private final JournalistService journalistService;

    @GetMapping("/{id}")
    public ResponseEntity<JournalistDto> findById(@PathVariable Long id){
        JournalistDto journalist = journalistService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(journalist);
    }

    @GetMapping("")
    public ResponseEntity<List<JournalistDto>> findAll(){
        List<JournalistDto> journalists = journalistService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(journalists);
    }

    @PostMapping("")
    public ResponseEntity<JournalistDto> insert(@RequestBody @Valid JournalistDto journalist){
        JournalistDto createdJournalist = journalistService.insert(journalist);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdJournalist);
    }

    @PutMapping("")
    public ResponseEntity<JournalistDto> update(@RequestBody JournalistDto journalist){
        JournalistDto updatedJournalist = journalistService.update(journalist);
        return ResponseEntity.status(HttpStatus.OK).body(updatedJournalist);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        journalistService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}

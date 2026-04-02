package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.model.Journalist;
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
    public ResponseEntity<Journalist> findById(@PathVariable Long id){
        Journalist journalist = journalistService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(journalist);
    }

    @GetMapping("")
    public ResponseEntity<List<Journalist>> findAll(){
        List<Journalist> journalists = journalistService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(journalists);
    }

    @PostMapping("")
    public ResponseEntity<Journalist> insert(@RequestBody @Valid Journalist journalist){
        Journalist createdJournalist = journalistService.insert(journalist);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdJournalist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Journalist> update(@PathVariable Long id, @RequestBody Journalist journalist){
        Journalist updatedJournalist = journalistService.update(id, journalist);
        return ResponseEntity.status(HttpStatus.OK).body(updatedJournalist);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        journalistService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}

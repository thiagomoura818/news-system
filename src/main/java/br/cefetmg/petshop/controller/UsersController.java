package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.model.User;
import br.cefetmg.petshop.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user){
        try{
            User newUser = usersService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
        }catch (IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<User> getUsersList(){
        return usersService.getUsersList();
    }
}

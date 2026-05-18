
package com.example.disneyinfinity.controller;

import com.example.disneyinfinity.model.CharacterEntity;
import com.example.disneyinfinity.repository.CharacterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
@RequiredArgsConstructor
@CrossOrigin
public class CharacterController {

    private final CharacterRepository repository;

    @GetMapping
    public List<CharacterEntity> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public CharacterEntity create(@RequestBody CharacterEntity entity) {
        return repository.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

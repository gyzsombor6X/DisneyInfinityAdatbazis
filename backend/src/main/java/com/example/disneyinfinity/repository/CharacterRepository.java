
package com.example.disneyinfinity.repository;

import com.example.disneyinfinity.model.CharacterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<CharacterEntity, Long> {
}

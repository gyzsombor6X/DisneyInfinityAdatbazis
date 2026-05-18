
package com.example.disneyinfinity.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CharacterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; //ez a karakter nevét tartalmazza
    private String franchise; //ez tartalmazza, hogy egy karakter melyik univerzumhoz kapcsolódik
    private Integer version; //ez tartalmazza, hogy a karakter a Disney Infinity melyik verziójában jelent meg
}

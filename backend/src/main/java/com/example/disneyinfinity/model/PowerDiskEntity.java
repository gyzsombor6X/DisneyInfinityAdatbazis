
package com.example.disneyinfinity.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PowerDiskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; //a Power Disc neve
    private String type; //a Power Disc típusa (korong vagy kocka)
    private Integer rarity; //a Power Disc ritkasága
    private Integer version; //a Power Disc verziója
    private String effectType;
}

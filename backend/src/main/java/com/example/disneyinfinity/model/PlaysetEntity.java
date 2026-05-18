
package com.example.disneyinfinity.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlaysetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; //ez tartalmazza a playset nevét
    private Integer version; //ez tartalmazza, hogy melyik verzióban jött ki a playset
}

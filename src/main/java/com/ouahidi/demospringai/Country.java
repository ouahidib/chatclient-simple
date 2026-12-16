package com.ouahidi.demospringai;

import lombok.*;

import java.util.List;


@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @ToString @Builder
public class Country {
    private String nom;
    private Long population;          // au lieu de Integer
    private List<String> flagColors;  // au lieu de String
}

package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;

public class ProjetMapper {

    public static Projet toEntity(ProjetDTO dto) {
        Projet projet = new Projet();
        projet.setSujet(dto.getSujet());
        return projet;
    }

    public static void updateEntity(
            ProjetDTO dto, Projet projet) {

        projet.setSujet(dto.getSujet());
    }
}
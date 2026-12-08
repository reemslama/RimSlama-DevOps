package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;

public class EquipeMapper {

    public static Equipe toEntity(EquipeDTO dto) {
        Equipe equipe = new Equipe();
        equipe.setNom(dto.getNom());
        equipe.setSpecialite(dto.getSpecialite());
        return equipe;
    }

    public static void updateEntity(
            EquipeDTO dto, Equipe equipe) {

        equipe.setNom(dto.getNom());
        equipe.setSpecialite(dto.getSpecialite());
    }
}
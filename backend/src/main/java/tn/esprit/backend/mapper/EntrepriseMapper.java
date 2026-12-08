package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;

public class EntrepriseMapper {

    public static Entreprise toEntity(EntrepriseDTO dto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());
        return entreprise;
    }

    public static void updateEntity(
            EntrepriseDTO dto, Entreprise entreprise) {

        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());
    }
}
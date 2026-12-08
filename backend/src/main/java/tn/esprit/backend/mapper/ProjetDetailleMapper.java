package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;

public class ProjetDetailleMapper {

    public static ProjetDetaille toEntity(ProjetDetailleDTO dto) {

        ProjetDetaille projetDetaille = new ProjetDetaille();

        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());

        return projetDetaille;
    }

    public static void updateEntity(
            ProjetDetailleDTO dto,
            ProjetDetaille projetDetaille) {

        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());
    }
}
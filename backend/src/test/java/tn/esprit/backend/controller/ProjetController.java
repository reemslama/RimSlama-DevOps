package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController controller;

    @Test
    void testAddProjet() {
        Projet projet = mock(Projet.class);
        when(projetService.addProjet(projet)).thenReturn(projet);

        assertEquals(projet, controller.addProjet(projet));
    }

    @Test
    void testUpdateProjet() {
        Projet projet = mock(Projet.class);
        when(projetService.updateProjet(projet)).thenReturn(projet);

        assertEquals(projet, controller.updateProjet(projet));
    }

    @Test
    void testDeleteProjet() {
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = mock(Projet.class);
        when(projetService.getProjetById(1L)).thenReturn(projet);

        assertEquals(projet, controller.getProjetById(1L));
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(mock(Projet.class));
        when(projetService.getAllProjets()).thenReturn(projets);

        assertEquals(projets, controller.getAllProjets());
    }
}
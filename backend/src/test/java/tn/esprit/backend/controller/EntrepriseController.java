package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController controller;

    @Test
    void testAddEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.addEntreprise(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise, controller.addEntreprise(entreprise));
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.updateEntreprise(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise, controller.updateEntreprise(entreprise));
    }

    @Test
    void testDeleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.getEntrepriseById(1L))
                .thenReturn(entreprise);

        assertEquals(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(mock(Entreprise.class));
        when(entrepriseService.getAllEntreprises())
                .thenReturn(entreprises);

        assertEquals(entreprises, controller.getAllEntreprises());
    }
}
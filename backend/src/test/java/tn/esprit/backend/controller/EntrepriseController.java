package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EntrepriseDTO;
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
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setNom("Esprit");
        dto.setAdresse("Tunis");

        when(entrepriseService.addEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Entreprise result = controller.addEntreprise(dto);

        assertEquals("Esprit", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        assertNull(result.getId());

        verify(entrepriseService).addEntreprise(any(Entreprise.class));
    }

    @Test
    void testUpdateEntreprise() {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(1L);
        dto.setNom("Nouveau nom");
        dto.setAdresse("Ariana");

        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);

        when(entrepriseService.getEntrepriseById(1L))
                .thenReturn(entreprise);

        when(entrepriseService.updateEntreprise(entreprise))
                .thenReturn(entreprise);

        Entreprise result = controller.updateEntreprise(dto);

        assertEquals(1L, result.getId());
        assertEquals("Nouveau nom", result.getNom());
        assertEquals("Ariana", result.getAdresse());
    }

    @Test
    void testUpdateEntrepriseWithoutId() {
        EntrepriseDTO dto = new EntrepriseDTO();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEntreprise(dto));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(entrepriseService);
    }

    @Test
    void testUpdateEntrepriseNotFound() {
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(99L);

        when(entrepriseService.getEntrepriseById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEntreprise(dto));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(entrepriseService, never())
                .updateEntreprise(any());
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
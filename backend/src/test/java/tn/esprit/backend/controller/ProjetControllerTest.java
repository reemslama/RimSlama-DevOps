package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDTO;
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
        ProjetDTO dto = new ProjetDTO();
        dto.setSujet("Pipeline DevOps");

        when(projetService.addProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Projet result = controller.addProjet(dto);

        assertEquals("Pipeline DevOps", result.getSujet());
        assertNull(result.getId());
    }

    @Test
    void testUpdateProjet() {
        ProjetDTO dto = new ProjetDTO();
        dto.setId(1L);
        dto.setSujet("Integration SonarQube");

        Projet projet = new Projet();
        projet.setId(1L);

        when(projetService.getProjetById(1L))
                .thenReturn(projet);

        when(projetService.updateProjet(projet))
                .thenReturn(projet);

        Projet result = controller.updateProjet(dto);

        assertEquals(1L, result.getId());
        assertEquals("Integration SonarQube", result.getSujet());
    }

    @Test
    void testUpdateProjetWithoutId() {
        ProjetDTO dto = new ProjetDTO();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjet(dto));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(projetService);
    }

    @Test
    void testUpdateProjetNotFound() {
        ProjetDTO dto = new ProjetDTO();
        dto.setId(99L);

        when(projetService.getProjetById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjet(dto));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(projetService, never()).updateProjet(any());
    }

    @Test
    void testDeleteProjet() {
        controller.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = mock(Projet.class);

        when(projetService.getProjetById(1L))
                .thenReturn(projet);

        assertEquals(projet, controller.getProjetById(1L));
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(mock(Projet.class));

        when(projetService.getAllProjets())
                .thenReturn(projets);

        assertEquals(projets, controller.getAllProjets());
    }
}
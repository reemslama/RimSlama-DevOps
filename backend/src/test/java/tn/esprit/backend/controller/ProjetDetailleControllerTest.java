package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController controller;

    @Test
    void testAddProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setDescription("Application web");
        dto.setTechnologie("Spring Boot");
        dto.setCoutProvisoire(5000.0);
        dto.setDateDebut(LocalDate.of(2026, 12, 8));

        when(projetDetailleService.addProjetDetaille(
                any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetaille result = controller.addProjetDetaille(dto);

        assertEquals("Application web", result.getDescription());
        assertEquals("Spring Boot", result.getTechnologie());
        assertEquals(5000.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 8), result.getDateDebut());
        assertNull(result.getId());
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(1L);
        dto.setDescription("Application DevOps");
        dto.setTechnologie("Jenkins");
        dto.setCoutProvisoire(7000.0);
        dto.setDateDebut(LocalDate.of(2026, 12, 10));

        Projet projet = new Projet();

        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        detail.setProjet(projet);

        when(projetDetailleService.getProjetDetailleById(1L))
                .thenReturn(detail);

        when(projetDetailleService.updateProjetDetaille(detail))
                .thenReturn(detail);

        ProjetDetaille result = controller.updateProjetDetaille(dto);

        assertEquals(1L, result.getId());
        assertEquals("Application DevOps", result.getDescription());
        assertEquals("Jenkins", result.getTechnologie());
        assertEquals(7000.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 10), result.getDateDebut());
        assertSame(projet, result.getProjet());
    }

    @Test
    void testUpdateProjetDetailleWithoutId() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjetDetaille(dto));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(projetDetailleService);
    }

    @Test
    void testUpdateProjetDetailleNotFound() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(99L);

        when(projetDetailleService.getProjetDetailleById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateProjetDetaille(dto));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(projetDetailleService, never())
                .updateProjetDetaille(any());
    }

    @Test
    void testDeleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleService.getProjetDetailleById(1L))
                .thenReturn(detail);

        assertEquals(detail, controller.getProjetDetailleById(1L));
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> details =
                List.of(mock(ProjetDetaille.class));

        when(projetDetailleService.getAllProjetsDetailles())
                .thenReturn(details);

        assertEquals(details, controller.getAllProjetsDetailles());
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        List<ProjetDetaille> details =
                List.of(mock(ProjetDetaille.class));

        when(projetDetailleService.getProjetDetaillesByProjet(1L))
                .thenReturn(details);

        assertEquals(details,
                controller.getProjetDetaillesByProjet(1L));
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L))
                .thenReturn(detail);

        assertEquals(detail,
                controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
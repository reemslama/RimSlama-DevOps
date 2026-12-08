package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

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
        ProjetDetaille detail = mock(ProjetDetaille.class);
        when(projetDetailleService.addProjetDetaille(detail))
                .thenReturn(detail);

        assertEquals(detail, controller.addProjetDetaille(detail));
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        when(projetDetailleService.updateProjetDetaille(detail))
                .thenReturn(detail);

        assertEquals(detail, controller.updateProjetDetaille(detail));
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
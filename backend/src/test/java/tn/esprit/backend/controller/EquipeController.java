package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController controller;

    @Test
    void testAddEquipe() {
        EquipeDTO dto = new EquipeDTO();
        dto.setNom("Equipe DevOps");
        dto.setSpecialite("DevOps");

        when(equipeService.addEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Equipe result = controller.addEquipe(dto);

        assertEquals("Equipe DevOps", result.getNom());
        assertEquals("DevOps", result.getSpecialite());
        assertNull(result.getId());
    }

    @Test
    void testUpdateEquipe() {
        EquipeDTO dto = new EquipeDTO();
        dto.setId(1L);
        dto.setNom("Equipe Software");
        dto.setSpecialite("Java");

        Entreprise entreprise = new Entreprise();

        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setEntreprise(entreprise);

        when(equipeService.getEquipeById(1L))
                .thenReturn(equipe);

        when(equipeService.updateEquipe(equipe))
                .thenReturn(equipe);

        Equipe result = controller.updateEquipe(dto);

        assertEquals(1L, result.getId());
        assertEquals("Equipe Software", result.getNom());
        assertEquals("Java", result.getSpecialite());
        assertSame(entreprise, result.getEntreprise());
    }

    @Test
    void testUpdateEquipeWithoutId() {
        EquipeDTO dto = new EquipeDTO();

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEquipe(dto));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(equipeService);
    }

    @Test
    void testUpdateEquipeNotFound() {
        EquipeDTO dto = new EquipeDTO();
        dto.setId(99L);

        when(equipeService.getEquipeById(99L))
                .thenReturn(null);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> controller.updateEquipe(dto));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(equipeService, never()).updateEquipe(any());
    }

    @Test
    void testDeleteEquipe() {
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = mock(Equipe.class);

        when(equipeService.getEquipeById(1L))
                .thenReturn(equipe);

        assertEquals(equipe, controller.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(mock(Equipe.class));

        when(equipeService.getAllEquipes())
                .thenReturn(equipes);

        assertEquals(equipes, controller.getAllEquipes());
    }

    @Test
    void testGetEquipesByEntreprise() {
        List<Equipe> equipes = List.of(mock(Equipe.class));

        when(equipeService.getEquipesByEntreprise(1L))
                .thenReturn(equipes);

        assertEquals(equipes, controller.getEquipesByEntreprise(1L));
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToEntreprise(1L, 2L))
                .thenReturn(equipe);

        assertEquals(equipe,
                controller.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToProjet(1L, 2L))
                .thenReturn(equipe);

        assertEquals(equipe,
                controller.assignEquipeToProjet(1L, 2L));
    }
}
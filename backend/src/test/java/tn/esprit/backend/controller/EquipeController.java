package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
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
        Equipe equipe = mock(Equipe.class);
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);

        assertEquals(equipe, controller.addEquipe(equipe));
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);

        assertEquals(equipe, controller.updateEquipe(equipe));
    }

    @Test
    void testDeleteEquipe() {
        controller.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);

        assertEquals(equipe, controller.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeService.getAllEquipes()).thenReturn(equipes);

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
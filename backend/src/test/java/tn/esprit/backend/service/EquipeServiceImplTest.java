package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = mock(Equipe.class);
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        assertEquals(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void testGetEquipeNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeRepository.findAll()).thenReturn(equipes);

        assertEquals(equipes, equipeService.getAllEquipes());
    }

    @Test
    void testGetEquipesByEntreprise() {
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(equipes);

        assertEquals(equipes,
                equipeService.getEquipesByEntreprise(1L));
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = mock(Equipe.class);
        Entreprise entreprise = mock(Entreprise.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe,
                equipeService.assignEquipeToEntreprise(1L, 2L));

        verify(equipe).setEntreprise(entreprise);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = mock(Equipe.class, RETURNS_DEEP_STUBS);
        Projet projet = mock(Projet.class);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe,
                equipeService.assignEquipeToProjet(1L, 2L));

        verify(equipe.getProjets()).add(projet);
        verify(equipeRepository).save(equipe);
    }
}
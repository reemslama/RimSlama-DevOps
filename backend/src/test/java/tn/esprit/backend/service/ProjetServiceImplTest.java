package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        Projet projet = mock(Projet.class);
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = mock(Projet.class);
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.updateProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = mock(Projet.class);

        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        assertEquals(projet, projetService.getProjetById(1L));
    }

    @Test
    void testGetProjetNotFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(1L));
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(mock(Projet.class));

        when(projetRepository.findAll()).thenReturn(projets);

        assertEquals(projets, projetService.getAllProjets());
    }
}
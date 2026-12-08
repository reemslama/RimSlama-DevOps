package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise,
                entrepriseService.addEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        assertEquals(entreprise,
                entrepriseService.updateEntreprise(entreprise));
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise entreprise = mock(Entreprise.class);

        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));

        assertEquals(entreprise,
                entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void testGetEntrepriseNotFound() {
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises =
                List.of(mock(Entreprise.class));

        when(entrepriseRepository.findAll())
                .thenReturn(entreprises);

        assertEquals(entreprises,
                entrepriseService.getAllEntreprises());
    }
}
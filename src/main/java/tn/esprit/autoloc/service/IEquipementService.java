package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.Equipement;

public interface IEquipementService {
    Equipement findById(Long id);

    List<Equipement> findAll();
}

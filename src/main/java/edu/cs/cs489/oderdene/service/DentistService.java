package edu.cs.cs489.oderdene.service;

import edu.cs.cs489.oderdene.model.Dentist;

import java.util.List;

public interface DentistService {

    List<Dentist> getAllDentists();

    Dentist addNewDentist(Dentist newDentist);
}

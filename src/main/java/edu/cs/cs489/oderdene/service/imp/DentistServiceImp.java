package edu.cs.cs489.oderdene.service.imp;

import edu.cs.cs489.oderdene.model.Dentist;
import edu.cs.cs489.oderdene.repository.DentistRepository;
import edu.cs.cs489.oderdene.service.DentistService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DentistServiceImp implements DentistService {

    private DentistRepository dentistRepository;

    public DentistServiceImp(DentistRepository dentistRepository) {
        this.dentistRepository = dentistRepository;
    }


    @Override
    public List<Dentist> getAllDentists() {
        return dentistRepository.findAll();
    }

    @Override
    public Dentist addNewDentist(Dentist newDentist) {
        return dentistRepository.save(newDentist);
    }
}

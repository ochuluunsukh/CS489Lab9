package edu.cs.cs489.oderdene.service;

import edu.cs.cs489.oderdene.model.Surgery;

import java.util.List;

public interface SurgeryService {

    List<Surgery> getAllSurgeries();

    Surgery addNewSurgery(Surgery newSurgery);
}

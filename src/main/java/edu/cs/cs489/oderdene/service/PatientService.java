package edu.cs.cs489.oderdene.service;

import edu.cs.cs489.oderdene.dto.patient.PatientRequest;
import edu.cs.cs489.oderdene.dto.patient.PatientResponse;
import edu.cs.cs489.oderdene.exception.PatientNotFoundException;

import java.util.List;

public interface PatientService {

    List<PatientResponse> getAllPatients();

    PatientResponse addNewPatient(PatientRequest newPatient);

    PatientResponse getPatientById(int patientId) throws PatientNotFoundException;

    PatientResponse updatePatientById(PatientRequest patientRequest, int patientId) throws PatientNotFoundException;

    void deletePatientById(int patientId) throws PatientNotFoundException;

//    List<PatientResponse> searchPatient(String searchString);

}

package edu.cs.cs489.oderdene.service;


import edu.cs.cs489.oderdene.model.Appointment;

import java.util.List;

public interface AppointmentService {

    List<Appointment> getAllAppointments();

    Appointment addNewAppointment(Appointment appointment);
}

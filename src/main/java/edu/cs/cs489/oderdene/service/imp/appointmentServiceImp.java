package edu.cs.cs489.oderdene.service.imp;

import edu.cs.cs489.oderdene.model.Appointment;
import edu.cs.cs489.oderdene.repository.AppointmentRepository;
import edu.cs.cs489.oderdene.service.AppointmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class appointmentServiceImp implements AppointmentService {

    private AppointmentRepository appointmentRepository;

    public appointmentServiceImp(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public Appointment addNewAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }
}

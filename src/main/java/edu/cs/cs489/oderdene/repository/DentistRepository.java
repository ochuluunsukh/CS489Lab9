package edu.cs.cs489.oderdene.repository;

import edu.cs.cs489.oderdene.model.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DentistRepository extends JpaRepository<Dentist,Integer> {
}

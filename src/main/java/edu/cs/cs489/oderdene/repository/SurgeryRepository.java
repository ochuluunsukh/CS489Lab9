package edu.cs.cs489.oderdene.repository;

import edu.cs.cs489.oderdene.model.Surgery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SurgeryRepository extends JpaRepository<Surgery,Integer> {
}

package repository;

import entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {


}




//Repository = how to get data from the DB (entities only)
//Service = what to do with that data before sending to frontend (DTOs, validations, business logic)
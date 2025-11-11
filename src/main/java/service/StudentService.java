package service;

import dto.StudentDto;
import entity.Student;
import repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Create a new student
    public StudentDto createStudent(StudentDto studentDto) {
        // Map DTO to Entity
        // dto containing information about the student client ya fir controller se aayi hai.
        Student student = new Student();
        student.setRoll(studentDto.getRoll());
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());

        // Save entity to database
        Student savedStudent = studentRepository.save(student);

        // Map back to DTO to return
        StudentDto savedDto = new StudentDto();
        savedDto.setRoll(savedStudent.getRoll());
        savedDto.setName(savedStudent.getName());
        savedDto.setEmail(savedStudent.getEmail());
        return savedDto;
    }

    // Get all students from DB aur fir usse DTO mein convert karo --> dto and enitity alag hota hai!
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();

        //calling the repository method to get the raw data (entities) from the database.
        // matlab database query khud service layer implement nhi karta - it delegates it to repository layer which has JPA
        // fir ek baar raw data aa jaaye db se through repository layer fir hum uspe operation perform kar sakte hai raw data pe
        // jaise yaha hum entity ko dto mein convert kar rahe hai


        return students.stream().map(student -> {
            StudentDto dto = new StudentDto();
            dto.setRoll(student.getRoll());
            dto.setName(student.getName());
            dto.setEmail(student.getEmail());
            return dto;
        }).collect(Collectors.toList());
    }

    // Get a student by roll number  --> fir convert to dto
    public StudentDto getStudentById(Integer roll) {
        Student student = studentRepository.findById(roll)
                .orElseThrow(() -> new RuntimeException("Student not found with roll: " + roll));
        StudentDto dto = new StudentDto();
        dto.setRoll(student.getRoll());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        return dto;
    }
}


// ❤️ DATA KA FLOW
//Client → Controller → Service → Repository → Database
//Database → Repository → Service → Controller → Client



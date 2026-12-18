package in.strikes.demo.service;

import in.strikes.demo.entity.Student;
import in.strikes.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }

    public Student createStudent(Student studentReq){
            return   studentRepository.save(studentReq);
    }
}

package vn.edu.eiu.student_view.lab6.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.edu.eiu.student_view.lab6.entity.Major;
import vn.edu.eiu.student_view.lab6.entity.Student;
import vn.edu.eiu.student_view.lab6.repository.MajorRepository;
import vn.edu.eiu.student_view.lab6.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepo;
    @Autowired
    private MajorRepository majorRepo;
    public List<Student> findAll() {
        return studentRepo.findAll();
    }

    public Student findById(String id) {
        return studentRepo.findById(id).orElse(null);
    }

    public void save(Student student) {
        studentRepo.save(student);
    }

    public void deleteById(String id) {
        studentRepo.deleteById(id);
    }

    public List<Major> getAllMajors() {
        return majorRepo.findAll();
    }



}

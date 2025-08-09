package vn.edu.eiu.student_view.lab6.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.edu.eiu.student_view.lab6.entity.Major;
import vn.edu.eiu.student_view.lab6.entity.Student;
import vn.edu.eiu.student_view.lab6.repository.MajorRepository;
import vn.edu.eiu.student_view.lab6.repository.StudentRepository;
import vn.edu.eiu.student_view.lab6.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private MajorRepository majorRepository;
    @Autowired
    private StudentRepository studentRepository;
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students/index";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("majors", studentService.getAllMajors());
        return "students/create";
    }

//    @PostMapping("/save")
//    public String saveStudent(@ModelAttribute Student student) {
//        studentService.save(student);
//        return "redirect:/students";
//    }
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        Long majorId = student.getMajor().getId();
        Major major = majorRepository.findById(majorId).orElse(null);
        student.setMajor(major);

        studentService.save(student);
        return "redirect:/students";
    }

    @GetMapping("/fix/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        model.addAttribute("majors", studentService.getAllMajors());
        return "students/edit";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable String id) {
        studentService.deleteById(id);
        return "redirect:/students";
    }
}


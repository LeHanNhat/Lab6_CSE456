package vn.edu.eiu.student_view.lab6.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.edu.eiu.student_view.lab6.entity.Major;
import vn.edu.eiu.student_view.lab6.repository.MajorRepository;

import java.util.List;

@Service
public class MajorService {

    @Autowired
    private MajorRepository majorRepository;

    public List<Major> getAllMajors() {
        return majorRepository.findAll();
    }

    public Major getMajorById(Long id) {
        return majorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Major not found"));
    }

    public void saveMajor(Major major) {
        majorRepository.save(major);
    }

    public void deleteMajor(Long id) {
        majorRepository.deleteById(id);
    }
}

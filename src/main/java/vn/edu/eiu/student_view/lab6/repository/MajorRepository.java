package vn.edu.eiu.student_view.lab6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.eiu.student_view.lab6.entity.Major;

@Repository
public interface MajorRepository extends JpaRepository<Major, Long> {
}

package ra.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.model.Instructor;
import ra.demo.model.dto.request.InstructorCreateRequest;
import ra.demo.repository.InstructorRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class InstructorServiceImpl implements InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;

    @Override
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Khong tim thay giang vien"));
    }

    @Override
    public Instructor createInstructor(InstructorCreateRequest request) {
        Instructor instructor = Instructor.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
        return instructorRepository.save(instructor);
    }
}

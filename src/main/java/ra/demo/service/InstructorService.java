package ra.demo.service;

import ra.demo.model.Instructor;
import ra.demo.model.dto.request.InstructorCreateRequest;

import java.util.List;

public interface InstructorService {
    List<Instructor> findAllInstructors();

    Instructor findInstructorById(Long id);

    Instructor createInstructor(InstructorCreateRequest request);
}

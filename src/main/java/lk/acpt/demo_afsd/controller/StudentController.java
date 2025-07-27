package lk.acpt.demo_afsd.controller;

import lk.acpt.demo_afsd.dto.StudentDto;
import lk.acpt.demo_afsd.dto.StudentwithSubjectDto;
import lk.acpt.demo_afsd.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/student")
@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Save only student (no subjects)
    @PostMapping
    public ResponseEntity<String> saveStudent(@RequestBody StudentDto studentDto) {
        boolean response = studentService.saveOnlyStudent(studentDto);
        if (response) {
            return new ResponseEntity<>("Student saved successfully!", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to save student.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Save student with subjects
    @PostMapping("/with_sub")
    public ResponseEntity<String> saveStudentWithSubject(@RequestBody StudentwithSubjectDto studentWithSubjectDto) {
        boolean response = studentService.saveStudentWithSubjects(studentWithSubjectDto);
        if (response) {
            return new ResponseEntity<>("Student with subject saved successfully!", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to save student with subject.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }
}

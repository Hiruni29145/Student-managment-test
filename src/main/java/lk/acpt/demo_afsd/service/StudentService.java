package lk.acpt.demo_afsd.service;

import lk.acpt.demo_afsd.dto.StudentDto;
import lk.acpt.demo_afsd.dto.StudentwithSubjectDto;
import lk.acpt.demo_afsd.entity.Student;

import java.util.List;


public interface StudentService {
    boolean saveOnlyStudent(StudentDto studentDto);
    boolean saveStudentWithSubjects(StudentwithSubjectDto studentWithSubject);
    List<StudentDto> getAllStudents();

}

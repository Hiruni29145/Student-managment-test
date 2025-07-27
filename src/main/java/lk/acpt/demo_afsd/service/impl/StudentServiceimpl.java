package lk.acpt.demo_afsd.service.impl;

import lk.acpt.demo_afsd.dto.StudentDto;
import lk.acpt.demo_afsd.dto.StudentwithSubjectDto;
import lk.acpt.demo_afsd.dto.SubjectDto;
import lk.acpt.demo_afsd.entity.Student;
import lk.acpt.demo_afsd.entity.Subject;
import lk.acpt.demo_afsd.repo.StudentRepo;
import lk.acpt.demo_afsd.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceimpl implements StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Override
    public boolean saveOnlyStudent(StudentDto s) {
        Student savedStudent = studentRepo.save(
                new Student(s.getId(), s.getName(), s.getEmail(), null)
        );
        return savedStudent != null;
    }

    @Override
    public boolean saveStudentWithSubjects(StudentwithSubjectDto studentWithSubject) {
        Student student = new Student();
        student.setName(studentWithSubject.getName());
        student.setEmail(studentWithSubject.getEmail());

        List<Subject> subjectEntities = studentWithSubject.getSubjects()
                .stream()
                .map(subjectDto -> {
                    Subject subject = new Subject();
                    subject.setName(subjectDto.getName());
                    subject.setMark(subjectDto.getMark());
                    subject.setStudent(student); // set owning side
                    return subject;
                })
                .collect(Collectors.toList());

        student.setSubjectList(subjectEntities);

        Student savedStudent = studentRepo.save(student);

        return savedStudent != null;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        return List.of();
    }
}

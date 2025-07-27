package lk.acpt.demo_afsd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentwithSubjectDto {

    private Integer id;
    private String name;
    private String email;
    private double weight;
    private List<SubjectDto> subjects;
}

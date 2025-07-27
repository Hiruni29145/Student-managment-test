package lk.acpt.demo_afsd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//data transfer
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {


    private int id;

    private String name;

    private double salary;

    private String email;


}

package entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;


@Data
@Entity
public class Student {

    @Id
    private Integer roll;
    private String name;
    private String email;
}

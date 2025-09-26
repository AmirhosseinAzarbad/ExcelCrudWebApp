package ir.speedy.excelcrudwebapp.models;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "excel_users")
public class User {
    @Id
    private String id;
    private String name;
    private String lastName;
    private String birthDate;

}

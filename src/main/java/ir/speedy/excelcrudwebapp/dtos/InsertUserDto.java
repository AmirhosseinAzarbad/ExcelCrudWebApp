package ir.speedy.excelcrudwebapp.dtos;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class InsertUserDto {
    @Pattern(regexp = "^\\d{10}$", message = "")
    private String id;
    @Pattern(regexp = "^[\\u0600-\\u06FF\\s]+$", message = "نام فقط باید شامل حروف فارسی باشد")
    private String name;
    @Pattern(regexp = "^[\\u0600-\\u06FF\\s]+$", message = "نام فقط باید شامل حروف فارسی باشد")
    private String lastName;
    @Pattern(regexp = "^\\d{4}/\\d{2}/\\d{2}$", message = "تاریخ باید به فرمت 1401/01/01 باشد")
    private String birthDate;
}

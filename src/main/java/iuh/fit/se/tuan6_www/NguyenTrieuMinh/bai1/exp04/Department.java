package iuh.fit.se.tuan6_www.NguyenTrieuMinh.bai1.exp04;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Department {
    String id;
    String name;
    Faculty faculty;
}

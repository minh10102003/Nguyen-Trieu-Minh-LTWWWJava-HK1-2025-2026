package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp02;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString

public class Student {
    String id;
    String name;
    Class_ class_;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

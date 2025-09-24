package cohort_65.java.studentservice.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashMap;
import java.util.Map;

@Getter
@Document(collection = "students")
public class Student {
    private Integer id;
    @Setter
    String firstName;
    @Setter
    String lastName;

    Map<String, Integer> scores = new HashMap<>();

    public Student(Integer id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public boolean addScore(String subject, Integer score) {
        return scores.put(subject, score) == null;
    }
}
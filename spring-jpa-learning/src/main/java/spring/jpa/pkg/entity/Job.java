package spring.jpa.pkg.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String company;

    @ManyToMany(mappedBy = "jobs", cascade = CascadeType.PERSIST)
    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private List<Candidate> candidates;
}

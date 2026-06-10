package io.github.Macintosh393.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "planets")
@Data
public class Planet {
    @Id
    private String id;

    @Column(name = "name", length = 500, nullable = false)
    private String name;
}

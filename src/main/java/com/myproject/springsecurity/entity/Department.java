package com.myproject.springsecurity.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import javax.print.Doc;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalTime createdAt;

    @OneToOne
    private Doctor headDoctor;

    @ManyToMany
    @JoinTable(
            joinColumns = @JoinColumn(name = "dept_id"),
            inverseJoinColumns = @JoinColumn(name = "doctor_id")
    )
    private Set<Doctor> doctors = new HashSet<>();

}

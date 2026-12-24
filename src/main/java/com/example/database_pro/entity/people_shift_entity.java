package com.example.database_pro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="people_shift")
@Getter
@Setter
public class people_shift_entity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer people_shift_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="people_foreign",nullable = false)
    private people_entity people_foreign;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="shift_foreign",nullable = false)
    private shift_entity shift_foreign;

}

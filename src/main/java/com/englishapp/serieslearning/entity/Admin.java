package com.englishapp.serieslearning.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.repository.EntityGraph;

@Entity
@NoArgsConstructor
public class Admin extends User {
}

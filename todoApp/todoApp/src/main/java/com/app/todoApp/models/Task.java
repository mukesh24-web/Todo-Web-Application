package com.app.todoApp.models;
// used in app and also translate database table

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data // shortcut for toString,equalsHashCode,getter,setter,RequiredArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // auto generate id field
    private Long id;
    private String title;
    private boolean completed;

    // lombok will add all the getter,setter,toString,equalHashCode function etc. automatically
}

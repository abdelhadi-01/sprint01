package org.example.spring01.entities.cas2;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class Role {
    @Id

    private Long id;
    @Column(unique = true)
    private String RoleName;
    @ManyToMany
    @JoinTable(name="Users_Roles")
    private List<User> users =new ArrayList<>();
}

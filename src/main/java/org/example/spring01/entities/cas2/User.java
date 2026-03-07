package org.example.spring01.entities.cas2;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class User {
    @Id

    private Long id;
    @Column(unique = true)
    private String UserName;
    private String Password;
    @ManyToMany(mappedBy = "users", fetch = FetchType.EAGER)
    private List<Role> roles =new ArrayList<>();

}

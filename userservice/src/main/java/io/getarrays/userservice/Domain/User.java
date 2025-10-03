package io.getarrays.userservice.Domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.repository.cdi.Eager;

import javax.annotation.processing.Generated;
import java.util.ArrayList;
import java.util.Collection;

import static jakarta.persistence.FetchType.EAGER;

@Entity
@Data
@NoArgsConstructor
//@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Long  id;
    private String name;
    private String username;
    private String password;
    @ManyToMany(fetch = EAGER)
    private Collection<Role> roles = new ArrayList<>();



    public User(Long id, String name, String username, String password, Collection<Role> roles) {
        this.id = id;
        this.password = password;
        this.username = username;
        this.name = name;
        this.roles = roles;
    }

    public Collection<Role> getRoles() {
        return roles;
    }


}

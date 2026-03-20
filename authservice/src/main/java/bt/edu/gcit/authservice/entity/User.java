package bt.edu.gcit.authservice.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @JsonProperty("name")
    @Column(nullable = false)
    private String fullName;

    // Defined Roles: CUSTOMER, STORE_OWNER, DRIVER, ADMIN
    @Column(nullable = false)
    private String role; 
}
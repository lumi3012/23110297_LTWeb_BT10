package graphQL.entity;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;


	@NotBlank
	private String fullname;


	@NotBlank
	private String username;


	@NotBlank
	private String password;


	@Email
	private String email;


	private String phone;


	@Pattern(regexp = "^(Admin|User)$")
	private String role;


	private String avatar;
}

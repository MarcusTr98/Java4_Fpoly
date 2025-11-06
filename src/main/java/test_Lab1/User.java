package test_Lab1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Users")
public class User {
	@Id
	@Column(name = "id", length = 20)
	String id;
	@Column(name = "password", length = 50)
	String password;
	@Column(name = "fullname", length = 50)
	String fullname;
	@Column(name = "email", length = 50)
	String email;
	@Column(name = "admin", nullable = false)
	Boolean admin = false;
}

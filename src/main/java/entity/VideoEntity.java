package entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "Videos")
public class VideoEntity {

	@Id
	@Column(name = "id", length = 11, nullable = false, columnDefinition = "CHAR(11)")
	private String id;
	@Column(name = "title", length = 50, nullable = false)
	private String title;
	@Column(name = "poster", length = 50)
	private String poster;
	@Column(name = "description")
	private String description;
	@Column(name = "active")
	private Boolean active = true;
	@Column(name = "views")
	private Integer views = 0;
	@OneToMany(mappedBy = "video")
	private List<FavoriteEntity> favorites;
	@OneToMany(mappedBy = "video")
	private List<ShareEntity> shares;
}

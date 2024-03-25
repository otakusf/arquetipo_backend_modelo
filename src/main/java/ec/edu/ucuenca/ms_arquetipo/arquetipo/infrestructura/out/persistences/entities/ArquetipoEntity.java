package ec.edu.ucuenca.ms_arquetipo.arquetipo.infrestructura.out.persistences.entities;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Audited
@Getter
@Setter
@Table(name = "arquetipo")
public class ArquetipoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "observaciones_telefono1", length = 100)
	private String observacionesTelefono1;
	
	@Column(name = "observaciones_telefono2", length = 100)
	private String observacionesTelefono2;
	
	@Column(name = "observaciones_celular1", length = 100)
	private String observacionesCelular1;
	
	@Column(name = "observaciones_celular2", length = 100)
	private String observacionesCelular2;
}

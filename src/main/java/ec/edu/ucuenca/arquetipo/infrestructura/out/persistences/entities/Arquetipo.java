package ec.edu.ucuenca.arquetipo.infrestructura.out.persistences.entities;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.envers.Audited;

@Entity
@Audited
@Table(name = "arquetipo")
public class Arquetipo implements Serializable {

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



	public Arquetipo()
	{
		super();
	}
	

	public String getObservacionesTelefono1() {
		return observacionesTelefono1;
	}

	public void setObservacionesTelefono1(String observacionesTelefono1) {
		this.observacionesTelefono1 = observacionesTelefono1;
	}

	public String getObservacionesTelefono2() {
		return observacionesTelefono2;
	}

	public void setObservacionesTelefono2(String observacionesTelefono2) {
		this.observacionesTelefono2 = observacionesTelefono2;
	}

	public String getObservacionesCelular1() {
		return observacionesCelular1;
	}

	public void setObservacionesCelular1(String observacionesCelular1) {
		this.observacionesCelular1 = observacionesCelular1;
	}

	public String getObservacionesCelular2() {
		return observacionesCelular2;
	}

	public void setObservacionesCelular2(String observacionesCelular2) {
		this.observacionesCelular2 = observacionesCelular2;
	}


	public void setId(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}
}

package pweb_t1.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import pweb_t1.models.abstractions.Identificable;

@Entity
public class Paciente extends Identificable {
	@Column
	private String cpf;
	@OneToMany(mappedBy = "paciente")
	private List<Consulta> consultas;	
}

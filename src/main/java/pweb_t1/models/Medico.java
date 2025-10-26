package pweb_t1.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import pweb_t1.models.abstractions.Identificable;
import pweb_t1.models.common.Endereco;

@Entity(name = "MEDICO")
public class Medico extends Identificable {
	@Embedded
	private Endereco endereco;
	@Column
	private String crm;
	@OneToMany(mappedBy = "paciente")
	private List<Consulta> consultas;
}

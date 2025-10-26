package pweb_t1.models;

import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import pweb_t1.models.abstractions.Identificable;

@Entity
public class Consulta extends Identificable {
	@ManyToOne
	private Paciente paciente;
	@ManyToOne
	private Medico medico;
	@Column
	private OffsetDateTime dateTime;
}

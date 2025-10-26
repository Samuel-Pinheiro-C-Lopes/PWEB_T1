package pweb_t1.models.common;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Endereco {
	@Column
	private String cep;
	@Column
	private String rua;
	@Column
	private String bairro;
	@Column
	private String cidade;
	@Column
	private String logradouro;
	@Column
	private String complemento;
	@Column
	private Integer numero;
}

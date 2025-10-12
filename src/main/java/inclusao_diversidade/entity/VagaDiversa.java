package inclusao_diversidade.entity;

import jakarta.persistence.*;

@Entity
public class VagaDiversa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private boolean priorizaDiversidade;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isPriorizaDiversidade() {
        return priorizaDiversidade;
    }

    public void setPriorizaDiversidade(boolean priorizaDiversidade) {
        this.priorizaDiversidade = priorizaDiversidade;
    }
}

package ejercicio1.pojo;

import jakarta.persistence.*;

@Entity
@Table(name = "aparato")
public class Aparato {
    @Id
    @Column(name = "pkaparato")
    private Integer pkaparato;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "fkcliente")
    private Integer fkcliente;

    public Integer getPkaparato() {
        return this.pkaparato;
    }

    public void setPkaparato(Integer pkaparato) {
        this.pkaparato = pkaparato;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getFkcliente() {
        return this.fkcliente;
    }

    public void setFkcliente(Integer fkcliente) {
        this.fkcliente = fkcliente;
    }

    @Override
    public String toString() {
        return "Aparato{" +
                "pkaparato=" + pkaparato +
                ", modelo='" + modelo + '\'' +
                ", fkcliente=" + fkcliente +
                '}';
    }
}

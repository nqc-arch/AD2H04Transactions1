package ejercicio1.pojo;

import jakarta.persistence.*;

@Entity
@Table(name = "linearepara")
public class Linearepara {
    @Id
    @Column(name = "pklinea")
    private Integer pklinea;

    @Column(name = "fkrepara")
    private Integer fkrepara;

    @Column(name = "fkservicio")
    private Integer fkservicio;

    @Column(name = "minutos")
    private Integer minutos;

    public Integer getPklinea() {
        return this.pklinea;
    }

    public void setPklinea(Integer pklinea) {
        this.pklinea = pklinea;
    }

    public Integer getFkrepara() {
        return this.fkrepara;
    }

    public void setFkrepara(Integer fkrepara) {
        this.fkrepara = fkrepara;
    }

    public Integer getFkservicio() {
        return this.fkservicio;
    }

    public void setFkservicio(Integer fkservicio) {
        this.fkservicio = fkservicio;
    }

    public Integer getMinutos() {
        return this.minutos;
    }

    public void setMinutos(Integer minutos) {
        this.minutos = minutos;
    }

    @Override
    public String toString() {
        return "Linearepara{" +
                "pklinea=" + pklinea +
                ", fkrepara=" + fkrepara +
                ", fkservicio=" + fkservicio +
                ", minutos=" + minutos +
                '}';
    }
}

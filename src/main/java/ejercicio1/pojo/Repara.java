package ejercicio1.pojo;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "repara")
public class Repara {
    @Id
    @Column(name = "pkrepara")
    private Integer pkrepara;

    @Column(name = "fkaparato")
    private Integer fkaparato;

    @Column(name = "fecha_ini")
    private LocalDate fechaIni;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    public Integer getPkrepara() {
        return this.pkrepara;
    }

    public void setPkrepara(Integer pkrepara) {
        this.pkrepara = pkrepara;
    }

    public Integer getFkaparato() {
        return this.fkaparato;
    }

    public void setFkaparato(Integer fkaparato) {
        this.fkaparato = fkaparato;
    }

    public LocalDate getFechaIni() {
        return this.fechaIni;
    }

    public void setFechaIni(LocalDate fechaIni) {
        this.fechaIni = fechaIni;
    }

    public LocalDate getFechaFin() {
        return this.fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return "Repara{" +
                "pkrepara=" + pkrepara +
                ", fkaparato=" + fkaparato +
                ", fechaIni=" + fechaIni +
                ", fechaFin=" + fechaFin +
                '}';
    }
}

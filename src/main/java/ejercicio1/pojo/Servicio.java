package ejercicio1.pojo;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "servicio")
public class Servicio {
    @Id
    @Column(name = "pkservicio")
    private Integer pkservicio;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "precio")
    private BigDecimal precio;

    public Integer getPkservicio() {
        return this.pkservicio;
    }

    public void setPkservicio(Integer pkservicio) {
        this.pkservicio = pkservicio;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return this.precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Servicio{" +
                "pkservicio=" + pkservicio +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}

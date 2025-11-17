package ejercicio1.pojo;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {
    @Id
    @Column(name = "pkcliente")
    private Integer pkcliente;

    @Column(name = "nombre")
    private String nombre;

    public Integer getPkcliente() {
        return this.pkcliente;
    }

    public void setPkcliente(Integer pkcliente) {
        this.pkcliente = pkcliente;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "pkcliente=" + pkcliente +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}

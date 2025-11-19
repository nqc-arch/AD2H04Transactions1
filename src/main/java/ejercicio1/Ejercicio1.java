package ejercicio1;

import ejercicio1.pojo.Aparato;
import ejercicio1.pojo.Servicio;

public class Ejercicio1 {
    public static void main(String[] args){
        CRUDop crud = new CRUDop();

//        Aparato aparato = crud.buscaAparato(200);
//        Servicio servicio = crud.buscaServicio(2002);

//        crud.newReparacionTransaction(aparato, servicio);

        crud.consultaReparaClientes();
    }
}

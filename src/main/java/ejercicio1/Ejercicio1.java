package ejercicio1;

public class Ejercicio1 {
    public static void main(String[] args){
        CRUDop crud = new CRUDop();

        System.out.println(crud.buscaAparato(100));
        System.out.println(crud.buscaCliente(1));
        System.out.println(crud.buscaServicio(1001));
    }
}

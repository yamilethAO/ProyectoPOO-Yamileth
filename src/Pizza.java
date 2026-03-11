import java.util.List;

public abstract class Pizza {
    //Pizza es clase abstracta
    //Sus atributos se encapsulan y se acceden por medio de get
    private String nombre;
    private String tamano;

    private double precioBase;

    public Pizza (String nombre, String tamano, double precioBase){
        this.nombre=nombre ;
        this.tamano=tamano;
        this.precioBase=precioBase;
    }

    public String getNombre() {
        return nombre;
    }


    public String getTamano() {
        return tamano;
    }


//Contiene metodos abstractos para Polimorfismo
    public abstract  double calcularPrecio();
    public abstract String detallePizza();

}

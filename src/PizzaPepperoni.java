public class PizzaPepperoni extends Pizza{
    //Hereda de Pizza
    public PizzaPepperoni(String tamano){
        super("Peperoni",tamano,120);

    }

    @Override
    public double calcularPrecio() {
        double precio =120;
        if (getTamano().equals("Grande")){
            precio+=50;
        } else if (getTamano().equals("Mediana")) {
            precio+=25;
        }
        return precio;
    }

    @Override
    public String detallePizza() {
        return "Pizza de peperoni sin queso";
    }
}

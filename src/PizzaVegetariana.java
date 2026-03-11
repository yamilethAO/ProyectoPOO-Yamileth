public class PizzaVegetariana extends Pizza {
    public PizzaVegetariana(String tamano){
        super("Vegetariana", tamano, 160);
    }

    @Override
    public double calcularPrecio() {
        double precio =160;
        if (getTamano().equals("Grande")) {
            precio += 50;

        } else if (getTamano().equals("Mediana")) {
            precio+=55;
        }
        return precio;

    }

    @Override
    public String detallePizza() {
        return "Pizza vegetariana sin cebolla";
    }
}

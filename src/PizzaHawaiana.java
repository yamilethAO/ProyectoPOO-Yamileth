public class PizzaHawaiana  extends Pizza{
    public PizzaHawaiana(String tamano){
        super("Hawaiana", tamano, 130);
    }

    @Override
    public double calcularPrecio() {
        double precio =130;
        if (getTamano().equals("Grande")) {
            precio += 45;

        } else if (getTamano().equals("Mediana")) {
            precio+=30;
        }
        return precio;

    }

    @Override
    public String detallePizza() {
        return "Pizza hawaiana sin jamon";
    }
}

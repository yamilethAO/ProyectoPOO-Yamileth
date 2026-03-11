public class Pedido {
    private String cliente;
    private int cantidad;
    private Pizza pizza;

    public Pedido(String cliente, int cantidad, Pizza pizza){
        this.cliente=cliente;
        this.cantidad=cantidad;
        this.pizza=pizza;
    }
    public double calcularTotal(){
        return pizza.calcularPrecio() * cantidad;
    }
    public void mostrarPedido(){
        System.out.println("Pedido del cliente: "+ cliente);
        System.out.println("Pizza: "+ pizza.getNombre());
        System.out.println("Detalle de pizza: "+ pizza.detallePizza());
        System.out.println("Tamano de pizza: "+ pizza.getTamano());
        System.out.println("Cantidad de pizzas: "+ cantidad);
        System.out.println("Total: "+ calcularTotal());
    }
}

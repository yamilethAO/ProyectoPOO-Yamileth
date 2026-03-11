//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Se crea objetos de tipo Pizza
        Pizza pizza1 = new PizzaPepperoni("Grande");
        Pizza pizza2 = new PizzaHawaiana("Mediana");
//      Se crean objetos de tipo pedido
        Pedido pedido1 = new Pedido("Carlos", 2, pizza1);
        Pedido pedido2 = new Pedido("Ana",1, pizza2);
        //Se accede a su metodo mostrarPedido para imprimir en pantalla los pedidos
        pedido1.mostrarPedido();
        System.out.println("---------------------");
        pedido2.mostrarPedido();
    }
}
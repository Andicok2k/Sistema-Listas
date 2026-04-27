import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Producto p1 = new Producto ("Doritos" , 20, 1.5);
        Producto p2 = new Producto ("Papas" , 50, 1.25);
        Producto p3 = new Producto ("Coca cola" , 30, 0.75);
        Producto p4 = new Producto ("Fanta" , 20,0.75);

        Producto[] productos = new Producto[5];

        productos[0] = p1;
        productos[1] = p2;
        productos[2] = p3;
        productos[3] = p4;

        for (int i=0; i <5; i++){
            if(productos[i]!=null){
                System.out.println(productos[i]);
            }
        }

        List<Producto>

    }

}

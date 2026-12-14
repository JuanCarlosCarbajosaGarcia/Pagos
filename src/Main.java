public class Main {
    public static void main(String[] args) {

        Pago[] pagos = {
                new Tarjeta(1234,"Alfonso",200.00),
                new Bizum("Juana@gmail.com",350.50)
        };

        pagos[0].realizarPago(50);
        System.out.println("------------");
        pagos[1].realizarPago(50000000);
        System.out.println("------------");
        for (Pago p:pagos){
            p.mostrarInformacion();
        }
    }
}
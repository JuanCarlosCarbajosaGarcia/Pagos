public class Tarjeta implements Pago{

    private int numeroTarjeta;
    private String titular;
    private double saldo;

    public Tarjeta(int numeroTarjeta, String titular, double saldo) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(int numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Tarjeta{" +
                "numeroTarjeta=" + numeroTarjeta +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                '}';
    }

    @Override
    public void realizarPago(double cantidad) {
        if (cantidad<=saldo){
            saldo-=cantidad;
            System.out.println("Pago realizado");
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Saldo actual: " + saldo);
        }else{
            System.out.println("No hay saldo");
        }
    }

    @Override
    public void mostrarMetodo() {
        System.out.println("Metodo de pago: Tarjeta");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tarjeta");
        System.out.println("Numero de tarjeta: " + numeroTarjeta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }
}

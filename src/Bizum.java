public class Bizum implements Pago{
    private String correo;
    private double saldo;

    public Bizum(String correo, double saldo) {
        this.correo = correo;
        this.saldo = saldo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Bizum{" +
                "correo='" + correo + '\'' +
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
        System.out.println("Bizum");
        System.out.println("Correo: " + correo);
        System.out.println("Saldo: " + saldo);
    }
}

package posnet122;


public class Posnet122 {

    public static void main(String[] args) {
        
        Cliente cliente = new Cliente("30_000_000", "Juan", "Perez", "1112341234", "juan@gmail.com");
        
        TarjetaCredito tarjeta = new TarjetaCredito(EntidadFinanciera.MASTERCARD, "Banco Amigo", "123 456 678", 30_000, cliente);
        
        Posnet posnet = new Posnet();
        
        Ticket ticket = posnet.efectuarPago(tarjeta, 20_000, 5);
        
        System.out.println(ticket);
    }
    
}

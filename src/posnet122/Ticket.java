package posnet122;

public class Ticket {
    private final String nombreCliente;
    private final double total;
    private final int cuotas;

    public Ticket(String nombreCliente, double total, int cuotas) {
        validarCuotas(cuotas);
        this.nombreCliente = nombreCliente;
        this.total = total;
        this.cuotas = cuotas;
    }
    
    private double montoCuota(){
        return total / cuotas;
    }
    
    private void validarCuotas(int cuotas){
        if(cuotas < 0){
            throw new IllegalArgumentException("Cuotas invalidas");
        }
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ");
        sb.append(nombreCliente);
        sb.append("\n");
        sb.append("Total: $%.2f\n".formatted(total)); //Para q me muestre 2 decimales y redondee a 2 cifras.
        sb.append(String.format("Monto Cuota: $%.2f\n", montoCuota())); //Lo mismo de otra forma.
        return sb.toString();
    }
    
}

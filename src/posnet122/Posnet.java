package posnet122;

public class Posnet {
    private static final int MIN_CUOTA = 1;
    private static final int MAX_CUOTA = 6;
    private static final double PORC_REC_CUOTA = 0.03;
    
    
    public Ticket efectuarPago(TarjetaCredito tarjeta, double monto, int cuotas){
        validarArgumentos(tarjeta,monto,cuotas);;
        double total = calcularTotal(monto, cuotas);
        if(tarjeta.puedoPagar(total)){
            tarjeta.informarPago(total);
            return generarTicket(tarjeta, total, cuotas);
        }
        return null;
    }
    
    private Ticket generarTicket(TarjetaCredito tarjeta, double total, int cuotas){
        return new Ticket(tarjeta.nombreCompletoTitular(), total, cuotas);
    }
    
    private double calcularTotal(double monto, int cuotas){
        return monto + calcularRecargo(monto, cuotas);
    }
    
    private double calcularRecargo(double monto, int cuotas){
        return monto * PORC_REC_CUOTA * (cuotas - 1);
    }
    
    private void validarArgumentos(TarjetaCredito tarjeta, double monto, int cuotas){
        validarTarjeta(tarjeta);
        validarMonto(monto);
        validarCuotas(cuotas);
    }
    
    private void validarTarjeta(TarjetaCredito tarjeta){
        if(tarjeta == null){
            throw new IllegalArgumentException("Tarjeta nula");
        }
    }
    
    private void validarMonto(double monto){
        if(monto <= 0){
            throw new IllegalArgumentException("Monto invalido");
        }
    }
    
    private void validarCuotas(int cuotas){
        if(cuotas < MIN_CUOTA || cuotas > MAX_CUOTA){
            throw new IllegalArgumentException("Las cuotas deben estar entre 1 y 6");
        }
    }
}

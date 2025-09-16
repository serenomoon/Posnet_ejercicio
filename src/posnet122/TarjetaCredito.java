package posnet122;

public class TarjetaCredito {
    private final EntidadFinanciera entidadFinanciera;
    private String entidadBancaria;
    private String numero;
    private double limite;
    private final Cliente titular;

    public TarjetaCredito(EntidadFinanciera entidadFinanciera, String entidadBancaria, String numero, double limite, Cliente titular) {
        this.entidadFinanciera = entidadFinanciera;
        this.entidadBancaria = entidadBancaria;
        this.numero = numero;
        this.limite = limite;
        this.titular = titular;
    }
    
    public String nombreCompletoTitular(){
        return titular.nombreCompleto();
    }
    
    public void informarPago(double monto){
        if(!puedoPagar(monto)){
            throw new IllegalStateException("Limite excedido");
        }
        limite -= monto;
    }
    
    public void validarMonto(double monto){
        if(monto < 0){
            throw new IllegalArgumentException("Monto invalido");
        }
    }
    
    public boolean puedoPagar(double monto){
        validarMonto(monto);
        return monto <= limite;
    }
    
}

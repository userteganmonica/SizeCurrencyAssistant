package sizecurrencyassistant;

public class CajeroDivisas{
    
    //1.campos de instancia encapsulados
    private double tasaGastosEnvio;
    private double importeEuros;
    
    //2.constructor
    public CajeroDivisas(double importeInicial){
    if(importeInicial <=0){
        throw new IllegalArgumentException("El importe debe ser superior a 0€");
    }
    
    //inicializaciones
    importeEuros= importeInicial;
    tasaGastosEnvio=0;
}
    //3.getters
    public double getImporteEuros(){
        return importeEuros;
    }
    public double getTasaGastosEnvio(){
        return tasaGastosEnvio;
    }
    
    //4. métodos de lógica
    public void calcularEnvio(){
        if(importeEuros <50){
            tasaGastosEnvio= 5.0;
            importeEuros=importeEuros + tasaGastosEnvio;
        }else{
            tasaGastosEnvio=0.0;
        }
        
    }
    public double convertirDivisa(int opcionMoneda){
        double tasaCambio =0.0;
        switch(opcionMoneda){
            case 1:
                tasaCambio=1.08;
                break;
            case 2:
                tasaCambio=0.85;
                break;
            default:
                throw new IllegalArgumentException("Opción no válida. Debe elegir 1 (Dólares) o 2 (Libras).");
        }
        return importeEuros * tasaCambio;
    }
    public String obtenerDetalleEnvio(){
        if(tasaGastosEnvio >0){
            return "Incluye 5€ de gastos de envío. Importe menor a 50€";
            
        }else{
            return "Envío GRATUITO. Importe superior a 50€";
        }
    }
}
package abstractas.negocio;

public class HuellaDigital extends MetodoAutenticacion{
    private String patronHuella;

    public HuellaDigital(int nivelSeguridad, String patronHuella) {
        //No recibo el tipo
        super(nivelSeguridad, "Huella Digital");
        this.patronHuella = patronHuella;
    }

    @Override
    public String toString (){
        return super.toString() + "\nPatron Huella: " + patronHuella;
    }

    @Override //Comprueba que lo que escribo esta igual que en la clase padre
    public boolean autenticar(String dato) {
        if(patronHuella.contains(dato)){ //Si es que contiene (retorno true)
            return true;
        }
        return false;
    }
}

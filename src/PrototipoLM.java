public class PrototipoLM extends CocheDeCarreras {
    private boolean sistemaHibrido;
    public PrototipoLM (boolean sistemaHibrido, String marca, String modelo, int velocidadMaxima){
        super(marca, modelo , velocidadMaxima);
        this.sistemaHibrido= sistemaHibrido;
    }
    @Override
    public void competir() {
        if (sistemaHibrido) {
            System.out.println("El prototipo LM compite con sistema hibrido");
        } else {
            System.out.println("El prototipo LM compite solo con motor de combustion");
        }
    }
}


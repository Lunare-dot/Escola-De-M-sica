package escolademusica;

public abstract class InstrumentoAbstrato {
    private String nome; 
    private String material;
    
    public InstrumentoAbstrato (String nome, String material){
        this.nome = nome;
        this.material = material;   
    }
    
    public abstract void tocar ();
    
    public void afinar (){
        System.out.println("Afinando " + getNome());
    }
    
    public void mostrarInfo(){
        System.out.println("Instrumento: " + getNome());
        System.out.println("Material: " + getMaterial());
    }

    public String getNome() {
        return nome;
    }

    public String getMaterial() {
        return material;
    }
    
}
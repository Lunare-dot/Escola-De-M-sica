package escolademusica;

public class Saxofone extends InstrumentoAbstrato{
    private String tipo;
    
    public Saxofone (String nome, String material, String tipo){
        super(nome, material);   
        this.tipo = tipo;
    }
    
    @Override
    public void tocar(){
        System.out.println("Tocando o intrumento " + getNome() + " do tipo " + tipo);
        System.out.println("Buhoomu-hoooooooooom");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando o comprimento do tubo e a embocadura.");
    }
    
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Tipo do Sax: " + tipo);
    }
}

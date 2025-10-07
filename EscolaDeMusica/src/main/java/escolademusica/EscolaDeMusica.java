package escolademusica;

public class EscolaDeMusica {

    public static void main(String[] args) {
        InstrumentoAbstrato[] banda = new InstrumentoAbstrato[4];
        
        banda[0] = new Piano("Piano", "Madeira", 40);
        banda[1] = new Saxofone ("Saxofone", "Metal", "Soprano");
        banda[2] = new Violao("Violão", "Madeira", 5);
        banda[3] = new Bateria("Bateria", "Aço", 8);
        
        System.out.println("AFINANDO OS INSTRUMENTOS\n");
        for (InstrumentoAbstrato instrumento : banda) {
            instrumento.afinar();
            System.out.println("\n");
        }
        
        System.out.println("TOCANDO A MUSICA\n");
        for (InstrumentoAbstrato instrumento : banda) {
            instrumento.tocar();
            System.out.println("\n");
        }
        
        System.out.println("APRESENTANDO OS INSTRUMENTOS\n");
        for (InstrumentoAbstrato instrumento : banda) {
            instrumento.mostrarInfo();
            System.out.println("\n");
        }
    }
}
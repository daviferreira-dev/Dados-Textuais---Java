import java.util.Scanner;
import java.util.InputMismatchException;

public class EntradaDeDados { 
    private Scanner scanner;
    
    public EntradaDeDados(){
        this.scanner = new Scanner(System.in);
    }        
    
    public int lerInteiro(String mensagem){
        System.out.print(mensagem + " ");
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer do teclado (o "Enter" que sobrou)
        return valor;
    }
    
    public double lerDouble(String mensagem){
        System.out.print(mensagem + " ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Limpa o buffer do teclado
        return valor;
    }
    
    // Mudança de next() para nextLine() para ler frases inteiras
    public String lerTexto(String mensagem){
        System.out.print(mensagem + " ");
        return scanner.nextLine(); 
    }

    // Só chame isso quando o programa for ser encerrado definitivamente.
    public void fechar(){
        if(scanner != null) {
            scanner.close();
        }
    }
}
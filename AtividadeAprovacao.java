public class AtividadeAprovacao {
    public static void main(String[] args){
        EntradaDeDados entrada = new EntradaDeDados();
        Calculadora calculadora = new Calculadora();

        String nome = entrada.lerTexto("Digite o nome do aluno: ");
        double nota1 = entrada.lerDouble("Digite a nota 1: ");
        double nota2 = entrada.lerDouble("Digite a nota 2: ");
        
        double media = calculadora.calcularMedia(nota1, nota2);
        String situacao = calculadora.situacao(media);
        double falta = calculadora.faltaParaAprovar(media);
        
        System.out.println("Nome: " + nome);
        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao);
        System.out.println("Faltam: " + falta + " pontos para aprovação");
        entrada.fechar();
    }
}

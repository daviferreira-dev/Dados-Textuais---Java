public class Calculadora {
    public double calcularMedia(double n1, double n2){
        return (n1 + n2)/2;
    }
    public String situacao(double media){
        return (media >= 7) ? "Aprovado": "Reprovado";
    }
    public double faltaParaAprovar(double media){
        return (media >= 7) ? 0 : (7.0 - media);
    }
}

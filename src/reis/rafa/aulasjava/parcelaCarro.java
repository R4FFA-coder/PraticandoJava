package reis.rafa.aulasjava;

public class parcelaCarro {
    public static void main(String[] args) {
        //Dado o valor de um carro, descubra em quantas parcelas pode ser parcelado
        //Condicao: valorParcela >= 1000
        double valorCarro = 78000;
        for (int parcelas = 1; parcelas <= valorCarro; parcelas++) {
            double valorParcela = valorCarro / parcelas;
            if (valorParcela<1200){
                break;
            }
            System.out.println("Parcela n"+parcelas+" R$"+valorParcela);

        }
    }}

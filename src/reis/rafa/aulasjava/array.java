package reis.rafa.aulasjava;

public class array {
    public static void main(String[] args) {
        int [] idades= new int[3];
        idades[0] = 18;
        idades[1] = 11;
        idades[2] = 50;
        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);

    String[] nomes= new String[11];
    nomes[0] = "Rafael";
    nomes[1] = "ana";
    nomes[3] = "nayara";
    nomes[4] = "joao";
    nomes[5] = "marcos";
    nomes[6] = "ajay";
    nomes[7] = "kyle craine";
    nomes[8] = "jade";
    nomes[9] = "ludovido";

//        for(int i = 0;i<nomes.length;i++){
  //      System.out.println(nomes[i]);
//    }

        for(String h : nomes){  //Forma simplificado de ler array, nao tem como ver apenas uma posicao especiica pois n permite o uso de indices
            System.out.println(h);
        }
        //crie um print dos meses com o numero de dias de cada mes.
        String[][] mesDia = new String[2][6]; //array dimensional
        mesDia[0][0] = "Janeiro 31";
        mesDia[0][1] = "Fevereiro 28";
        mesDia[0][2] = "Marco 31";
        mesDia[1][0] = "Junho 30";
        mesDia[1][1] = "Julho 31";
        mesDia[1][4] = " Novembro 30";
/*        for (int i = 0;i<mesDia.length; i++) { //primeiro for para verificar os enderecos de memoria das arrays.
            for (int j = 0; j < mesDia[i].length; j++) { //segundo for para retornar os valores das arrays de acordo com o endereco
                System.out.println(mesDia[i][j]);

            }

        }
  */
        //foreach para array dimensionais
        for(String[] arrBase : mesDia)
            for (String num : arrBase) {
                System.out.println(num);
            }


    }}
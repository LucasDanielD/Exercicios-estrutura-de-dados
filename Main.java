//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    int[] veotr = new int[5];
    veotr[0] = 30;
    veotr[1] = 10;
    veotr[2] = 50;
    veotr[3] = 30;
    veotr[4] = 70;

    int[] veter = {1, 3, 5, 6, 8};
    int[] vecter = {0, 2, 6, 9, 10};

    fuzaoarrays(veter, vecter);

    deslocar_vetor(veotr, 3,77);
    excluirelemento(veotr, 50);
    verificarduplicata(veotr);
    for(int i = 0; i < veotr.length; i++){
        System.out.println(veotr[i]);

    }
    redimensi(veotr, 23);

}




   public void deslocar_vetor(int[] vect, int posicao, int numero){//deslocarvetor exx1
    int tampreechido = 0;
    for(int i = 0; i < vect.length; i++){
        if(vect[i] != 0){
            tampreechido++;
        }
    }


            for(int j = 0; j < posicao; j++){
                vect[tampreechido -j + 1 ] = vect[tampreechido - j];
            }
            vect[posicao] = numero;

    }

    public void redimensi(int[] vetor, int numero){//redimensionar vetor exx2

    int tamanho = vetor.length;
    int j = 0;
     for(int i = 0; i < tamanho; i++){
         if(vetor[i] != 0){
             j++;
         }else{
             vetor[i] = numero;
             for(int g = 0; g< tamanho; g++){
                 System.out.println(vetor[g]);
             }
             i = tamanho;

         }
     }
     if(j == tamanho){
         int[] vetor2 = new int[tamanho*2];
         for(int i = 0; i<tamanho; i++){
             vetor2[i] = vetor[i];
         }
         vetor2[tamanho] = numero;
         for(int g = 0; g< vetor2.length; g++){
             System.out.println(vetor2[g]);
         }
     }
    }

    public void excluirelemento(int[] vetor, int numero){//excluir vetor exx 3
    int tamanho = vetor.length;
    int j = 0;
    for(int i = 0; i < tamanho; i++){//verificar se o vetor possui um tamanho maior ou não que o preenchido
        if(vetor[i]  != 0){
            j++;
        }
    }

    for(int i = 0; i<tamanho; i++){
        if(vetor[i] == numero){
            if((i  + 1) >= tamanho){
                if(tamanho == j) vetor[i] = 0;
                i = tamanho;
            }else {
                vetor[i] = vetor[i + 1];
                numero = vetor[i + 1];
                }
            }
        }

    }


public void verificarduplicata(int[] vetor){
    int tamanhopren = 0;
    for(int i = vetor.length - 1; i > 0; i--){//descobri o tamanho do vetor que foi preenchido de forma que os 0 que estão no meio nao sejam apagados
        int ver = -1;

        if(vetor[i] != 0){
            ver = 0;
        }
        if(ver ==  0) tamanhopren++;
    }
    for(int i = 0; i< tamanhopren; i++){//verificar quais elementos são iguias
        for(int j = i +1; j < tamanhopren + 1; j++ ){
            if(vetor[i] == vetor[j]) vetor[j] =0;
        }
    }
    for(int i = 0; i < tamanhopren; i++){
        if(vetor[i] == 0){
            if(i == tamanhopren ){
                vetor[i] = 0;
            }else{
                vetor[i] = vetor[i + 1];
                vetor[i + 1] = 0;
            }

        }
    }
}
public void fuzaoarrays(int[] vetor1, int[] vetor2) {

    int n1 = vetor1.length;
    int n2 = vetor2.length;
    int[] vetor3 = new int[n1 + n2];


    int i = 0;
    int j = 0;
    int k = 0;


    while (i < n1 && j < n2) {
        if (vetor1[i] <= vetor2[j]) {

            vetor3[k] = vetor1[i];
            i++;
        } else {

            vetor3[k] = vetor2[j];
            j++;
        }
        k++;
    }


    while (i < n1) {
        vetor3[k] = vetor1[i];
        i++;
        k++;
    }


    while (j < n2) {
        vetor3[k] = vetor2[j];
        j++;
        k++;
    }



    for (int num : vetor3) {
        System.out.print(num);
    }
}


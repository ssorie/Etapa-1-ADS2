
package etapa1;

import java.util.Scanner;


public class Etapa1 {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double idr = 0, entrada, ae;
        
        //dados retirados de https://www.gov.br/planalto/pt-br/acompanhe-o-planalto/noticias/2025/04/nova-tabela-do-imposto-de-renda-comeca-a-valer-em-maio-veja-o-que-muda
        
        System.out.println("Digite seus rendimentos mensais: ");
        entrada = sc.nextDouble();
        
        if(entrada <= 2259.20){
            idr = 0;
            System.out.println("Insento");
                    
        }
        
        else if (entrada <= 2826.65){
            idr = (entrada - 2259.20) * 0.075;
            System.out.println("Imposto devido: " +idr);
        }
        
        else if (entrada <= 3751.05){
            idr = (2826.65 - 2259.20) * 0.075;
            idr += (entrada - 2826.65) * 0.15;
            System.out.println("Imposto devido: " +idr);
        }
        
        else if (entrada <= 4664.68){
            idr = (2826.65 - 2259.20) * 0.075;
            idr += (3751.05 - 2826.65) * 0.15;
            idr += (entrada - 3751.05) * 0.225;
            System.out.println("Imposto devido: " +idr);
        }
        
        else {
            idr = (2826.65 - 2259.20) * 0.075;
            idr += (3751.05 - 2826.65) * 0.15;
            idr += (4664.68 - 3751.05) * 0.225;
            idr += (entrada - 4664.68)*0.275;
            System.out.println("Imposto devido: " +idr);
        }
        
        /*utilizado idr+= para corrigir o erro de números negativos que estava ocorrendo
        acumulando um novo valor em cima do que já tinha.
         */
        
        if (entrada > 0 ){
            ae = idr / entrada * 100;
            System.out.printf("Alíquota Efetiva: %.2f%%\n", ae);
        }
        //utilizado printf para apresentar as %
        
        System.exit(0);
        }

    }
    


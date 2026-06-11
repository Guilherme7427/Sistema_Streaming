package applications;

import entities.PlanoPadrao;
import entities.PlanoPremium;

import java.util.Scanner;

public class System {
    static void main(String[] args) {
        Scanner sc= new Scanner(java.lang.System.in);

        java.lang.System.out.println("Bem vindo ao serviço de contas de streaming");
        java.lang.System.out.println("Nome: ");
        String nome= sc.nextLine();
        java.lang.System.out.println("Email: ");
        String email= sc.nextLine();


        char plano;

        do {
            java.lang.System.out.println(
                    "Digite o plano que deseja"+
                            "\n1- Plano Padrão"+
                            "\n2- Plano Premium"
            );
            plano= sc.next().charAt(0);

            if (plano!= '1' && plano!= '2') {
                java.lang.System.out.println("Plano inválido");
            }

        } while (plano!= '1' && plano!= '2');

        if (plano== '1') {
            PlanoPadrao padrao= new PlanoPadrao(nome, email);
            java.lang.System.out.println(padrao.toString());
        }
        else {
            PlanoPremium premium = new PlanoPremium(nome, email);
            java.lang.System.out.println(premium.toString());
        }
    }
}

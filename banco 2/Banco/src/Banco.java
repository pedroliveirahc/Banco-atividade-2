import java.util.ArrayList;
import java.util.Scanner;

public class Banco {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Conta> contas = new ArrayList<>();

        while (true) {

            System.out.println("\n1 - Criar conta");
            System.out.println("2 - Exibir extrato");
            System.out.println("3 - Sacar");
            System.out.println("4 - Depositar");
            System.out.println("5 - Transferir");

            int opcao = sc.nextInt();

            if (opcao == 1) {

                System.out.println("Numero da conta:");
                int numero = sc.nextInt();

                sc.nextLine();

                System.out.println("Nome do titular:");
                String nome = sc.nextLine();

                System.out.println("CPF:");
                String cpf = sc.nextLine();

                Titular titular = new Titular(nome, cpf);

                Conta conta = new Conta(numero, titular);

                contas.add(conta);

                System.out.println("Conta criada!");

            }

            else if (opcao == 2) {

                System.out.println("Numero da conta:");
                int numero = sc.nextInt();

                for (Conta c : contas) {

                    if (c.getNumero() == numero) {

                        System.out.println("Conta: " + c.getNumero());
                        System.out.println("Titular: " + c.getTitular().getNome());
                        System.out.println("Saldo: " + c.getSaldo());

                    }

                }

            }

            else if (opcao == 3) {

                System.out.println("Numero da conta:");
                int numero = sc.nextInt();

                System.out.println("Valor para sacar:");
                double valor = sc.nextDouble();

                for (Conta c : contas) {

                    if (c.getNumero() == numero) {

                        boolean ok = c.sacar(valor);

                        if (ok) {
                            System.out.println("Saque realizado!");
                        } else {
                            System.out.println("Saldo insuficiente!");
                        }

                    }

                }

            }

            else if (opcao == 4) {

                System.out.println("Numero da conta:");
                int numero = sc.nextInt();

                System.out.println("Valor para depositar:");
                double valor = sc.nextDouble();

                for (Conta c : contas) {

                    if (c.getNumero() == numero) {

                        c.depositar(valor);
                        System.out.println("Deposito realizado!");

                    }

                }

            }

            else if (opcao == 5) {

                System.out.println("Conta origem:");
                int origem = sc.nextInt();

                System.out.println("Conta destino:");
                int destino = sc.nextInt();

                System.out.println("Valor:");
                double valor = sc.nextDouble();

                Conta contaOrigem = null;
                Conta contaDestino = null;

                for (Conta c : contas) {

                    if (c.getNumero() == origem) {
                        contaOrigem = c;
                    }

                    if (c.getNumero() == destino) {
                        contaDestino = c;
                    }

                }

                if (contaOrigem != null && contaDestino != null) {

                    boolean ok = contaOrigem.transferir(contaDestino, valor);

                    if (ok) {
                        System.out.println("Transferencia realizada!");
                    } else {
                        System.out.println("Transferencia não realizada.");
                    }

                }

            }

        }

    }

}
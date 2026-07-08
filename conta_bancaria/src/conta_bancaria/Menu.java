package conta_bancaria;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import conta_bancaria.controller.ContaController;
import conta_bancaria.model.Conta;
import conta_bancaria.model.ContaCorrente;
import conta_bancaria.model.ContaPoupanca;
import conta_bancaria.util.Cores;

public class Menu {
	
	private static final Scanner leia = new Scanner (System.in);
	private static final ContaController ContaController = new ContaController();
	
	public static void main(String[] args) {
		
		int opcao;
		criarContasTeste();

		while (true) {
			System.out.println(Cores.TEXT_WHITE +"=======================================================");
			System.out.println("              BANCO DO BRAZIL COM Z                ");
			System.out.println("=======================================================");
			System.out.println(Cores.TEXT_PINK+"           1 - Criar Conta                          ");
			System.out.println("           2 - Listar todas as Contas               ");
			System.out.println("           3 - Buscar Conta por Numero              ");
			System.out.println("           4 - Atualizar Dados da Conta             ");
			System.out.println("           5 - Apagar Conta                         ");
			System.out.println("           6 - Sacar                                ");
			System.out.println("           7 - Depositar                            ");
			System.out.println("           8 - Transferir valores entre Contas      ");
			System.out.println("           9 - Buscar conta por Titular             ");
			System.out.println("           0 - Sair                                 " + Cores.TEXT_RESET);
			System.out.println("=======================================================");
			System.out.printf("Entre com a opção desejada: ");

			try {
			opcao = leia.nextInt();
			leia.nextLine();
			}catch(InputMismatchException e) {
				opcao = -1;
				System.out.println("Digite um numero inteiro entre 0 e 8");
				leia.nextLine();
			}
			if (opcao == 0) {
				System.out.println("\nBanco do Brazil com Z - O seu Futuro começa aqui!");
				sobre();
                 leia.close();
				System.exit(0);
			}
			switch (opcao) {
				case 1:
					System.out.println(Cores.TEXT_PINK + "Criar Conta\n" + Cores.TEXT_RESET);
					cadastrarConta();
					keyPress();
					break;
				case 2:
					System.out.println(Cores.TEXT_PINK +"Listar todas as Contas\n" + Cores.TEXT_RESET);
					ListarContas();
					keyPress();
					break;
				case 3:
					System.out.println(Cores.TEXT_PINK +"Consultar dados da Conta - por número\n" + Cores.TEXT_RESET);
					procurarContaPorNumero();
					keyPress();
					break;
				case 4:
					System.out.println(Cores.TEXT_PINK +"Atualizar dados da Conta\n" + Cores.TEXT_RESET);
					atualizarConta();
					keyPress();
					break;
				case 5:
					System.out.println(Cores.TEXT_PINK +"Apagar a Conta\n" + Cores.TEXT_RESET);
					deletarContas();
					keyPress();
					break;
				case 6:
					System.out.println(Cores.TEXT_PINK +"Saque\n" + Cores.TEXT_RESET);
					sacar();
					keyPress();
					break;
				case 7:
					System.out.println(Cores.TEXT_PINK +"Depósito\n" + Cores.TEXT_RESET);
					depositar();
					keyPress();
					break;
				case 8:
					System.out.println(Cores.TEXT_PINK +"Transferência entre Contas\n" + Cores.TEXT_RESET);
					transferir();
					keyPress();
					break;
				case 9:
					System.out.println(Cores.TEXT_PINK +"Consulta por nome do Titular\n" + Cores.TEXT_RESET);
					listarPorTitular();
					keyPress();
					break;
				default:
					System.out.println(Cores.TEXT_RED_BOLD +"\nOpção Inválida!\n" + Cores.TEXT_RESET);
					break;
			}
		}
	}
	public static void sobre() {
		System.out.println("=======================================================");
		System.out.println(Cores.TEXT_PINK +"Projeto Desenvolvido por: Elaine Alves");
		System.out.println("Generation Brasil - generation@generation.org");
		System.out.println("github.com/conteudoGeneration" + Cores.TEXT_RESET);
		System.out.println("=======================================================");
	}  
	public static void keyPress() {
		System.out.println(Cores.TEXT_PINK + "\nPressione Enter para continuar..." + Cores.TEXT_RESET);
		leia.nextLine();
	}
	public static void criarContasTeste() {
		ContaController.cadastrar(new ContaCorrente(ContaController.gerarNumero(),456,1,"Thuany Silva", 1000000.00f, 100000.00f,10));
		ContaController.cadastrar(new ContaPoupanca(ContaController.gerarNumero(),456,2,"Marcia Condarco", 1000000.00f, 100000.00f,10));
	}
	public static void ListarContas() {
		ContaController.listarTodas();
	}
	public static void cadastrarConta() {
		System.out.printf("Digite o numero da agencia: ");
		int agencia = leia.nextInt();
		
		System.out.printf("Digite o nome do titular da conta: ");
		String titular = leia.next();
	
		System.out.printf("Digite o tipo da conta (1 - CC / 2- CP): ");
		int tipo = leia.nextInt();
		
		System.out.printf("Digite o saldo da conta: ");
		float saldo = leia.nextFloat();
		
		switch(tipo) {
		case 1 -> {
			System.out.printf("Digite o limite da conta: ");
			float limite = leia.nextFloat();
			leia.nextLine();
			
			ContaController.cadastrar(
					new ContaCorrente(ContaController.gerarNumero(), agencia, tipo, titular, saldo, limite, tipo));
		}
		case 2 ->{
			System.out.println("Digite o limite da conta: ");
			int aniversario = leia.nextInt();
			leia.nextLine();
			
			float limite = 0;
			ContaController.cadastrar(
					new ContaCorrente(ContaController.gerarNumero(), agencia, tipo, titular, saldo, limite, tipo));
		}
		default -> System.out.println(Cores.TEXT_RED + "Tipo de conta invalida!" + Cores.TEXT_RESET);
		}
	}
	public static void procurarContaPorNumero() {
		System.out.printf("Digite o numero da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		ContaController.procurarPorNumero(numero);
	}
	public static void deletarContas() {
		System.out.printf("Digite o numero da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		Optional<Conta> conta = ContaController.buscarNaCollection(numero);
		
		if (conta.isPresent()) {
			System.out.printf("\nTem certeza que voce deseja excluir a conta numero %d? (S / N)", numero);
			String confirmacao = leia.nextLine();
			
			if (confirmacao.equalsIgnoreCase("S"))
				ContaController.deletar(numero);
			else
				System.out.println("\nOperacao cancelada!");
		}else {
			System.out.printf("\nA conta numero %d nao foi encontrada!",numero);
		}
	}
	public static void atualizarConta() {
		System.out.printf("Digite o numero da conta: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		Optional<Conta> conta = ContaController.buscarNaCollection(numero);
		if(conta.isPresent()) {
			//obtem os dados atuais da conta
			int agencia = conta.get().getAgencia();
			String titular = conta.get().getTitular();
			int tipo = conta.get().getTipo();
			float saldo = conta.get().getSaldo();
			
			//atualiza a agencia ou mantem valor atual
			System.out.printf("Agencia atual: %d"
					+ "%nDigite o numero da nova agencia (Pressione ENTER para manter o valor atual)", agencia);
			String entrada = leia.nextLine();
			
			agencia = entrada.isEmpty() ? agencia : Integer.parseInt(entrada);
		
			//atualiza o titular ou mantem valor atual
			System.out.printf("Titular atual: %s"
					+ "%nDigite o nome do novo titular (Pressione ENTER para manter o valor atual)", titular);
			entrada = leia.nextLine();
			
			titular = entrada.isEmpty() ? titular : entrada;
			
			//atualiza o saldo ou mantem valor atual
			System.out.printf("Saldo atual: %s"
					+ "%nDigite o novo saldo (Pressione ENTER para manter o valor atual)", saldo);
			entrada = leia.nextLine();
			
			saldo = entrada.isEmpty() ? saldo : Float.parseFloat(entrada.replace(",","."));
			
			switch(tipo) {
			case 1->{
				ContaCorrente cc = (ContaCorrente) conta.get();
				float limite = cc.getLimite();
				
				//atualiza o limite ou mantem valor atual
				System.out.printf("Limite atual: %s"
						+ "%nDigite o novo limite (Pressione ENTER para manter o valor atual)", limite);
				entrada = leia.nextLine();
				
				limite = entrada.isEmpty() ? limite : Float.parseFloat(entrada.replace(",","."));
				
				ContaController.atualizar(new ContaCorrente(numero, agencia, tipo, titular, saldo, limite, tipo));
				}
			case 2->{
			ContaPoupanca cp = (ContaPoupanca) conta.get();
			float aniversario = cp.getAniversario();
			
			//atualiza o aniversario ou mantem valor atual
			System.out.printf("Dia do aniversario atual: %s"
					+ "%nDigite o novo dia do aniversario da conta (Pressione ENTER para manter o valor atual)", aniversario);
			entrada = leia.nextLine();
			
			aniversario = entrada.isEmpty() ? aniversario : Integer.parseInt(entrada);
			
			ContaController.atualizar(new ContaPoupanca(numero, agencia, tipo, titular, saldo, aniversario, tipo));
			}
			default -> System.out.println("Tipo de conta invalido!");
			}
		}else {
			System.out.printf("\nA conta numero %d nao foi encontrada!",numero);
		}
	}
	public static void sacar() {
		System.out.println("Digite o numero da conta: ");
		int numero = leia.nextInt();
		
		System.out.println("Digite o valor do saque: ");
		float valor = leia.nextFloat();
		leia.nextLine();
	
		ContaController.sacar(numero, valor);
	}
	public static void depositar() {
		System.out.println("Digite o numero da conta: ");
		int numero = leia.nextInt();
		
		System.out.println("Digite o valor do deposito: ");
		float valor = leia.nextFloat();
		leia.nextLine();
	
		ContaController.depositar(numero, valor);
	}
	public static void transferir() {
		System.out.println("Digite o numero da conta de origem: ");
		int numeroOrigem = leia.nextInt();
		
		System.out.println("Digite o numero da conta de destino: ");
		int numeroDestino = leia.nextInt();
		
		System.out.println("Digite o valor da transferencia: ");
		float valor = leia.nextFloat();
		leia.nextLine();
	
		ContaController.transferir(numeroOrigem, numeroDestino, valor);
	}
	public static void listarPorTitular() {
		System.out.println("Digite o nome do titular da conta: ");
		String titular = leia.nextLine();
		
		ContaController.listarPorTitular(titular);
	}
}
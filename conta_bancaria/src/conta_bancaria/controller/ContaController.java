package conta_bancaria.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import conta_bancaria.model.Conta;
import conta_bancaria.repository.ContaRepository;
import conta_bancaria.util.Cores;

public class ContaController implements ContaRepository{

	private List<Conta> listaContas = new ArrayList<Conta>();
	int numero = 0;
	
	@Override
	public void listarTodas() {
		for (var conta : listaContas) {
			conta.visualizar();
		}
	}

	@Override
	public void cadastrar(Conta conta) {
		listaContas.add(conta);
		System.out.printf(Cores.TEXT_PINK, "A conta numero %d foi criada com sucesso! \n", conta.getNumero(), Cores.TEXT_RESET);
		
	}

	@Override
	public void procurarPorNumero(int numero) {
		Optional<Conta> conta = buscarNaCollection(numero);
		
		if(conta.isPresent())
			conta.get().visualizar();
		else
			System.out.printf("\nA conta numero %d nao foi encontrada!", numero);
	}

	@Override
	public void atualizar(Conta conta) {
		Optional<Conta> buscaConta = buscarNaCollection(conta.getNumero());		
		if(buscaConta.isPresent()) {
			listaContas.set(listaContas.indexOf(buscaConta.get()),conta);
				System.out.printf("\nA conta %d foi atualizada com sucesso!", conta.getNumero());
		}else
			System.out.printf("\nA conta numero %d nao foi encontrada!", conta.getNumero());
		
	}

	@Override
	public void deletar(int numero) {
		Optional<Conta> conta = buscarNaCollection(numero);
		
		if(conta.isPresent()) {
			if (listaContas.remove(conta.get()))
				System.out.printf("\nA conta %d foi excluida com sucesso!", numero);
		}else
			System.out.printf("\nA conta numero %d nao foi encontrada!", numero);
	}

	@Override
	public void sacar(int numero, float valor) {
		Optional<Conta> conta = buscarNaCollection(numero);
		
		if(conta.isPresent()) {
			if (conta.get().sacar(valor))
				System.out.printf("\nO saque no valor de %.2f na conta numero %d foi efetuado com sucesso!", valor, numero);
			else 
				System.out.printf("\nO saque no valor de %.2f na conta numero %d nao foi efetuado devido ao saldo insuficiente!", valor, numero);
		}else
			System.out.printf("\nA conta numero %d nao foi encontrada!", numero);
	}

	@Override
	public void depositar(int numero, float valor) {
		Optional<Conta> conta = buscarNaCollection(numero);
		
		if(conta.isPresent()) {
			conta.get().depositar(valor);
				System.out.printf("\nO deposito no valor de %.2f na conta numero %d foi efetuado com sucesso!", valor, numero);
		}else
			System.out.printf("\nA conta numero %d nao foi encontrada!", numero);
	}

	@Override
	public void transferir(int numeroOrigem, int numeroDestino, float valor) {
		Optional<Conta> contaOrigem = buscarNaCollection(numeroOrigem);
		Optional<Conta> contaDestino = buscarNaCollection(numeroDestino);
		
		if(contaOrigem.isPresent() && contaDestino.isPresent()) {
			if (contaOrigem.get().sacar(valor)) {
				contaDestino.get().depositar(valor);
				System.out.printf("\nA transferencia no valor de %.2f da conta numero %d para a conta %d foi efetuada com sucesso!", valor, numeroOrigem, numeroDestino);
			}else 
				System.out.printf("\nA transferencia no valor de %.2f da conta numero %d para a conta %d nao foi efetuada devido ao saldo insuficiente!", valor, numeroOrigem, numeroDestino);
		}else
			System.out.printf("\nA conta numero %d e/ou a conta numero %d nao foram encontradas!", numeroOrigem, numeroDestino);
	}
	
	@Override
	public void listarPorTitular(String titular) {
		List<Conta> listaTitulares = listaContas.stream()
				.filter(conta -> conta.getTitular().toUpperCase().contains(titular.toUpperCase()))
				.collect(Collectors.toList());
		
		if(listaTitulares.isEmpty())
			System.out.printf("\nNenhum titular com o nome %s foi encontrado", titular);
		else
		listaTitulares.forEach(conta -> conta.visualizar());
	}
		
	// Metodo auxiliar
	public int gerarNumero() {
		return ++ numero;
	}
	public Optional<Conta> buscarNaCollection(int numero){
		for(var conta : listaContas) {
			if (conta.getNumero() == numero)
				return Optional.of(conta);
			}
		return Optional.empty();
	}

	
}

package atividades20do08de2025;

import java.util.Scanner;

public class Atividade5 {
Scanner ler = new Scanner(System.in);
	
	int id;
	String tipoConta;
	double saldo;
	public Scanner getLer() {
		return ler;
	}
	public void setLer(Scanner ler) {
		this.ler = ler;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTipoConta() {
		return tipoConta;
	}
	public void setTipoConta(String tipoConta) {
		this.tipoConta = tipoConta;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public void exibirConta() {
		System.out.println("ID: " + id);
		System.out.println("Tipo: " + tipoConta);
		System.out.println("Saldo: " + saldo);
    }
	public void sacar() {
		System.out.println("Informe o valor de saque: ");
		int saque = ler.nextInt();
		
		if (saldo >= saque ) {
			saldo -=  saque;
		} else {
			System.out.println("Saldo insuficiente!");
		}
	
	}
	public void depositar() {
		System.out.println("Informe o valor de depositar: ");
		int deposito = ler.nextInt();
		saldo +=  deposito;
	}
}



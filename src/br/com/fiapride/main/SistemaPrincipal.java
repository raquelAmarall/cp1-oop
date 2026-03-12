package br.com.fiapride.main;
import br.com.fiapride.model.Veiculo; // importando classe Veiculo

public class SistemaPrincipal {

	public static void main(String[] args) {
		
		// Criando primeiro objeto
		Veiculo veiculo1 = new Veiculo("Carlos", "ABC-1234", 10);
		System.out.println("PRIMEIRO VEÍCULO");
		System.out.println("Adicionando 10L de gasolina");
		veiculo1.adicionar(10);
		System.out.println("Você gastou 5L");
		veiculo1.gastar(5);
		
		// Criando segundo objeto
		Veiculo veiculo2 = new Veiculo("Raquel", "1234-5678", 10);
		System.out.println("SEGUNDO VEÍCULO");
		System.out.println("Adicionando 10L de gasolina");
		veiculo2.adicionar(10);
		System.out.println("Você gastou 30L");
		veiculo2.gastar(30);
		
		//Exibindo informações
		System.out.println("--- Sistema de frota (FIAP RIDE) ---");
		System.out.println("1º veículo");
		System.out.println("Dono: " + veiculo1.getDono() + " Placa: " + veiculo1.getPlaca() + " Gasolina atual: " + veiculo1.getGasolina());
		System.out.println("2º veículo");
		System.out.println("Dono: " + veiculo2.getDono() + " Placa: " + veiculo2.getDono() + " Situação: PARADO!" + " Gasolina atual: " + veiculo2.getGasolina());

	}

}

package br.com.fiapride.model;

public class Veiculo {
	
	private String dono;
	private String placa;
	private double gasolina;
	
	
	public Veiculo(String dono, String placa, double gasolina) {
		this.setDono(dono);
		this.setPlaca(placa);
		this.setGasolina(gasolina);
	}
	
	public String getDono(){
		return this.dono;
	}
	
	private void setDono(String dono) {
		this.dono = dono;
	}
	
	public String getPlaca(){
		return this.placa;
	}
	
	private void setPlaca(String placa) {
		this.placa = placa;
	}
	
	public double getGasolina(){
		return this.gasolina;
	}
	
	private void setGasolina(double gasolina) {
		if (gasolina <= 0) {
			System.out.println("Não há gasolina suficiente para andar!");
			this.gasolina = 0;
		}else {
			this.gasolina = gasolina;			
		}
	}
	
	public void adicionar(double valor) {
		double gasolina = this.getGasolina();
		gasolina = gasolina + valor;
		this.setGasolina(gasolina);
	 }
	
	public void gastar(double valor) {
		double gasolina = this.getGasolina();
		gasolina = gasolina - valor;
		this.setGasolina(gasolina);
	 }
}

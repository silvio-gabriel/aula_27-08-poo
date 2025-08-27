package sem2.aula04;

public class Ferrari implements Veiculo {

	@Override
	public void ligar() {
		System.out.println("ta ligado");
	}

	@Override
	public void desligar() {
		System.out.println("nao desligar");
	}

	@Override
	public void manobrar() {
		System.out.println("nao esta manobrando");
	}

	@Override
	public void engatar() {
		System.out.println("engatar 5ª marcha");
	}

	@Override
	public void acelerar() {
		System.out.println("acelerando");
	}

	@Override
	public void frear() {
		System.out.println("nao esta freiando");
	}

}

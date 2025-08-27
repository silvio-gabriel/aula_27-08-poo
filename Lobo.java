package sem2.aula04;

public class Lobo implements Animal{
	
	@Override
	public void dormir(){
			System.out.println("o lobo esta dormindo");
	}
	@Override
	public void caminhar() {
		System.out.println("lobo esta parado");
	}
	@Override
	public void correr(){
		System.out.println("lobo nao esta correndo");
	}
	@Override
	public void emitirSom() {
		System.out.println("lobo nao esta uivando");
	}

}

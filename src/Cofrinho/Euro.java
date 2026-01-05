package Cofrinho;

public class Euro extends Moeda{
	
	

	Euro(double v) {
		super(v);
		
	}

	@Override
	void info() {
		System.out.println("Euro: " + valor);
		
	}
	
	@Override
	double converter() {
		double totalEuro = 6*valor;
		return totalEuro;
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}

}

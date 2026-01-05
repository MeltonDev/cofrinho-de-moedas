package Cofrinho;

public class Real extends Moeda{
	
	

	Real(double v) {
		super(v);
		
	}

	@Override
	void info() {
		System.out.println("Real: " + valor);
		
	}
	
	@Override
	double converter() {
		double totalReal = valor;
		return totalReal;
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

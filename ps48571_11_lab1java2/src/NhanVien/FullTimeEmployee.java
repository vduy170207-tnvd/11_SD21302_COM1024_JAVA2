package NhanVien;

public class FullTimeEmployee extends employee{
	private double bonus;
	private double penalty;

	public FullTimeEmployee(String id, String ten, double basicSalary) {
		super(id, ten, basicSalary);
	}

	public FullTimeEmployee(String id, String ten, double basicSalary, double bonus, double penalty) {
		super(id, ten, basicSalary);
		this.setBonus(bonus);
		this.setPenalty(penalty);
	}

	public double getBonus() {
		return bonus;
	}

	public boolean setBonus(double bonus) {
		if(bonus >= 0) {
			this.bonus = bonus;
			return true;
		}
		return false;
	}

	public double getPenalty() {
		return penalty;
	}

	public boolean setPenalty(double penalty) {
		if(penalty >= 0) {
			this.penalty = penalty;
			return true;
		}
		return false;
	}

	public double income() {
		return super.income() + bonus - penalty;
	}

	@Override
	public String toString() {
		return super.toString() + " FullTimeEmployee [bonus=" + bonus + ", penalty=" + penalty + "]";
	}
}

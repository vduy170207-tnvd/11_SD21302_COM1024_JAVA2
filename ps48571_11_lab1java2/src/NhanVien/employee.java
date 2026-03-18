package NhanVien;

public class employee {
	public class Employee {
		
		
		private String id;
		private String ten;
		 private double basicSalary;
		
		public String getId() {
			return id;
		}
		

		public void setId(String id) {
			if(id != "") {
				this.id = id;
			}else {
				System.out.println("Id không được để rỗng");
			}
		}
		public String getTen() {
			return ten;
		}
		public void setTen(String name) {
			this.ten = ten;
		}
		public double getBasicSalary() {
			return basicSalary;
		}
		public void setBasicSalary(double basicSalary) {
			if(basicSalary >= 0) {
				this.basicSalary = basicSalary;
			}else {
				System.out.println("Lương phải >= 0");
			}
		}
		public double income() {
			return basicSalary;
		}
		@Override
		public String toString() {
			
			return  "Employee [id=" + id + ", ten=" + ten + ", basicSalary=" + basicSalary + ", income()=" + income() + "]";

	}
}

	
}

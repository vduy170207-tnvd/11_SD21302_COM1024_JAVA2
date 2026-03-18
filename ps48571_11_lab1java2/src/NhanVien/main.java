package NhanVien;



	import java.util.ArrayList;

	public class main {

		public static void main(String[] agrs) {

			ArrayList<employee> listEmployee = new ArrayList<employee>();

			employee e1 = new employee("E01","Nam",5000);

			listEmployee.add(e1);
			listEmployee.add(new FullTimeEmployee("E02","Lan",6000,1000,200));
			listEmployee.add(new FullTimeEmployee("E03","Minh",5500,500,100));
			listEmployee.add(new PartTimeEmployee("E04","Hoa",0,80,20));
			listEmployee.add(new PartTimeEmployee("E05","An",0,60,25));

			for (employee e : listEmployee) {
				System.out.println(e.toString());
			}

			employee max = listEmployee.get(0);

			for(employee e : listEmployee) {
				if(e.income() > max.income()) {
					max = e;
				}
			}

			System.out.println("\nNhân viên có thu nhập cao nhất:");
			System.out.println(max);
		}
	}


package model;

public class empleados {

	//====== ATRIBUTOS ======
	private int id;
	private String first_name;
	private String last_name;
	private String department;
	private double salario;
	
	//====== CONSTRUCTORES ======
	public empleados() {

	}
	
	public empleados(int id, String first_name, String last_name, String department, double salario) {
		this.id = id;
		this.first_name = first_name;
		this.last_name = last_name;
		this.department = department;
		this.salario = salario;
	}

	//====== GETTER Y SETTER ======
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirst_name() {
		return first_name;
	}

	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}

	public String getLast_name() {
		return last_name;
	}

	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	//====== TOSTRING ======
	public String toString() {
		return "Empleados \n id: " + id + "| Nombre: " + first_name + 
				" | Apellido: " + last_name + " | Departamento: "
				+ department + " | Salario: " + salario + "\n";
	}

	
}

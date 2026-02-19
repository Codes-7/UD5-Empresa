package View;
import java.util.Scanner;
//import java.sql.SQLException;
import java.sql.*;
import Controller.empleadoController;

public class empleadoView {

	private static Scanner sc = new Scanner (System.in);
	private static empleadoController emController = new empleadoController();
	
	public static void main(String[] args) {
		try {
			iniciar();
		} catch (SQLException e) {
			System.err.println("Error al cargar el archivo.");
			e.printStackTrace();
		}

	}
	public static void iniciar() throws SQLException {
		int opcion = -1;
		do {
			mostrarMenu();
			opcion = Integer.parseInt(sc.nextLine());
			switch (opcion) {
			case 1: 
				System.out.println("Introduce el sueldo: ");
				System.out.println(
						emController.getPorSueldo(Double.parseDouble(sc.nextLine())));
				
				break;
			case 2:
				System.out.println("Introduce el sueldo mínimo: ");
				double min = Double.parseDouble(sc.nextLine());
				System.out.println("Introduce el sueldo máximo: ");
				double max = Double.parseDouble(sc.nextLine());
				System.out.println(
						emController.getMinMax(min,max));
				break;
			case 3: 
				System.out.println("Introduce el departamento: ");
				System.out.println(emController.getDepartamento(sc.nextLine()));
				break;
			default:
			}
		} while (opcion != 0);
	}
	
	public static void mostrarMenu() {
		System.out.println("====== MENÚ ======");
		System.out.println("1. Visualizar por sueldo.");
		System.out.println("2. Visualizar sueldos entre dos valores.");
		System.out.println("3. Visualizar por departamento.");
		System.out.println("0. Salir.");
		System.out.println("Opción: ");
	}

}

package dao;
import java.sql.*;
import java.util.*;

import model.empleados;
public class empleadoDao {

	private Connection conexion() {
		//Se establece conexión con la base de datos
		String url = "jdbc:mysql://localhost:3306/empresa";
		String username = "root";
		String password = "";
		Connection conexion = null;
		
		try {
			conexion = DriverManager.getConnection(url, username, password);
			System.out.println("Conectado a la base de datos");
		} catch (SQLException e) {
			System.out.println("Error al conectar: " +e.getMessage());
		}
		return conexion;
	}
	
	//1. Buscar empleado salario

	public List <empleados> getEmpleados(double salario) throws SQLException{
		List <empleados> lista = new ArrayList<>();
		//String consulta
		String sql = "SELECT * FROM empleados WHERE salario>=?";

		try (Connection con = conexion(); 
				PreparedStatement ps = con.prepareStatement(sql); 
				){
			ps.setDouble(1, salario);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					lista.add(new empleados (
							rs.getInt("id"), 
							rs.getString("first_name"), 
							rs.getString("last_name"), 
							rs.getString("department"), 
							rs.getDouble("salario") 
							));
				}
			}
		} catch (SQLException e) {
			System.err.println("Error en el método getEmpleados: " +e.getMessage());
		}
		return lista;
	}
	
	//2. Min max salario
	public List <empleados> getMinMaxEmpleados (double min, double max) throws SQLException{
		//Creamos un arraylist vacio
		List <empleados> lista = new ArrayList<>();
		//Realizamos la consulta
		String sql = "SELECT * FROM empleados WHERE salario>? AND salario<?";
		//Buscamos en la BBDD
		try (Connection con = conexion(); PreparedStatement ps = con.prepareStatement(sql);){
			ps.setDouble(1, min);
			ps.setDouble(2, max);
			try (ResultSet rs = ps.executeQuery()){
				//Mientras haya registros en la BBSS los asigna al arrayList
				while (rs.next()) {
					lista.add(new empleados(
							rs.getInt("id"),
							rs.getString("first_name"),
							rs.getString("last_name"),
							rs.getString("department"),
							rs.getDouble("salario")
							));
					
				}
			}
		} catch (SQLException e) {
			System.err.println("Error en el método getEmpleados: " +e.getMessage());
		}
		return lista;
	}
	
	//3. Buscar empleado por departamento
	public List <empleados> getPorDepartamento (String departamento) throws SQLException{
		//Creamos el arrayList vacío
		List <empleados> lista = new ArrayList<>();
		//Realizamos la consulta
		String sql =  "SELECT * FROM empleados WHERE department=?";
		//Buscamos en la base de datos
		try (Connection con = conexion(); PreparedStatement ps = con.prepareStatement(sql);){
			ps.setString(1, departamento);
			
			//Busca registros en la BBDD 
			try (ResultSet rs = ps.executeQuery()){
				//Y los asigna a la lista
				while (rs.next()) {
					lista.add(new empleados(
							rs.getInt("id"),
							rs.getString("first_name"),
							rs.getString("last_name"),
							rs.getString("department"),
							rs.getDouble("salario")
							));
				}
			}
			
		} catch(SQLException e) {
			System.err.println("Error en el método getEmpleados: " +e.getMessage());
		}
		return lista;
	}
}

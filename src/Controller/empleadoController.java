package Controller;
import java.sql.*;
import java.util.List;

import dao.empleadoDao;
import model.empleados;

public class empleadoController {
	//Atributos que voy a necesitar
	private empleadoDao empDao;
	
	public empleadoController(){
		empDao = new empleadoDao();
	}
	
	//Opción 1 menú
	public List <empleados> getPorSueldo(double salario) throws SQLException{
		return empDao.getEmpleados(salario);
	}
	
	//Opción 2 menú
	public List <empleados> getMinMax(double min, double max) throws SQLException{
		return empDao.getMinMaxEmpleados(min,max);
	}
	
	//Opción 3 menú
	public List <empleados> getDepartamento(String departamento) throws SQLException{
		return empDao.getPorDepartamento(departamento);
	}
	
}

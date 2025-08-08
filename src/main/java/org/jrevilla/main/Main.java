package org.jrevilla.main;

import jakarta.persistence.EntityManager;
import org.jrevilla.Util.UtilEntity;
import org.jrevilla.entity.Employee;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManager em = UtilEntity.getEntityManager();
        List<Employee> employees = em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        System.out.println("----Listar Todos----");
        employees.forEach(System.out::println);

        System.out.println("----Buscar Uno----");
        int employeeId = 3;
        Employee employee = em.find(Employee.class, employeeId);
        System.out.println("Empleado encontrado " + employee);

        /*System.out.println("----Crear Uno----");
        Employee newEmployee = new Employee();
        newEmployee.setFirstName("Diego");
        newEmployee.setPaSurname("Martinez");
        newEmployee.setMaSurname("Galarza");
        newEmployee.setEmail("dmartinez@example.com");
        newEmployee.setSalary((float)34000);

        em.getTransaction().begin();
        em.persist(newEmployee);
        em.getTransaction().commit();

        System.out.println("Nuevo Empleado creado "+newEmployee);

        System.out.println("----Actualizar----");
        int employeeToUpdateId = 2;
        Employee employeeToUpdate = em.find(Employee.class,employeeToUpdateId);
        System.out.println("Empleado a modificar" + employeeToUpdate);

        employeeToUpdate.setFirstName("Irving");
        employeeToUpdate.setPaSurname("Juarez");
        employeeToUpdate.setSalary(970000F);

        em.getTransaction().begin();
        em.merge(employeeToUpdate);
        em.getTransaction().commit();

        System.out.println("Empleado actualizado " + employeeToUpdate); */

        System.out.println("---Eliminar---");
        Integer employeeToDeleteId = 3;
        Employee employeeToDelete = em.find(Employee.class, employeeToDeleteId);

        System.out.println("Empleado a eliminar " + employeeToDelete);

        em.getTransaction().begin();
        em.remove(employeeToDelete);
        em.getTransaction().commit();
        em.close();

    }
}
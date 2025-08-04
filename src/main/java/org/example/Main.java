import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[10];

        employees[0] = new Employee("João Silva", "joao@empresa.com", 30, 4500.0);
        employees[1] = new Employee("Maria Santos", "maria@empresa.com", 28, 4200.0);
        employees[2] = new Employee("Carlos Oliveira", "carlos@empresa.com", 35, 5500.0);
        employees[3] = new Employee("Ana Pereira", "ana@empresa.com", 32, 4800.0);
        employees[4] = new Employee("Pedro Costa", "pedro@empresa.com", 40, 6000.0);
        employees[5] = new Employee("Juliana Almeida", "juliana@empresa.com", 27, 4300.0);

        employees[6] = new Intern("Fernando Gomes", "fernando@empresa.com", 22, 1500.0);
        employees[7] = new Intern("Camila Ribeiro", "camila@empresa.com", 23, 1800.0);
        employees[8] = new Intern("Lucas Martins", "lucas@empresa.com", 21, 1900.0);
        employees[9] = new Intern("Patrícia Nunes", "patricia@empresa.com", 24, 2000.0);


        try (FileWriter writer = new FileWriter("employees.txt")) {
            for (Employee emp : employees) {
                writer.write(
                        "Nombre: " + emp.getName() +
                                ", Email: " + emp.getEmail() +
                                ", Edad: " + emp.getAge() +
                                ", Salário: " + emp.getSalary() + "\n"
                );
            }
            System.out.println("Archivo employees.txt creado con exito!");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }

        try {
            Intern invalidIntern = new Intern("Teste", "erro@empresa.com", 20, 25000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
}
import java.util.ArrayList;
import java.util.List;

import controllers.InverntoryController;
import models.LabSupply;

public class App {
    public static void main(String[] args) throws Exception {
        List<LabSupply> supplyes = new ArrayList<>();
        supplyes.add(new LabSupply("IN-205-104" , "Ana Torres", 80));
        supplyes.add(new LabSupply("IN-201-101" , "Luis Mora", 15));
        supplyes.add(new LabSupply("IN-208-108" , "Carlos vega", 45));
        supplyes.add(new LabSupply("in-205-104" , "Ana Torres", 80));
        supplyes.add(new LabSupply("IN-203-103" , "Luis Andrade", 30));
        supplyes.add(new LabSupply("IN-207-107" , "Mateo Rojas", 5));
        supplyes.add(new LabSupply("IN-202-102" , "Sofia Cordero", 55));
        supplyes.add(new LabSupply("IN-206-106" , "Carlos Mendez ", 90));
        supplyes.add(new LabSupply("IN-204-105" , "Ana Molina", 20));
        runMetodo1(supplyes );
        runMetodo2(supplyes);
    }

    

    private static void runMetodo1(List<LabSupply> supplyes) {
        InverntoryController nuevo = new InverntoryController();
        System.out.println(nuevo.filterAndSortSupplyes(supplyes, 0));
    }
    private static void runMetodo2(List<LabSupply> supplyes) {
        InverntoryController hola = new InverntoryController();
        System.out.println("Metodo dossssss:)))");
        System.out.println(hola.groupCodesByStrock(supplyes));
    }
}

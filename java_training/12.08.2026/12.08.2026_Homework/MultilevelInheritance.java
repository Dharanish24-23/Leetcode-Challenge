package day4;

class MLPerson {

    void displayPerson() {
        System.out.println("This is Person");
    }
}

class MLEmployee extends MLPerson {

    void displayEmployee() {
        System.out.println("This is Employee");
    }
}

class MLManager extends MLEmployee {

    void displayManager() {
        System.out.println("This is Manager");
    }
}

public class MultilevelInheritance {

    public static void main(String[] args) {

        MLManager manager = new MLManager();

        manager.displayPerson();
        manager.displayEmployee();
        manager.displayManager();
    }
}
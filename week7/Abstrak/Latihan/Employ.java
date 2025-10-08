public abstract class Employ{
    String name;
    int salary;

    public Employ(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName(){
        return this.name;
    }

    public int salary(){
        return this.salary;
    }

    public abstract double calculateBonus();
}


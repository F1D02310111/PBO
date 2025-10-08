public class Manager extends Employ{
    public Manager(String name, int salary){
        super (name, salary);
    }

    @Override
    public double calculateBonus(){
        return this.salary * 0.2;
    }
}
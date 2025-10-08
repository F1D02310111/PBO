public class Staff extends Employ{
    public Staff(String name, int salary){
        super (name, salary);
    }

    @Override
    public double calculateBonus(){
        return this.salary * 0.1;
    }
}
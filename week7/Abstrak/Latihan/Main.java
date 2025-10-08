public class Main{
    public static void main(String[] args) {
        Employ manager = new Manager ("Indi", 7000000);
        Employ staff = new Staff ("Jijah", 4000000);

        System.out.println(manager.getName() + " mendapatkan bonus: Rp " + manager.calculateBonus() + " total gaji bulan ini: Rp " + (manager.salary() + manager.calculateBonus()));
        System.out.println(staff.getName() + " mendapatkan bonus: Rp " + staff.calculateBonus() + " total gaji bulan ini: Rp " + (staff.salary() + staff.calculateBonus()));
    }
}
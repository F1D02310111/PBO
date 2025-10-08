public class Dog extends Animal{
    String breed;
    
    public static void main(String[] args) {
        Animal animal = new Animal("Leo ", 5);
        System.out.println (animal.getName());
        System.out.println (animal.getAge());
        animal.makeSound();
    }


}
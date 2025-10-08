public class Animal{
    String name;
    int age;

    public Animal (String name, int age){
    this.name = name;
    this.age = age;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return this.age;
    }

    public void makeSound(){
        System.out.println (name + "membuat suara");
    }

    public static void main(String[] args) {
        Animal animal = new Animal("Ciki ", 5);
        System.out.println (animal.getName());
        System.out.println (animal.getAge());
        animal.makeSound();
    }

}


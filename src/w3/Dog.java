package w3;

public class Dog extends Animal{
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "：汪汪汪！");
    }

    // 子类独有方法
    public void guardHome() {
        System.out.println(name + "正在看家");
    }

    @Override
    public String toString() {
        return "Dog{name='" + name + "'}";
    }
}
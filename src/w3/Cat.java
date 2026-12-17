package w3;
public class Cat  extends Animal{
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "：喵~");
    }
    // 子类独有方法
    public void climbTree() {
        System.out.println(name + "正在爬树");
    }

    @Override
    public String toString() {
        return "Cat{name='" + name + "'}";
    }
}
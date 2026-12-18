package w3;

public class E2 {
    public static void main(String[] args) {
        animalTest();
    }

    public static void animalTest() {
//       向上转型
        Animal cat = new Cat("咪咪");
        Animal dog = new Dog("旺财");

        cat.makeSound();
        dog.makeSound();

        Animal[] animals = {
                new Cat("橘猫"),
                new Dog("大黄"),
                new Cat("小黑"),
                new Dog("豆豆")
        };
        for (Animal animal : animals) {
            animal.makeSound();
            // 打印对象，自动调用toString
            System.out.println(animal);

            // 3.instanceof 判断，向下转型调用子类独有方法
            if (animal instanceof Cat) {
                Cat cat1 = (Cat) animal;
                cat1.climbTree();
            }
            if (animal instanceof Dog) {
                Dog dog1 = (Dog) animal;
                dog1.guardHome();
            }
            System.out.println();
        }
        System.out.println("--------调用多态工具方法--------");
        letAnimalCry(new Cat("年糕"));
        letAnimalCry(new Dog("可乐"));
    }

    private static void letAnimalCry(Animal animal) {
        animal.makeSound();
    }
}
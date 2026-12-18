package w3;

public interface Shape {

    // ✅ 合法：默认 public static final，是【常量】，不属于实例变量
//    String NAME = "test";

    // ❌ 编译报错！想定义实例成员变量，接口不支持
//    private int age;
    // 抽象方法，默认 public abstract
    double area();
    double perimeter();
}

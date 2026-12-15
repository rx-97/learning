package w3;

public class Student {
    private String name;
    private int age;
    private double score;
    private static int count = 0;

    public static int getCount() {
        return count;
    }

    public Student() {
        this("未知姓名", 0, 0.0);   // this()调用本类其他构造，必须第一行
    }

    public Student(String name, int age, double score) {
        setName(name);
        setAge(age);
        setScore(score);
        count++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        // 封装：setter做合法性校验
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("年龄不合法！");
        }
        this.age = age;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("分数必须0~100");
        }
        this.score = score;
    }

    public void introduce() {
        System.out.printf("我叫%s，%d岁，分数：%.1f%n", name, age, score);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", score=" + score + "}";
    }
}

package w3;

public class E1 {


    public static void main(String[] args) {
        demoStudents();
        demoBooks();
    }

    private static void demoStudents() {
        Student s1 = new Student("张三", 18, 85.5);
        Student s2 = new Student("李四", 20, 92.0);
        Student s3 = new Student(); // 无参构造
        s1.introduce();
        s2.introduce();
        s3.introduce();
        System.out.println("一共创建学生数量：" + Student.getCount());
        s3.setName("王五");
        s3.setAge(19);
        s3.setScore(77);
        System.out.println("修改后：" + s3.getName() + " " + s3.getAge() + " " + s3.getScore());
        Student[] studentArr = new Student[3];
        studentArr[0] = new Student("小明", 17, 88);
        studentArr[1] = new Student("小红", 18, 95);
        studentArr[2] = new Student("小刚", 19, 66);
        for (Student stu : studentArr) {
            stu.introduce();
        }
        Student a = new Student("测试A", 20, 60);
        Student b = a;
        b.setName("修改后的名字");
        System.out.println("a的姓名：" + a.getName());
    }

    private static void demoBooks() {
        Book b1 = new Book("Java 核心技术", 89.0, 10);
        Book b2 = new Book("算法导论", 128.5, 0);
        System.out.println(b1);
        System.out.println(b2);
        try {
            new Book("非法书", -1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("校验生效：" + e.getMessage());
        }
    }
}
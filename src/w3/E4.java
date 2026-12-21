package w3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class E4 {
    public static void main(String[] args) {
        ArrayList<Student2> studentList = new ArrayList<>();
        studentList.add(new Student2(1001, "张三", 88));
        studentList.add(new Student2(1002, "李四", 76));
        studentList.add(new Student2(1003, "王五", 92));
        studentList.add(new Student2(1004, "赵六", 59));
        arrayListDemo(studentList);
        hashMapDemo(studentList);
    }

    private static void arrayListDemo(ArrayList<Student2> studentList) {


        System.out.println("==全部学生列表==");
        for (Student2 student : studentList) {
            System.out.println(student);
        }

        System.out.println("==修改学生信息==");
        studentList.set(1,new Student2(1002, "asd", 79));
        System.out.println("==修改后学生信息==");
        System.out.println(studentList.get(1));

        Iterator<Student2> it = studentList.iterator();
        while (it.hasNext()) {
            Student2 student = it.next();
            System.out.println(student);
            if (student.getScore() < 60) {
                it.remove();
            }
        }
        System.out.println("\n===== 迭代器删除60分以下 =====");
        System.out.println(studentList);

////        removeIf 删除
        studentList.removeIf(student2 -> student2.getScore() <80);
        System.out.println("\n===== removeIf 删掉小于80分 =====");
        System.out.println(studentList);
    }
    private static void hashMapDemo(ArrayList<Student2> studentList) {
        Map<Integer, Student2> stuMap = new HashMap<>();
        for (Student2 s : studentList) {
            stuMap.put(s.getId(), s);
        }
        System.out.println(stuMap);
        System.out.println("\n===== HashMap 根据学号查询 =====");
        int searchId = 1001;
        if (stuMap.containsKey(searchId)) {
            System.out.println("查到：" + stuMap.get(searchId));
        } else {
            System.out.println("不存在该学号");
        }

        // 遍历 map：entrySet 推荐写法
        System.out.println("\n===== entrySet 遍历map =====");
        for (Map.Entry<Integer, Student2> entry : stuMap.entrySet()) {
            System.out.println("key=" + entry.getKey() + " , value=" + entry.getValue());
        }

        // 3. HashMap 频次统计示例：统计名字出现次数
        ArrayList<String> nameList = new ArrayList<>();
        nameList.add("张三");
        nameList.add("张三");
        nameList.add("王五");
        nameList.add("张三");
        nameList.add("王五");

        Map<String, Integer> countMap = new HashMap<>();
        for (String name : nameList) {
            // 有就+1，没有默认0再加1
            countMap.put(name, countMap.getOrDefault(name, 0) + 1);
        }
        System.out.println("\n===== 名字频次统计 =====");
        System.out.println(countMap);
    }
}

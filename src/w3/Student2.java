package w3;

public class Student2 {
    private int id;
    private String name;
    private int score;

    public Student2(int id, String name, int score) {
        setId(id);
        setName(name);
        setScore(score);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        if (score > 100||score<0) {
            throw new IllegalArgumentException("分数必须在 0~100");
        }
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student2{id=" + id + ", name='" + name + "', score=" + score + "}";
    }
}


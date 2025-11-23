public class Student {
    private String name;
    private String studentId;
    private double score1;
    private double score2;
    private double score3;

    //构造方法
    public Student(String name, String studentId, double score1, double score2, double score3) {
        this.name = name;
        this.studentId = studentId;
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;

    }
    //计算平均分的方法
    public double getAverageScore() {
        return (score1 + score2 + score3) / 3;
    }
    //获取学生信息的方法
    public void showInfo() {
        System.out.println("姓名：" + name);
        System.out.println("学号：" + studentId);
        System.out.println("成绩1：" + score1);
        System.out.println("成绩2：" + score2);
        System.out.println("成绩3：" + score3);
        System.out.println("平均分：" + getAverageScore());
    }
    //测试类
    public static class  StudentTest {
        public static void main(String[] args) {
            Student student = new Student("张三", "2021001", 80, 90, 85);
            student.showInfo();
        }
    }
}
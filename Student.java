public class Student {
    
    public int id;
    public String name;
    public int age;
    public String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│ ID       : " + String.format("%-24d", id) + "│");
        System.out.println("│ Name     : " + String.format("%-24s", name) + "│");
        System.out.println("│ Age      : " + String.format("%-24d", age) + "│");
        System.out.println("│ Course   : " + String.format("%-24s", course) + "│");
        System.out.println("└─────────────────────────────────────┘");
    }
}
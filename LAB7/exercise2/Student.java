/* Name  : Efe AKSOY
   Id    : 230446020
   Date  : 28.12.2026
 */
package exercise2;
class Student {
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}

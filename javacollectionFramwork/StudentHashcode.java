package javacollectionFramwork;

import java.util.Objects;

public class StudentHashcode {
    public int rollNo;

    public StudentHashcode() {
    }

    public String name;

    public StudentHashcode(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name=name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';


    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StudentHashcode studentHashcode = (StudentHashcode) o;
        return rollNo == studentHashcode.rollNo;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rollNo);
    }
}

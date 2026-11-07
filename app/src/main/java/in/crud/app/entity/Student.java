package in.crud.app.entity;

import jakarta.persistence.Entity;

@Entity
public class Student {
    private long id;
    private String name;
    private int age;
    private int roll;
    private String email;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getEmail() {
        return email;
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRoll() {
        return roll;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

package com.hycat.fap.entity;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private double hours;
    // khi su dung tabla - database
    // class se map thanh cau truc table
    // tương ứng với từng dòng trong table ~ insert into
    // class subject --- table
    // new --- insert into
    // new subject() --- insert into subject values
    // những bắt buộc class phải có khi chơi với csdl:
    // contructor rỗng
    // ctor full tham số
    // getter, setter
    // toString

    // phaỉ chột , generate.. -> chọn mục tương ứng
    // toàn bộ code rất quan trọng vì giúp ta tạo ra object
    public Subject() {
    }

    public Subject(String name, String code, double hours, int credits) {
        this.hours = hours;
        this.credits = credits;
        this.name = name;
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    @Override
    public String toString() {
        return "Subject{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", credits=" + credits +
                ", hours=" + hours +
                '}';
    }
}

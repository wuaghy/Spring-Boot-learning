package com.hycat.fap;

//import com.hycat.fap.entity.Student;
//import com.hycat.fap.entity.Subject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hycat.fap.entity.*;// không cần khai báo lẻ
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) throws Exception {
        // tạo mới môn học
        Subject swt = new Subject("SWT301", "Software Testing", 3, 45);
        Subject hfs = new Subject("HSF302", "Hibernate and Spring Framework", 3, 45);
        System.out.println("SWT info: " + swt.toString());
        System.out.println("HFS info: " + hfs);
        // tạo mới hồ sơ sinh viên
        Student an = new Student("SE1", "An Nguyễn", 2004, 8.6);
        Student binh = new Student("SE2", "Bình Nguyễn", 2005, 8.7);
        System.out.println("Student info: " + an.toString());
        System.out.println("Student info: " + binh);
        ObjectMapper mapper = new ObjectMapper();
        String anJson = mapper.writeValueAsString(an);
        System.out.println("An json: " + anJson);
//        String cuongJason = "{\"id\":\"SE3\",\"name\":\"Cuong Nguyễn\",\"yob\":2004,\"gpa\":8.8}";
        String cuongJason = """
                {"id":"SE1","name":"An Nguyễn","yob":2004,"gpa":8.6}""";
        Student cuong = mapper.readValue(cuongJason, Student.class);
        System.out.println("Cuong jason: " + cuong);
    }
}

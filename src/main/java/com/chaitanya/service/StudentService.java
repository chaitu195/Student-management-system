package com.chaitanya.service;

import com.chaitanya.dao.StudentDAO;
import com.chaitanya.model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public boolean addStudent(
            String name,
            String email,
            String course,
            double marks) {
        validateStudent(name, email, course, marks);

        Student student = new Student(name, email, course, marks);
        return studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) {
        validateId(id);
        return studentDAO.getStudentById(id);
    }

    public boolean updateStudent(
            int id,
            String name,
            String email,
            String course,
            double marks) {
        validateId(id);
        validateStudent(name, email, course, marks);

        Student student = new Student(id, name, email, course, marks);

        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) {
        validateId(id);
        return studentDAO.deleteStudent(id);
    }

    private void validateStudent(
            String name,
            String email,
            String course,
            double marks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty.");
        }

        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email address.");
        }

        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException(
                    "Course cannot be empty.");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100.");
        }
    }

    private void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be greater than 0.");
        }
    }
}
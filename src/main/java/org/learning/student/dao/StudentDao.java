package org.learning.student.dao;


import org.learning.student.model.Student;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentDao {
    private static final Map<Integer, Student> studentDB = new HashMap<Integer, Student>();

    public void addStudent(Student student) {
        studentDB.put(student.getId(), student);
    }
    public boolean deleteStudent(int id) {
        if(studentDB.get(id)==null){
            return false;
        }
        studentDB.remove(id);
        return true;
    }
    public List<Student> getAllStudents() {
        return List.copyOf(studentDB.values());
    }

}
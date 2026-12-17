package com.wipro.student.controller;

import com.wipro.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Day 1: REST controller with an in-memory list (no database yet).
 * Day 2 replaces the list with MySQL + Spring Data JPA.
 */
@RestController
@RequestMapping("/students")
public class StudentController {

    private final List<Student> students = new CopyOnWriteArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(0);

    public StudentController() {
        // Sample data so GET /students returns something at startup
        students.add(new Student(idGenerator.incrementAndGet(), "Ravi Kumar", "CSE", "ravi@example.com", 85.5));
        students.add(new Student(idGenerator.incrementAndGet(), "Anitha Reddy", "ECE", "anitha@example.com", 91.0));
        students.add(new Student(idGenerator.incrementAndGet(), "Suresh Babu", "IT", "suresh@example.com", 72.25));
    }

    // GET /students -> all students
    @GetMapping
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // GET /students/{id} -> one student, 404 if missing
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /students -> create, returns 201 Created
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        student.setStudentId(idGenerator.incrementAndGet());
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // PUT /students/{id} -> update existing, 404 if missing
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student updated) {
        Optional<Student> existing = findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Student s = existing.get();
        s.setStudentName(updated.getStudentName());
        s.setDepartment(updated.getDepartment());
        s.setEmail(updated.getEmail());
        s.setMarks(updated.getMarks());
        return ResponseEntity.ok(s);
    }

    // DELETE /students/{id} -> 204 No Content, 404 if missing
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {
        boolean removed = students.removeIf(s -> s.getStudentId() == id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    private Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getStudentId() == id).findFirst();
    }
}

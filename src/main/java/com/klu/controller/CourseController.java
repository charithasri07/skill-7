package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Course;
import com.klu.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController 
{

    @Autowired
    CourseService service;

    // Add Course
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course)
    {
        service.addCourse(course);
        return new ResponseEntity<>("Course Added Successfully", HttpStatus.CREATED);
    }

    // View Courses
    @GetMapping
    public ResponseEntity<List<Course>> getCourses()
    {
        return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
    }

    // Update Course
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course)
    {
        boolean updated = service.updateCourse(id, course);

        if(updated)
            return new ResponseEntity<>("Course Updated", HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // Delete Course
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id)
    {
        boolean deleted = service.deleteCourse(id);

        if(deleted)
            return new ResponseEntity<>("Course Deleted", HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // Search by Title
    @GetMapping("/search/{title}")
    public ResponseEntity<?> search(@PathVariable String title)
    {
        List<Course> result = service.searchByTitle(title);

        if(result.isEmpty())
            return new ResponseEntity<>("No Courses Found", HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
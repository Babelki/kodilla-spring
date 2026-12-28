package com.kodilla.bytecode.controller;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kodilla.bytecode.reflection.Student;
@RestController
@RequestMapping("/students")
public class StudentController {
	
	@GetMapping
	public Map<Integer, String> getStudents(//
			@RequestParam(name = "n", defaultValue = "20") int n, //
			@RequestParam(name = "z", defaultValue = "10") int z) //
	throws NoSuchFieldException, IllegalAccessException {
		Field indexNumberField = Student.class.getDeclaredField("indexNumber");
		indexNumberField.setAccessible(true);
		Map<Integer, String> studentMap = new HashMap<>();
		Student[] students = new Student[n];
		for (int i = 0; i < students.length; i++) {
			students[i] = buildStudent(z, studentMap);
		    String indexNumber = (String) indexNumberField.get(students[i]);
			studentMap.put(System.identityHashCode(students[i]), indexNumber);
		}
		return studentMap;
	}

	private Student buildStudent(int z, Map<Integer, String> studentMap) {
		Student student;
		int id;
		do {
			student = new Student(z);
	    	id = System.identityHashCode(student);
	    } while (studentMap.containsKey(id));
		
		return student;
	}

}

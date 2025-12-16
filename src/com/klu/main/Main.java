package com.klu.main;



import java.util.ArrayList;

import com.klu.person.Person;
import com.klu.person.MarksRecord;
import com.klu.person.AttendanceRecord;
import com.klu.analyzer.Analyzer;
import com.klu.analyzer.CorrelationAnalyzer;
import com.klu.files.Files;


public class Main {
	 public static void main(String[] args) {

	        ArrayList<AttendanceRecord> attendanceList = new ArrayList<>();
	        ArrayList<MarksRecord> marksList = new ArrayList<>();

	        

	        // ===== STUDENT 1 =====
	        try {
	            AttendanceRecord a1 =
	                    new AttendanceRecord(1, "Architha", -5, 100);

	            attendanceList.add(a1);

	            if ("Eligible".equalsIgnoreCase(a1.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(1, "Architha", "Java", 80, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 1 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 2 =====
	        try {
	            AttendanceRecord a2 =
	                    new AttendanceRecord(2, "Ravi", 90, 100);

	            attendanceList.add(a2);

	            if ("Eligible".equalsIgnoreCase(a2.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(2, "Ravi", "Java", 80, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 2 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 3 (DETENTION → EXTRA ATTENDANCE) =====
	        try {
	            AttendanceRecord a3 =
	                    new AttendanceRecord(3, "Sita", 60, 100);

	            // Extra-curricular attendance (sports/NCC)
	            a3.addExtraCurricularAttendance(25); // 60 → 85

	            attendanceList.add(a3);

	            if ("Eligible".equalsIgnoreCase(a3.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(3, "Sita", "Java", 70, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 3 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 4 =====
	        try {
	            AttendanceRecord a4 =
	                    new AttendanceRecord(4, "Mousika", 0, 100);

	            attendanceList.add(a4);

	            if ("Eligible".equalsIgnoreCase(a4.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(4, "Mousika", "Java", 90, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 4 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 5 =====
	        try {
	            AttendanceRecord a5 =
	                    new AttendanceRecord(5, "Deepthi", 100, 100);

	            attendanceList.add(a5);

	            if ("Eligible".equalsIgnoreCase(a5.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(5, "Deepthi", "Java", 90, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 5 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 6 (CONDONATION → EXTRA ATTENDANCE) =====
	        try {
	            AttendanceRecord a6 =
	                    new AttendanceRecord(6, "Mounika", 80, 100);

	            // Extra-curricular attendance
	            a6.addExtraCurricularAttendance(5); // 80 → 85

	            attendanceList.add(a6);

	            if ("Eligible".equalsIgnoreCase(a6.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(6, "Mounika", "Java", 90, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 6 skipped: " + e.getMessage());
	        }

	        // ===== STUDENT 7 =====
	        try {
	            AttendanceRecord a7 =
	                    new AttendanceRecord(7, "Keerthi", 82, 100);

	            attendanceList.add(a7);

	            if ("Eligible".equalsIgnoreCase(a7.getAttendanceStatus())) {
	                marksList.add(new MarksRecord(7, "Keerthi", "Java", 90, 100));
	            }

	        } catch (IllegalArgumentException e) {
	            System.out.println("Student 7 skipped: " + e.getMessage());
	        }

	        // ===== WRITE CSV =====
	        if (!attendanceList.isEmpty()) {
	            Files.writeAttendanceCSV(attendanceList);
	            Files.writeMarksCSV(marksList);
	        }
	     // ===== READ FILES =====
	        Files.readAttendanceCSV();
	        Files.readMarksCSV();

	   
	        Analyzer analyzer = new CorrelationAnalyzer();

	        for (AttendanceRecord att : attendanceList) {

	            System.out.println("Student Id        : " + att.getId());
	            System.out.println("Student Name      : " + att.getName());
	            System.out.println("Attendance %      : " + att.CalculatePercentage());
	            System.out.println("Attendance Status : " + att.getAttendanceStatus());

	            if ("Eligible".equalsIgnoreCase(att.getAttendanceStatus())) {

	                MarksRecord m = null;
	                for (MarksRecord mr : marksList) {
	                    if (mr.getId() == att.getId()) {
	                        m = mr;
	                        break;
	                    }
	                }

	                if (m != null) {
	                    System.out.println("Marks %           : " + m.calculatePercentage());
	                    System.out.println("Marks Status      : " + m.getMarksStatus());
	                    System.out.println("Analysis          : " + analyzer.analyze(att, m));
	                }

	            } else {
	                System.out.println("Marks             : NOT DISPLAYED");
	                System.out.println("Analysis          : Attendance not eligible for exam");
	            }

	            System.out.println("-----------------------------------------");
	        }

	        System.out.println("Program execution completed.");
	    }


}

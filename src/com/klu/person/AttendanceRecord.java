package com.klu.person;


	public class AttendanceRecord extends Person {

	    private int attendedClasses;
	    private int totalClasses;

	    public AttendanceRecord(int id, String name, int attendedClasses, int totalClasses) {

	        super(id, name);

	        if (id <= 0) {
	            throw new IllegalArgumentException("ID must be greater than 0");
	        }

	        if (name == null || name.trim().isEmpty()) {
	            throw new IllegalArgumentException("Name cannot be empty");
	        }

	        if (attendedClasses < 0 || totalClasses <= 0) {
	            throw new IllegalArgumentException("Class values must be valid numbers");
	        }

	        if (attendedClasses > totalClasses) {
	            throw new IllegalArgumentException("Attended classes cannot exceed total classes");
	        }

	        this.attendedClasses = attendedClasses;
	        this.totalClasses = totalClasses;
	    }

	    // Getters and setters
	    public int getAttendedClasses() {
	        return attendedClasses;
	    }

	    public int getTotalClasses() {
	        return totalClasses;
	    }

	    // Calculate attendance percentage
	    public double CalculatePercentage() {
	        return (attendedClasses * 100.0) / totalClasses;
	    }

	    // Attendance status
	    public String getAttendanceStatus() {
	        double percent = CalculatePercentage();

	        if (percent >= 85) {
	            return "Eligible";
	        } else if (percent >= 75 && percent < 85) {
	            return "Condonation";
	        } else {
	            return "Detained";
	        }
	    }

	    // Exam eligibility logic
	    public boolean isEligibleForExam(boolean condonationPaid) {

	        double percent = CalculatePercentage();

	        if (percent >= 85) {
	            return true; // Fully eligible
	        }

	        if (percent >= 75 && percent < 85) {
	            return condonationPaid; // Eligible only if fine is paid
	        }

	        return false; // Detained
	    }

	    public void addExtraCurricularAttendance(int extraClasses) {

	        if (extraClasses <= 0) {
	            throw new IllegalArgumentException("Extra attendance must be positive");
	        }

	        
	        attendedClasses = Math.min(attendedClasses + extraClasses, totalClasses);
	    }
	}


package com.klu.person;



	public class MarksRecord extends Person {

		    
		    private String subject;
		    private double marksObtained;
		    private double maxMarks;

		    public MarksRecord(int id, String name, String subject, double marksObtained, double maxMarks) {
		        super(id, name);
		        
		        this.subject = subject;
		        this.marksObtained = marksObtained;
		        this.maxMarks = maxMarks;
		    }
		    

		    public String getSubject() {
				return subject;
			}


			public void setSubject(String subject) {
				this.subject = subject;
			}


			public double getMarksObtained() {
				return marksObtained;
			}


			public void setMarksObtained(double marksObtained) {
				this.marksObtained = marksObtained;
			}


			public double getMaxMarks() {
				return maxMarks;
			}


			public void setMaxMarks(double maxMarks) {
				this.maxMarks = maxMarks;
			}


			public double calculatePercentage() {
		        return (marksObtained * 100.0) / maxMarks;
		    }

			 public String getMarksStatus() {
			        if (marksObtained < 35) {
			            return "Fail";
			        } else {
			            return "Pass";
			        }
			    }
		    }


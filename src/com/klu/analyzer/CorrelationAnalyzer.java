package com.klu.analyzer;



import com.klu.person.*;


public class CorrelationAnalyzer implements Analyzer {

    public String analyze(AttendanceRecord att, MarksRecord m) {
        double attendancePercent = att.CalculatePercentage();
        double marksPercent = m.calculatePercentage();

        if (attendancePercent < 80 && marksPercent < 35) {
            return "Low attendance may be affecting marks.";
        } else if (attendancePercent >= 90 && marksPercent >= 80) {
            return "High attendance correlates with high marks.";
        } else {
            return "No strong correlation detected.";
        }
    }
}

package com.klu.files;



import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import com.klu.person.*;

public class Files {

    // ================= WRITE ATTENDANCE CSV =================
    public static void writeAttendanceCSV(ArrayList<AttendanceRecord> list) {

        try (FileWriter fw = new FileWriter("attendance.csv", false)) {

            fw.write("ID,Name,AttendedClasses,TotalClasses,AttendancePercentage,Status\n");

            for (AttendanceRecord a : list) {
                fw.write(
                    a.getId() + "," +
                    a.getName() + "," +
                    a.getAttendedClasses() + "," +
                    a.getTotalClasses() + "," +
                    a.CalculatePercentage() + "," +
                    a.getAttendanceStatus() + "\n"
                );
            }

            System.out.println("attendance.csv written successfully");
            System.out.println("----------------");

        } catch (IOException e) {
            System.out.println("Close attendance.csv before running program");
        }
    }

    // ================= WRITE MARKS CSV =================
    public static void writeMarksCSV(ArrayList<MarksRecord> list) {

        try (FileWriter fw = new FileWriter("marks.csv", false)) {

            fw.write("ID,Name,Subject,MarksObtained,MaxMarks,MarksPercentage,Status\n");

            for (MarksRecord m : list) {
                fw.write(
                    m.getId() + "," +
                    m.getName() + "," +
                    m.getSubject() + "," +
                    m.getMarksObtained() + "," +
                    m.getMaxMarks() + "," +
                    m.calculatePercentage() + "," +
                    m.getMarksStatus() + "\n"
                );
            }

            System.out.println("marks.csv written successfully");
            System.out.println("----------------");

        } catch (IOException e) {
            System.out.println("Close marks.csv before running program");
        }
    }

    // ================= READ ATTENDANCE CSV =================
    public static void readAttendanceCSV() {

        System.out.println("\n--- Reading attendance.csv ---");

        try (BufferedReader br = new BufferedReader(new FileReader("attendance.csv"))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                System.out.println("----------------");
            }

        } catch (IOException e) {
            System.out.println("attendance.csv not found");
        }
    }

    // ================= READ MARKS CSV =================
    public static void readMarksCSV() {

        System.out.println("\n--- Reading marks.csv ---");

        try (BufferedReader br = new BufferedReader(new FileReader("marks.csv"))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                System.out.println("----------------");
            }

        } catch (IOException e) {
            System.out.println("marks.csv not found");
        }
    }
}
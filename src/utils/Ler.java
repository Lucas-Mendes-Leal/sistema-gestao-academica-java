package utils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Ler {
    static Scanner sc = new Scanner(System.in);

    public static String lerString() {
        while (true) {
            try {
                return sc.nextLine();
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }
    public static double lerDouble() {
        while (true) {
            try {

                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    public static int lerInt() {
        while (true) {
            try {

                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    public static float lerFloat() {
        while (true) {
            try {
                return Float.parseFloat(sc.nextLine());
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    public static LocalTime lerHorario() {
        while (true) {
            try {
                return LocalTime.parse(sc.nextLine());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static LocalDate lerData(){
        while (true) {
            try {
                return LocalDate.parse(sc.nextLine());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

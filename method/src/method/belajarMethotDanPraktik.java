/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package method;
import java.util.Scanner;
/**
 *
 * @author DELL
 */
public class belajarMethotDanPraktik {
    
    public static double nilaiMhs(double tugas, double uts, double uas){
    double rataRata = (tugas + uts + uas) / 3;
    return rataRata;
    }
    
    public static void operasi(double a, double b) {
        double c;
        c = a + b;  
        System.out.println(a + "+" + b + "=" + c);
        c = a - b;  
        System.out.println(a + "-" + b + "=" + c);
        c = a * b;  
        System.out.println(a + "X" + b + "=" + c);
        c = a / b;  
        System.out.println(a + "/" + b + "=" + c);
        c = a % b;  
        System.out.println(a + "%" + b + "=" + c);
    
    }
    
    public static double gaji(double gajiAwal, double bonus) {
    double gajiAkhir = gajiAwal + bonus;
    
    if (gajiAkhir >= 5000000) {
        gajiAkhir = gajiAkhir * 95 / 100;
    } else  {
        gajiAkhir = gajiAkhir * 98 / 100; 
    }
    return gajiAkhir;
    }
    
    public static void luas(double angka1, double angka2) {
        double luasAkhir;
        luasAkhir = angka1 * angka2;
        System.out.println("Luas persegi adalah: " + luasAkhir);
        luasAkhir = 2 * (angka1 + angka2);
        System.out.println("keliling persegi adalah: " + luasAkhir);
    }
    
    public static void main(String[]args) {
        Scanner masuk = new Scanner(System.in);
        double a,b;
        
        System.out.println("angka pertama: ");
        a = masuk.nextDouble();
        System.out.println("angka kedua: ");
        b = masuk.nextDouble();
        
        System.out.print("gaji akhir adalah :");
        System.out.println(gaji(a, b));
        
    }
}

package com.contest;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        Computer computer = new Computer();
        input(scanner,computer);
        computer.displayInfo();
        System.out.println("Nhap so luong may tinh");
        int n = scanner.nextInt();
        ArrayList<Computer> computers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            input(scanner, computer);
            computers.add(computer);
        }
        for (Computer item : computers) {
            item.displayInfo();
        }
        scanner.close();
    }
    private static  void input(Scanner scanner, Computer computer){
        System.out.println("Nhap ID may tinh: ");
        computer.setId(scanner.nextInt());
        System.out.println("Nhap nha san xuat: ");
        scanner.nextLine();
        computer.setManufacturer(scanner.nextLine());
        System.out.println("Nhap nam san xuat may tinh: ");
        computer.setYear(scanner.nextInt());
        System.out.println("Nhap gia may tinh: ");
        computer.setPrice(scanner.nextDouble());
        System.out.println("Luu y du lieu nhap sai se khong lam thay doi du lieu default!");
    }
}
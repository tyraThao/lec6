package baitaplec6;

import java.util.Scanner;
import java.util.Arrays;

public class baitap1 {

    public static void xuatMang(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void daoNguocMang(int[] a) {
        int left = 0, right = a.length - 1;
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

    public static void hienThiSoChan(int[] a) {
        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static int tongChiaHetCho3Va5(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void sapXepTangDan(int[] a) {
        Arrays.sort(a);
    }

    public static void sapXepGiamDan(int[] a) {
        Arrays.sort(a);
        for (int i = 0; i < a.length / 2; i++) {
            int temp = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số phần tử: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }
        System.out.println("Mang vua nhap:");
        xuatMang(a);
        daoNguocMang(a);
        System.out.println("Mang sau khi đao nguoc: ");
        xuatMang(a);

        hienThiSoChan(a);
        System.out.println("mang so chan: ");
        xuatMang(a);
        tongChiaHetCho3Va5(a);
        System.out.println("mang tong chia het cho 3 va 5");
        xuatMang(a);
        sapXepTangDan(a);
        System.out.println("mang sap xep tang dan: ");
        xuatMang(a);
        sapXepGiamDan(a);
        System.out.println("mang sap xep giam dan: ");
        xuatMang(a);

    }
}

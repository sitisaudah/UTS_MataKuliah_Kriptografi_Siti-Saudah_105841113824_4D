package IntegrityChecker;

import java.io.*;
import java.security.MessageDigest;
import java.util.Scanner;

public class IntegrityChecker {

    // Method untuk membuat hash
    public static String generateHash(String filePath, String algorithm) {

        try {

            FileInputStream fis = new FileInputStream(filePath);

            MessageDigest md = MessageDigest.getInstance(algorithm);

            byte[] buffer = new byte[1024];

            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {

                md.update(buffer, 0, bytesRead);
            }

            fis.close();

            byte[] hashBytes = md.digest();

            StringBuilder sb = new StringBuilder();

            for (byte b : hashBytes) {

                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (Exception e) {

            return "Error : " + e.getMessage();
        }
    }

    // Method menyimpan hash
    public static void saveHash(String md5, String sha256) {

        try {

            FileWriter writer = new FileWriter("hash_database.txt");

            writer.write(md5 + "\n");
            writer.write(sha256);

            writer.close();

        } catch (Exception e) {

            System.out.println("Gagal menyimpan hash");
        }
    }

    // Method membaca hash tersimpan
    public static String[] readHash() {

        String[] hashes = new String[2];

        try {

            BufferedReader reader = new BufferedReader(
                    new FileReader("hash_database.txt"));

            hashes[0] = reader.readLine();
            hashes[1] = reader.readLine();

            reader.close();

        } catch (Exception e) {

            System.out.println("Gagal membaca database hash");
        }

        return hashes;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== APLIKASI CEK INTEGRITAS FILE =====");
            System.out.println("1. Generate Hash File");
            System.out.println("2. Check Integritas File");
            System.out.println("3. Exit");
            System.out.print("Pilih menu : ");

            int pilihan = input.nextInt();
            input.nextLine();

            // ===============================
            // MENU 1
            // ===============================

            if (pilihan == 1) {

                System.out.print("Masukkan path file : ");

                String filePath = input.nextLine();

                String md5 = generateHash(filePath, "MD5");

                String sha256 = generateHash(filePath, "SHA-256");

                System.out.println("\n===== HASH FILE =====");
                System.out.println("MD5      : " + md5);
                System.out.println("SHA-256  : " + sha256);

                saveHash(md5, sha256);

                System.out.println("\nHash berhasil disimpan!");

            }

            // MENU 2

            else if (pilihan == 2) {

                System.out.print("Masukkan path file : ");

                String filePath = input.nextLine();

                String currentMD5 = generateHash(filePath, "MD5");

                String currentSHA = generateHash(filePath, "SHA-256");

                String[] oldHash = readHash();

                System.out.println("\n===== HASH SEKARANG =====");
                System.out.println("MD5      : " + currentMD5);
                System.out.println("SHA-256  : " + currentSHA);

                System.out.println("\n===== HASIL PENGECEKAN =====");

                if (currentMD5.equals(oldHash[0])) {

                    System.out.println("MD5      : File masih asli");

                } else {

                    System.out.println("MD5      : File telah dimodifikasi");
                }

                if (currentSHA.equals(oldHash[1])) {

                    System.out.println("SHA-256  : File masih asli");

                } else {

                    System.out.println("SHA-256  : File telah dimodifikasi");
                }
            }

            // MENU 3

            else if (pilihan == 3) {

                System.out.println("Program selesai");
                break;
            }

            else {

                System.out.println("Menu tidak tersedia");
            }
        }

        input.close();
    }
}

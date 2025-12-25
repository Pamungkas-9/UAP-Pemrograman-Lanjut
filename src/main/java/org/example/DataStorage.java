package org.example;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class DataStorage {
    private static final String FILE_NAME = "database_listrik.txt";

    public static void simpanData(ArrayList<Pelanggan> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Pelanggan p : list) {
                bw.write(p.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error simpan file: " + e.getMessage());
        }
    }

    public static ArrayList<Pelanggan> muatData() {
        ArrayList<Pelanggan> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length >= 6) {
                    list.add(new Pelanggan(d[0], d[1], d[2],
                            Integer.parseInt(d[3]), LocalDate.parse(d[5])));
                }
            }
        } catch (Exception e) {
            System.err.println("Error muat data: " + e.getMessage());
        }
        return list;
    }
}

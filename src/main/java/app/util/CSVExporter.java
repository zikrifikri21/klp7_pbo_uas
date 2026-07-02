package app.util;

import app.model.Absensi;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter {
    public static void exportToCSV(List<Absensi> data, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("Tanggal,Jam,NIM,Nama,Status,Keterangan\n");
            for (Absensi a : data) {
                writer.append(String.format("%s,%s,%s,%s,%s,%s\n",
                        a.getTanggal(), a.getJam(), a.getNim(), a.getNama(), a.getStatus(), a.getKeterangan()));
            }
        }
    }
}

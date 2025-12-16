package com.klu.rro.io;

import java.io.*;
import com.klu.rro.model.*;

public class ChartWriter {

    public void writeChart(Coach c, String filePath) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));

        bw.write("===== RESERVATION CHART =====\n\n");

        for (Berth b : c.getBerths()) {
            bw.write(b.getBerthId() + " (" + b.getType() + ") : ");
            if (b.getOccupant() == null)
                bw.write("EMPTY\n");
            else
                bw.write(b.getOccupant().toString() + "\n");
        }

        bw.close();
    }
}
package PracticeProject;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

class Stock{
    String sessionDate;
    double openPrice;
    double closePrice;
    double lowPrice;
    double highPrice;
    double volume;

    public Stock(String sessionDate, double openPrice, double closePrice, double lowPrice, double highPrice, double volume) {
        this.sessionDate = sessionDate;
        this.openPrice = openPrice;
        this.closePrice = closePrice;
        this.lowPrice = lowPrice;
        this.highPrice = highPrice;
        this.volume = volume;
    }

    public String getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(String sessionDate) {
        this.sessionDate = sessionDate;
    }

    public double getOpenPrice() {
        return openPrice;
    }

    public void setOpenPrice(double openPrice) {
        this.openPrice = openPrice;
    }

    public double getClosePrice() {
        return closePrice;
    }

    public void setClosePrice(double closePrice) {
        this.closePrice = closePrice;
    }

    public double getLowPrice() {
        return lowPrice;
    }

    public void setLowPrice(double lowPrice) {
        this.lowPrice = lowPrice;
    }

    public double getHighPrice() {
        return highPrice;
    }

    public void setHighPrice(double highPrice) {
        this.highPrice = highPrice;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

public class StockPricePrediction {
    public static void main(String[] args) throws IOException {
        String line = "";
        String csvDelimiter = ",";
        String[][] data = new String[8000][8000]; //assuming maximum size of csv file is 10x10
        int row = 0;

        String file1 = "06032023";
        String file2 = "03032023";
        String csvFileStart = "C:/Users/mali94/BSE_Files/BSE_EQ_BHAVCOPY_";
        String csvFileEnd = ".csv";

        int k = 2;
        while(k>0) {
            String csvFile;
            String rf;
            if(k == 2)
                rf = file1;
            else
                rf = file2;

            csvFile = csvFileStart + rf + csvFileEnd;
            row = 0;
            try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
                while ((line = br.readLine()) != null) {
                    String[] values = line.split(csvDelimiter);
                    for (int col = 0; col < values.length; col++) {
                        //System.out.println(values[col]);
                        data[row][col] = values[col];
                    }
                    row++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Print the 2D array on the console
            HashMap<Integer, Stock> entityMap = new HashMap<>();
            int key = 0;
            //String[] arr = {"FinInstrmId", "OpnPric", "HghPric", "LwPric", "ClsPric", "TtlTradgVol"};
            for (int i = 1; i < row; i++) {
                key = Integer.parseInt(data[i][2]);
                Stock stock = new Stock(rf,Double.parseDouble(data[i][5]), Double.parseDouble(data[i][8]), Double.parseDouble(data[i][7]), Double.parseDouble(data[i][6]), Double.parseDouble(data[i][11]));

                entityMap.put(key, stock);
                if (i > 5)
                    break;
            }
            for (Map.Entry<Integer, Stock> entry : entityMap.entrySet()) {
                System.out.println(entry.getKey() + " : " +
                        "Session Date = " + entry.getValue().getSessionDate() +
                        ", Open Price = " + entry.getValue().getOpenPrice() +
                        ", Close Price = " + entry.getValue().getClosePrice() +
                        ", High Price = " + entry.getValue().getHighPrice() +
                        ", Low Price = " + entry.getValue().getLowPrice() +
                        ", Volume = " + entry.getValue().getVolume());
            }
            System.out.println("");
            entityMap.clear();
            k--;
        }
    }
}


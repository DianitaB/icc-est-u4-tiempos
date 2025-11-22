package models;

import java.text.DecimalFormat;

public class Results{
    private int sampleSize;
    private String funtionName;
    private double timeResult;

    public Results(int sampleSize, String funtionName, double timeResult) {
        this.sampleSize = sampleSize;
        this.funtionName = funtionName;
        this.timeResult = timeResult;
    }

    public int getSampleSize() {
        return sampleSize;
    }

    public void setSampleSize(int sampleSize) {
        this.sampleSize = sampleSize;
    }

    public String getFuntionName() {
        return funtionName;
    }

    public void setFuntionName(String funtionName) {
        this.funtionName = funtionName;
    }

    public void setTimeResult(int timeResult) {
        this.timeResult = timeResult;
    }

    @Override
    public String toString() {
   DecimalFormat df = new DecimalFormat("#.##########");

        return "La función " + funtionName + " ejecutada " + sampleSize + 
               " veces, tuvo un duracion de " + df.format(timeResult) + " segundos";
    }    

    public double getTimeResult() {
        return timeResult;
    }

}

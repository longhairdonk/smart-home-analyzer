package com.smarthome.model;
public class Appliance {
    private String name;
    private double ratedPower;
    private double standbyPower;
    private double hoursPerDay;
    private double dutyCycle;

    public Appliance(String name, double ratedPower, double standbyPower, double hoursPerDay, double dutyCycle) {
        this.name = name;
        this.ratedPower = ratedPower;
        this.standbyPower = standbyPower;
        this.hoursPerDay = hoursPerDay;
        this.dutyCycle = dutyCycle;
    }

    // JavaFX 的 TableView 需要标准的 getter 和 setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getRatedPower() { return ratedPower; }
    public void setRatedPower(double ratedPower) { this.ratedPower = ratedPower; }

    public double getStandbyPower() { return standbyPower; }
    public void setStandbyPower(double standbyPower) { this.standbyPower = standbyPower; }

    public double getHoursPerDay() { return hoursPerDay; }
    public void setHoursPerDay(double hoursPerDay) { this.hoursPerDay = hoursPerDay; }

    public double getDutyCycle() { return dutyCycle; }
    public void setDutyCycle(double dutyCycle) { this.dutyCycle = dutyCycle; }
        // 将一行 CSV 文本解析为 Appliance 对象
    public static Appliance fromCsvLine(String line) {
        String[] parts = line.split(",");
        if (parts.length >= 4) {
            return new Appliance(
                parts[0].trim(),
                Double.parseDouble(parts[1].trim()),
                Double.parseDouble(parts[2].trim()),
                Double.parseDouble(parts[3].trim()),
                1.0 // dutyCycle 默认给 1.0
            );
        }
        return null;
    }
}


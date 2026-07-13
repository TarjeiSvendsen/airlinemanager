package no.kvok.airlinemanagementsim.world.airport.runways;

import java.io.Serializable;

public class Runway implements Serializable {

    private double length;
    private double width;
    private String surface;
    private boolean lighted;
    private boolean closed;

    private String leIdent;
    private double leLatitude;
    private double leLongitude;
    /**
     * In feet!
     */
    private double leElevation;
    private double leHeading;

    private String heIdent;
    private double heLatitude;
    private double heLongitude;
    /**
     * In feet!
     */
    private double heElevation;
    private double heHeading;



    public Runway(RunwayDTO dto){
        this.length = dto.length;
        this.width = dto.width;
        this.surface = dto.surface;
        this.lighted = dto.lighted;
        this.closed = dto.closed;
        this.leIdent = dto.leIdent;
        this.leLatitude = dto.leLatitude;
        this.leLongitude = dto.leLongitude;
        this.leElevation = dto.leElevation;
        this.leHeading = dto.leHeading;
        this.heIdent = dto.heIdent;
        this.heLatitude = dto.heLatitude;
        this.heLongitude = dto.heLongitude;
        this.heElevation = dto.heElevation;
        this.heHeading = dto.heHeading;
    }

    public Runway(){

    }

    public Runway(double length, double width, String surface, boolean lighted, boolean closed, String leIdent, double leLatitude, double leLongitude, double leElevation, double leHeading, String heIdent, double heLatitude, double heLongitude, double heElevation, double heHeading) {
        this.length = length;
        this.width = width;
        this.surface = surface;
        this.lighted = lighted;
        this.closed = closed;
        this.leIdent = leIdent;
        this.leLatitude = leLatitude;
        this.leLongitude = leLongitude;
        this.leElevation = leElevation;
        this.leHeading = leHeading;
        this.heIdent = heIdent;
        this.heLatitude = heLatitude;
        this.heLongitude = heLongitude;
        this.heElevation = heElevation;
        this.heHeading = heHeading;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public String getSurface() {
        return surface;
    }

    public void setSurface(String surface) {
        this.surface = surface;
    }

    public boolean isLighted() {
        return lighted;
    }

    public void setLighted(boolean lighted) {
        this.lighted = lighted;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public String getLeIdent() {
        return leIdent;
    }

    public void setLeIdent(String leIdent) {
        this.leIdent = leIdent;
    }

    public double getLeLatitude() {
        return leLatitude;
    }

    public void setLeLatitude(double leLatitude) {
        this.leLatitude = leLatitude;
    }

    public double getLeLongitude() {
        return leLongitude;
    }

    public void setLeLongitude(double leLongitude) {
        this.leLongitude = leLongitude;
    }

    public double getLeElevation() {
        return leElevation;
    }

    public void setLeElevation(double leElevation) {
        this.leElevation = leElevation;
    }

    public double getLeHeading() {
        return leHeading;
    }

    public void setLeHeading(double leHeading) {
        this.leHeading = leHeading;
    }

    public String getHeIdent() {
        return heIdent;
    }

    public void setHeIdent(String heIdent) {
        this.heIdent = heIdent;
    }

    public double getHeLatitude() {
        return heLatitude;
    }

    public void setHeLatitude(double heLatitude) {
        this.heLatitude = heLatitude;
    }

    public double getHeLongitude() {
        return heLongitude;
    }

    public void setHeLongitude(double heLongitude) {
        this.heLongitude = heLongitude;
    }

    public double getHeElevation() {
        return heElevation;
    }

    public void setHeElevation(double heElevation) {
        this.heElevation = heElevation;
    }

    public double getHeHeading() {
        return heHeading;
    }

    public void setHeHeading(double heHeading) {
        this.heHeading = heHeading;
    }
}

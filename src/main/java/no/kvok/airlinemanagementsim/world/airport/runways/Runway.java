package no.kvok.airlinemanagementsim.world.airport.runways;

public class Runway {

    public double length;
    public double width;
    public String surface;
    public boolean lighted;
    public boolean closed;

    public String leIdent;
    public double leLatitude;
    public double leLongitude;
    /**
     * In feet!
     */
    public double leElevation;
    public double leHeading;

    public String heIdent;
    public double heLatitude;
    public double heLongitude;
    /**
     * In feet!
     */
    public double heElevation;
    public double heHeading;



    public Runway(RunwayDTO dto){
        this.length = dto.length;
        this.width = dto.width;
        this.surface = dto.surface;
        this.lighted = dto.lighted != 0;
        this.closed = dto.closed != 0;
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

}

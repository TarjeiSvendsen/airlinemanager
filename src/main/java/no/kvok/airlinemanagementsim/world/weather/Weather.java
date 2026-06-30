package no.kvok.airlinemanagementsim.world.weather;


public class Weather {

    private double temperature;
    private double  windSpeed;
    private int windDirection;
    private double visibility;


    public Weather(double temperature, double windSpeed, int windDirection, double visibility) {
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.windDirection = windDirection;
        this.visibility = visibility;
    }

    public Weather(Builder builder){
        this.temperature = builder.temperature;
        this.windSpeed = builder.windSpeed;
        this.windDirection = builder.windDirection;
        this.visibility = builder.visibility;
    }

    public static class Builder{

        private double temperature;
        private double  windSpeed;
        private int windDirection;
        private double visibility;


        public Builder temperature(double temperature){
            this.temperature = temperature;
            return this;
        }

        public Builder windSpeed(double windSpeed){
            this.windSpeed = windSpeed;
            return this;
        }

        public Builder windDirection(int windDirection){
            this.windDirection = windDirection;
            return this;
        }

        public Builder visibility(double visibility){
            this.visibility = visibility;
            return this;
        }

        public Weather build(){
            return new Weather(this);
        }

    }

}

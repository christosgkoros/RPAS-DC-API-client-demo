package io.swagger.model;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Gasmeasurement  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of the measures (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of the measures (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long precisionTimestamp = null;

  @ApiModelProperty(example = "38.123455", required = true, value = "Latitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Latitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float sensorLatitude = null;

  @ApiModelProperty(example = "-7.123456", required = true, value = "Longitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) ")
 /**
   * Longitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
  **/
  private Float sensorLongitude = null;

  @ApiModelProperty(example = "640.0", required = true, value = "Meters over ground of the sensor (with max 1 digits for precision, ground based on WGS84 ellipsoid) ")
 /**
   * Meters over ground of the sensor (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
  **/
  private Float sensorAltitude = null;

  @ApiModelProperty(example = "1120.21", required = true, value = "CO2 concentration in ppm [0, 5000]; two digits behind comma ")
 /**
   * CO2 concentration in ppm [0, 5000]; two digits behind comma 
  **/
  private BigDecimal co2 = null;

  @ApiModelProperty(example = "3.91", required = true, value = "SO2 concentration in ppm [0, 5]; two digits behind comma ")
 /**
   * SO2 concentration in ppm [0, 5]; two digits behind comma 
  **/
  private BigDecimal so2 = null;

  @ApiModelProperty(example = "2.31", required = true, value = "NO2 concentration in ppm [0, 5]; two digits behind comma ")
 /**
   * NO2 concentration in ppm [0, 5]; two digits behind comma 
  **/
  private BigDecimal no2 = null;

  @ApiModelProperty(example = "39.41", required = true, value = "NO concentration in ppm [0, 50]; two digits behind comma ")
 /**
   * NO concentration in ppm [0, 50]; two digits behind comma 
  **/
  private BigDecimal NO = null;

  @ApiModelProperty(example = "14.41", value = "Atmospheric temperature in degree celcius [0, 30]; two digits behind comma ")
 /**
   * Atmospheric temperature in degree celcius [0, 30]; two digits behind comma 
  **/
  private BigDecimal temperature = null;

  @ApiModelProperty(example = "1013", value = "Barometric pressure in hecto-Pascals [920, 1050] ")
 /**
   * Barometric pressure in hecto-Pascals [920, 1050] 
  **/
  private Integer pressure = null;

  @ApiModelProperty(example = "56.22", value = "Atmospheric relative humidity in % [0, 100]; two digits behind comma ")
 /**
   * Atmospheric relative humidity in % [0, 100]; two digits behind comma 
  **/
  private BigDecimal relativeHumidity = null;
 /**
   * Timestamp of the measures (microsec since 1970-01-01, as in STANAG 4609) 
   * @return precisionTimestamp
  **/
  @JsonProperty("precision_timestamp")
  public Long getPrecisionTimestamp() {
    return precisionTimestamp;
  }

  public void setPrecisionTimestamp(Long precisionTimestamp) {
    this.precisionTimestamp = precisionTimestamp;
  }

  public Gasmeasurement precisionTimestamp(Long precisionTimestamp) {
    this.precisionTimestamp = precisionTimestamp;
    return this;
  }

 /**
   * Latitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return sensorLatitude
  **/
  @JsonProperty("sensor_latitude")
  public Float getSensorLatitude() {
    return sensorLatitude;
  }

  public void setSensorLatitude(Float sensorLatitude) {
    this.sensorLatitude = sensorLatitude;
  }

  public Gasmeasurement sensorLatitude(Float sensorLatitude) {
    this.sensorLatitude = sensorLatitude;
    return this;
  }

 /**
   * Longitude of the sensor (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) 
   * @return sensorLongitude
  **/
  @JsonProperty("sensor_longitude")
  public Float getSensorLongitude() {
    return sensorLongitude;
  }

  public void setSensorLongitude(Float sensorLongitude) {
    this.sensorLongitude = sensorLongitude;
  }

  public Gasmeasurement sensorLongitude(Float sensorLongitude) {
    this.sensorLongitude = sensorLongitude;
    return this;
  }

 /**
   * Meters over ground of the sensor (with max 1 digits for precision, ground based on WGS84 ellipsoid) 
   * @return sensorAltitude
  **/
  @JsonProperty("sensor_altitude")
  public Float getSensorAltitude() {
    return sensorAltitude;
  }

  public void setSensorAltitude(Float sensorAltitude) {
    this.sensorAltitude = sensorAltitude;
  }

  public Gasmeasurement sensorAltitude(Float sensorAltitude) {
    this.sensorAltitude = sensorAltitude;
    return this;
  }

 /**
   * CO2 concentration in ppm [0, 5000]; two digits behind comma 
   * @return co2
  **/
  @JsonProperty("CO2")
  public BigDecimal getCo2() {
    return co2;
  }

  public void setCo2(BigDecimal co2) {
    this.co2 = co2;
  }

  public Gasmeasurement co2(BigDecimal co2) {
    this.co2 = co2;
    return this;
  }

 /**
   * SO2 concentration in ppm [0, 5]; two digits behind comma 
   * @return so2
  **/
  @JsonProperty("SO2")
  public BigDecimal getSo2() {
    return so2;
  }

  public void setSo2(BigDecimal so2) {
    this.so2 = so2;
  }

  public Gasmeasurement so2(BigDecimal so2) {
    this.so2 = so2;
    return this;
  }

 /**
   * NO2 concentration in ppm [0, 5]; two digits behind comma 
   * @return no2
  **/
  @JsonProperty("NO2")
  public BigDecimal getNo2() {
    return no2;
  }

  public void setNo2(BigDecimal no2) {
    this.no2 = no2;
  }

  public Gasmeasurement no2(BigDecimal no2) {
    this.no2 = no2;
    return this;
  }

 /**
   * NO concentration in ppm [0, 50]; two digits behind comma 
   * @return NO
  **/
  @JsonProperty("NO")
  public BigDecimal getNO() {
    return NO;
  }

  public void setNO(BigDecimal NO) {
    this.NO = NO;
  }

  public Gasmeasurement NO(BigDecimal NO) {
    this.NO = NO;
    return this;
  }

 /**
   * Atmospheric temperature in degree celcius [0, 30]; two digits behind comma 
   * @return temperature
  **/
  @JsonProperty("temperature")
  public BigDecimal getTemperature() {
    return temperature;
  }

  public void setTemperature(BigDecimal temperature) {
    this.temperature = temperature;
  }

  public Gasmeasurement temperature(BigDecimal temperature) {
    this.temperature = temperature;
    return this;
  }

 /**
   * Barometric pressure in hecto-Pascals [920, 1050] 
   * minimum: 920
   * maximum: 1050
   * @return pressure
  **/
  @JsonProperty("pressure")
  public Integer getPressure() {
    return pressure;
  }

  public void setPressure(Integer pressure) {
    this.pressure = pressure;
  }

  public Gasmeasurement pressure(Integer pressure) {
    this.pressure = pressure;
    return this;
  }

 /**
   * Atmospheric relative humidity in % [0, 100]; two digits behind comma 
   * @return relativeHumidity
  **/
  @JsonProperty("relative_humidity")
  public BigDecimal getRelativeHumidity() {
    return relativeHumidity;
  }

  public void setRelativeHumidity(BigDecimal relativeHumidity) {
    this.relativeHumidity = relativeHumidity;
  }

  public Gasmeasurement relativeHumidity(BigDecimal relativeHumidity) {
    this.relativeHumidity = relativeHumidity;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Gasmeasurement {\n");
    
    sb.append("    precisionTimestamp: ").append(toIndentedString(precisionTimestamp)).append("\n");
    sb.append("    sensorLatitude: ").append(toIndentedString(sensorLatitude)).append("\n");
    sb.append("    sensorLongitude: ").append(toIndentedString(sensorLongitude)).append("\n");
    sb.append("    sensorAltitude: ").append(toIndentedString(sensorAltitude)).append("\n");
    sb.append("    co2: ").append(toIndentedString(co2)).append("\n");
    sb.append("    so2: ").append(toIndentedString(so2)).append("\n");
    sb.append("    no2: ").append(toIndentedString(no2)).append("\n");
    sb.append("    NO: ").append(toIndentedString(NO)).append("\n");
    sb.append("    temperature: ").append(toIndentedString(temperature)).append("\n");
    sb.append("    pressure: ").append(toIndentedString(pressure)).append("\n");
    sb.append("    relativeHumidity: ").append(toIndentedString(relativeHumidity)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private static String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}


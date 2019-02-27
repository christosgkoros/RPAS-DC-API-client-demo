package io.swagger.model;

import io.swagger.model.ShipEmissionsReportGasMeasurements;
import io.swagger.model.ShipEmissionsReportVesselInformation;

import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ShipEmissionsReport  {
  
  @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of the observation/measurement (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Timestamp of the observation/measurement (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long dateTimeOfObs = null;

  @ApiModelProperty(required = true, value = "")
  private ShipEmissionsReportVesselInformation vesselInformation = null;

  @ApiModelProperty(required = true, value = "Geographical latitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the vessel observation ")
 /**
   * Geographical latitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the vessel observation 
  **/
  private Float observationLatitude = null;

  @ApiModelProperty(required = true, value = "Geographical longitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the  vessel observation ")
 /**
   * Geographical longitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the  vessel observation 
  **/
  private Float observationLongitude = null;

  @ApiModelProperty(required = true, value = "Set to true if vessel position is in SECA ")
 /**
   * Set to true if vessel position is in SECA 
  **/
  private Boolean positionInSeca = null;

  @ApiModelProperty(required = true, value = "Set to true if vessel position is in port area ")
 /**
   * Set to true if vessel position is in port area 
  **/
  private Boolean positionInPort = null;

  @ApiModelProperty(example = "3", value = "Number of measurements taken during one vessel observation ")
 /**
   * Number of measurements taken during one vessel observation 
  **/
  private Integer numberOfMeasurements = null;

  @ApiModelProperty(example = "0.12", required = true, value = "Derived Sulphur percentage in the fuel; Percentage, three digits behind comma ")
 /**
   * Derived Sulphur percentage in the fuel; Percentage, three digits behind comma 
  **/
  private Float sulphurPercentage = null;

  @ApiModelProperty(example = "0.2", value = "Sulphur measurement uncertainty expressed as a sulphur percentage value +/- at 1 x RSD; Percentage, three digits behind comma ")
 /**
   * Sulphur measurement uncertainty expressed as a sulphur percentage value +/- at 1 x RSD; Percentage, three digits behind comma 
  **/
  private Float sulphurMeasurementUncertainty = null;

  @ApiModelProperty(example = "2.34", value = "Derived NOx emission value; g/kWh, three digits behind comma ")
 /**
   * Derived NOx emission value; g/kWh, three digits behind comma 
  **/
  private Float noxEmission = null;

  @ApiModelProperty(example = "0.2", value = "The NOx measurement uncertainty expressed as g/kWh +/- at 1 x RSD; value, three digits behind comma. ")
 /**
   * The NOx measurement uncertainty expressed as g/kWh +/- at 1 x RSD; value, three digits behind comma. 
  **/
  private Float noxMeasurementUncertainty = null;

  @ApiModelProperty(example = "9.36", value = "Quality score of the measurement ranging from 0-10 where 10 expresses a measurement that satisfies all sensor quality criteria in terms of gas concentration levels and sensor exposure time in plume; Value, two digits behind comma ")
 /**
   * Quality score of the measurement ranging from 0-10 where 10 expresses a measurement that satisfies all sensor quality criteria in terms of gas concentration levels and sensor exposure time in plume; Value, two digits behind comma 
  **/
  private Float qualityScore = null;

  @ApiModelProperty(value = "")
  private ShipEmissionsReportGasMeasurements gasMeasurements = null;

  @ApiModelProperty(value = "Visual observations, or any other comment related to the emissions report. ")
 /**
   * Visual observations, or any other comment related to the emissions report. 
  **/
  private String comment = null;
 /**
   * Timestamp of the observation/measurement (microsec since 1970-01-01, as in STANAG 4609) 
   * @return dateTimeOfObs
  **/
  @JsonProperty("date_time_of_obs")
  public Long getDateTimeOfObs() {
    return dateTimeOfObs;
  }

  public void setDateTimeOfObs(Long dateTimeOfObs) {
    this.dateTimeOfObs = dateTimeOfObs;
  }

  public ShipEmissionsReport dateTimeOfObs(Long dateTimeOfObs) {
    this.dateTimeOfObs = dateTimeOfObs;
    return this;
  }

 /**
   * Get vesselInformation
   * @return vesselInformation
  **/
  @JsonProperty("vessel_information")
  public ShipEmissionsReportVesselInformation getVesselInformation() {
    return vesselInformation;
  }

  public void setVesselInformation(ShipEmissionsReportVesselInformation vesselInformation) {
    this.vesselInformation = vesselInformation;
  }

  public ShipEmissionsReport vesselInformation(ShipEmissionsReportVesselInformation vesselInformation) {
    this.vesselInformation = vesselInformation;
    return this;
  }

 /**
   * Geographical latitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the vessel observation 
   * @return observationLatitude
  **/
  @JsonProperty("observation_latitude")
  public Float getObservationLatitude() {
    return observationLatitude;
  }

  public void setObservationLatitude(Float observationLatitude) {
    this.observationLatitude = observationLatitude;
  }

  public ShipEmissionsReport observationLatitude(Float observationLatitude) {
    this.observationLatitude = observationLatitude;
    return this;
  }

 /**
   * Geographical longitude (with 6 digits for precision on WGS84 ellipsoid, as described in RFC-7946) of position of ship during the  vessel observation 
   * @return observationLongitude
  **/
  @JsonProperty("observation_longitude")
  public Float getObservationLongitude() {
    return observationLongitude;
  }

  public void setObservationLongitude(Float observationLongitude) {
    this.observationLongitude = observationLongitude;
  }

  public ShipEmissionsReport observationLongitude(Float observationLongitude) {
    this.observationLongitude = observationLongitude;
    return this;
  }

 /**
   * Set to true if vessel position is in SECA 
   * @return positionInSeca
  **/
  @JsonProperty("position_in_seca")
  public Boolean isPositionInSeca() {
    return positionInSeca;
  }

  public void setPositionInSeca(Boolean positionInSeca) {
    this.positionInSeca = positionInSeca;
  }

  public ShipEmissionsReport positionInSeca(Boolean positionInSeca) {
    this.positionInSeca = positionInSeca;
    return this;
  }

 /**
   * Set to true if vessel position is in port area 
   * @return positionInPort
  **/
  @JsonProperty("position_in_port")
  public Boolean isPositionInPort() {
    return positionInPort;
  }

  public void setPositionInPort(Boolean positionInPort) {
    this.positionInPort = positionInPort;
  }

  public ShipEmissionsReport positionInPort(Boolean positionInPort) {
    this.positionInPort = positionInPort;
    return this;
  }

 /**
   * Number of measurements taken during one vessel observation 
   * minimum: 0
   * @return numberOfMeasurements
  **/
  @JsonProperty("number_of_measurements")
  public Integer getNumberOfMeasurements() {
    return numberOfMeasurements;
  }

  public void setNumberOfMeasurements(Integer numberOfMeasurements) {
    this.numberOfMeasurements = numberOfMeasurements;
  }

  public ShipEmissionsReport numberOfMeasurements(Integer numberOfMeasurements) {
    this.numberOfMeasurements = numberOfMeasurements;
    return this;
  }

 /**
   * Derived Sulphur percentage in the fuel; Percentage, three digits behind comma 
   * @return sulphurPercentage
  **/
  @JsonProperty("sulphur_percentage")
  public Float getSulphurPercentage() {
    return sulphurPercentage;
  }

  public void setSulphurPercentage(Float sulphurPercentage) {
    this.sulphurPercentage = sulphurPercentage;
  }

  public ShipEmissionsReport sulphurPercentage(Float sulphurPercentage) {
    this.sulphurPercentage = sulphurPercentage;
    return this;
  }

 /**
   * Sulphur measurement uncertainty expressed as a sulphur percentage value +/- at 1 x RSD; Percentage, three digits behind comma 
   * @return sulphurMeasurementUncertainty
  **/
  @JsonProperty("sulphur_measurement_uncertainty")
  public Float getSulphurMeasurementUncertainty() {
    return sulphurMeasurementUncertainty;
  }

  public void setSulphurMeasurementUncertainty(Float sulphurMeasurementUncertainty) {
    this.sulphurMeasurementUncertainty = sulphurMeasurementUncertainty;
  }

  public ShipEmissionsReport sulphurMeasurementUncertainty(Float sulphurMeasurementUncertainty) {
    this.sulphurMeasurementUncertainty = sulphurMeasurementUncertainty;
    return this;
  }

 /**
   * Derived NOx emission value; g/kWh, three digits behind comma 
   * @return noxEmission
  **/
  @JsonProperty("nox_emission")
  public Float getNoxEmission() {
    return noxEmission;
  }

  public void setNoxEmission(Float noxEmission) {
    this.noxEmission = noxEmission;
  }

  public ShipEmissionsReport noxEmission(Float noxEmission) {
    this.noxEmission = noxEmission;
    return this;
  }

 /**
   * The NOx measurement uncertainty expressed as g/kWh +/- at 1 x RSD; value, three digits behind comma. 
   * @return noxMeasurementUncertainty
  **/
  @JsonProperty("nox_measurement_uncertainty")
  public Float getNoxMeasurementUncertainty() {
    return noxMeasurementUncertainty;
  }

  public void setNoxMeasurementUncertainty(Float noxMeasurementUncertainty) {
    this.noxMeasurementUncertainty = noxMeasurementUncertainty;
  }

  public ShipEmissionsReport noxMeasurementUncertainty(Float noxMeasurementUncertainty) {
    this.noxMeasurementUncertainty = noxMeasurementUncertainty;
    return this;
  }

 /**
   * Quality score of the measurement ranging from 0-10 where 10 expresses a measurement that satisfies all sensor quality criteria in terms of gas concentration levels and sensor exposure time in plume; Value, two digits behind comma 
   * @return qualityScore
  **/
  @JsonProperty("quality_score")
  public Float getQualityScore() {
    return qualityScore;
  }

  public void setQualityScore(Float qualityScore) {
    this.qualityScore = qualityScore;
  }

  public ShipEmissionsReport qualityScore(Float qualityScore) {
    this.qualityScore = qualityScore;
    return this;
  }

 /**
   * Get gasMeasurements
   * @return gasMeasurements
  **/
  @JsonProperty("gas_measurements")
  public ShipEmissionsReportGasMeasurements getGasMeasurements() {
    return gasMeasurements;
  }

  public void setGasMeasurements(ShipEmissionsReportGasMeasurements gasMeasurements) {
    this.gasMeasurements = gasMeasurements;
  }

  public ShipEmissionsReport gasMeasurements(ShipEmissionsReportGasMeasurements gasMeasurements) {
    this.gasMeasurements = gasMeasurements;
    return this;
  }

 /**
   * Visual observations, or any other comment related to the emissions report. 
   * @return comment
  **/
  @JsonProperty("comment")
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public ShipEmissionsReport comment(String comment) {
    this.comment = comment;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{\n");
    sb.append("    \"dateTimeOfObs\": ").append(toIndentedString(dateTimeOfObs)).append(",\n");
    sb.append("    \"vesselInformation\": ").append(toIndentedString(vesselInformation)).append(",\n");
    sb.append("    \"observationLatitude\": ").append(toIndentedString(observationLatitude)).append(",\n");
    sb.append("    \"observationLongitude\": ").append(toIndentedString(observationLongitude)).append(",\n");
    sb.append("    \"positionInSeca\": ").append(toIndentedString(positionInSeca)).append(",\n");
    sb.append("    \"positionInPort\": ").append(toIndentedString(positionInPort)).append(",\n");
    sb.append("    \"numberOfMeasurements\": ").append(toIndentedString(numberOfMeasurements)).append(",\n");
    sb.append("    \"sulphurPercentage\": ").append(toIndentedString(sulphurPercentage)).append(",\n");
    sb.append("    \"sulphurMeasurementUncertainty\": ").append(toIndentedString(sulphurMeasurementUncertainty)).append(",\n");
    sb.append("    \"noxEmission\": ").append(toIndentedString(noxEmission)).append(",\n");
    sb.append("    \"noxMeasurementUncertainty\": ").append(toIndentedString(noxMeasurementUncertainty)).append(",\n");
    sb.append("    \"qualityScore\": ").append(toIndentedString(qualityScore)).append(",\n");
    sb.append("    \"gasMeasurements\": ").append(toIndentedString(gasMeasurements)).append(",\n");
    sb.append("    \"comment\": \"").append(toIndentedString(comment)).append("\"\n");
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


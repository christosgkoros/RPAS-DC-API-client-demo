package io.swagger.model;


import io.swagger.annotations.ApiModelProperty;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AnnotationReportProperties  {
  
  @ApiModelProperty(required = true, value = "Unique identifier of the pollution, must be reused in case of report update. ")
 /**
   * Unique identifier of the pollution, must be reused in case of report update. 
  **/
  private String id = null;

  @ApiModelProperty(example = "1508399808000000", required = true, value = "Reference timestamp of the annotation (microsec since 1970-01-01, as in STANAG 4609) ")
 /**
   * Reference timestamp of the annotation (microsec since 1970-01-01, as in STANAG 4609) 
  **/
  private Long timestamp = null;

  @ApiModelProperty(value = "Short description of the annotation ")
 /**
   * Short description of the annotation 
  **/
  private String label = null;

  @ApiModelProperty(value = "Set of extra data about annotation (flat dictionary, string, integer, number and boolean values only) ")
 /**
   * Set of extra data about annotation (flat dictionary, string, integer, number and boolean values only) 
  **/
  private Object extraData = null;

  @ApiModelProperty(required = true, value = "")
  private String comment = null;
 /**
   * Unique identifier of the pollution, must be reused in case of report update. 
   * @return id
  **/
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public AnnotationReportProperties id(String id) {
    this.id = id;
    return this;
  }

 /**
   * Reference timestamp of the annotation (microsec since 1970-01-01, as in STANAG 4609) 
   * @return timestamp
  **/
  @JsonProperty("timestamp")
  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public AnnotationReportProperties timestamp(Long timestamp) {
    this.timestamp = timestamp;
    return this;
  }

 /**
   * Short description of the annotation 
   * @return label
  **/
  @JsonProperty("label")
  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }

  public AnnotationReportProperties label(String label) {
    this.label = label;
    return this;
  }

 /**
   * Set of extra data about annotation (flat dictionary, string, integer, number and boolean values only) 
   * @return extraData
  **/
  @JsonProperty("extra_data")
  public Object getExtraData() {
    return extraData;
  }

  public void setExtraData(Object extraData) {
    this.extraData = extraData;
  }

  public AnnotationReportProperties extraData(Object extraData) {
    this.extraData = extraData;
    return this;
  }

 /**
   * Get comment
   * @return comment
  **/
  @JsonProperty("comment")
  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public AnnotationReportProperties comment(String comment) {
    this.comment = comment;
    return this;
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnnotationReportProperties {\n");
    
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    extraData: ").append(toIndentedString(extraData)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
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


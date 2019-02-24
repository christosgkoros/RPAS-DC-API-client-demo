package io.swagger.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * The aircraft communication status
 **/
@ApiModel(description="The aircraft communication status")
public class AircraftComm  {

    @ApiModelProperty(example = "1508399808000000", required = true, value = "Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609) ")
    /**
     * Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609)
     **/
    private Long timestamp = null;


    /**
     * Gets or Sets commType
     */
    public enum CommTypeEnum {
        RADIO("RADIO"),

        SATCOM("SATCOM");

        private String value;

        CommTypeEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static CommTypeEnum fromValue(String text) {
            for (CommTypeEnum b : CommTypeEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }

    @ApiModelProperty(required = true, value = "")
    private CommTypeEnum commType = null;

    @ApiModelProperty(value = "")
    private AircraftCommCommQuality commQuality = null;
    /**
     * Timestamp of communication status (microsec since 1970-01-01, as in STANAG 4609)
     * @return timestamp
     **/
    @JsonProperty("timestamp")
    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public AircraftComm timestamp(Long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    /**
     * Get commType
     * @return commType
     **/
    @JsonProperty("comm_type")
    public String getCommType() {
        if (commType == null) {
            return null;
        }
        return commType.toString();
    }

    public void setCommType(CommTypeEnum commType) {
        this.commType = commType;
    }

    public AircraftComm commType(CommTypeEnum commType) {
        this.commType = commType;
        return this;
    }

    /**
     * Get commQuality
     * @return commQuality
     **/
    @JsonProperty("comm_quality")
    public AircraftCommCommQuality getCommQuality() {
        return commQuality;
    }

    public void setCommQuality(AircraftCommCommQuality commQuality) {
        this.commQuality = commQuality;
    }

    public AircraftComm commQuality(AircraftCommCommQuality commQuality) {
        this.commQuality = commQuality;
        return this;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AircraftComm {\n");

        sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
        sb.append("    commType: ").append(toIndentedString(commType)).append("\n");
        sb.append("    commQuality: ").append(toIndentedString(commQuality)).append("\n");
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


package io.swagger.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.Objects;

/**
 * AnnotationReport
 */
@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2019-02-11T20:20:43.693Z")

public class AnnotationReport   {
    /**
     * define the type of the geometry, must be Feature
     */
    public enum TypeEnum {
        FEATURE("Feature");

        private String value;

        TypeEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static TypeEnum fromValue(String text) {
            for (TypeEnum b : TypeEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }

    @JsonProperty("type")
    private TypeEnum type = null;

    @JsonProperty("geometry")
    private Object geometry = null;

    @JsonProperty("properties")
    private AnnotationReportProperties properties = null;

    public AnnotationReport type(TypeEnum type) {
        this.type = type;
        return this;
    }

    /**
     * define the type of the geometry, must be Feature
     * @return type
     **/
    @ApiModelProperty(required = true, value = "define the type of the geometry, must be Feature")
    @NotNull


    public TypeEnum getType() {
        return type;
    }

    public void setType(TypeEnum type) {
        this.type = type;
    }

    public AnnotationReport geometry(Object geometry) {
        this.geometry = geometry;
        return this;
    }

    /**
     * define the geometry type and coordinates, according to GeoJSON format  https://tools.ietf.org/html/rfc7946#section-3.1
     * @return geometry
     **/
    @ApiModelProperty(required = true, value = "define the geometry type and coordinates, according to GeoJSON format  https://tools.ietf.org/html/rfc7946#section-3.1 ")
    @NotNull


    public Object getGeometry() {
        return geometry;
    }

    public void setGeometry(Object geometry) {
        this.geometry = geometry;
    }

    public AnnotationReport properties(AnnotationReportProperties properties) {
        this.properties = properties;
        return this;
    }

    /**
     * Get properties
     * @return properties
     **/
    @ApiModelProperty(required = true, value = "")
    @NotNull

    @Valid

    public AnnotationReportProperties getProperties() {
        return properties;
    }

    public void setProperties(AnnotationReportProperties properties) {
        this.properties = properties;
    }


    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AnnotationReport annotationReport = (AnnotationReport) o;
        return Objects.equals(this.type, annotationReport.type) &&
                Objects.equals(this.geometry, annotationReport.geometry) &&
                Objects.equals(this.properties, annotationReport.properties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, geometry, properties);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AnnotationReport {\n");

        sb.append("    type: ").append(toIndentedString(type)).append("\n");
        sb.append("    geometry: ").append(toIndentedString(geometry)).append("\n");
        sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}


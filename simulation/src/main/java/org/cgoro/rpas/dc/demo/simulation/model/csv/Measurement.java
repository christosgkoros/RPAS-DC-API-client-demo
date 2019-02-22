package org.cgoro.rpas.dc.demo.simulation.model.csv;

import lombok.Data;
import org.apache.camel.dataformat.bindy.annotation.CsvRecord;
import org.apache.camel.dataformat.bindy.annotation.DataField;

@Data
@CsvRecord( separator = "," , skipFirstLine = true)
public class Measurement {

    @DataField(pos = 1)
    Long timestamp;
    @DataField(pos = 2)
    double no2;
    @DataField(pos = 3)
    float no;
    @DataField(pos = 4)
    double so2;
    @DataField(pos = 5)
    double co2;
    @DataField(pos = 6)
    float latitude;
    @DataField(pos = 7)
    float longitude;
    @DataField(pos = 8)
    double outsideRh;
    @DataField(pos = 9)
    double outsideT;
    @DataField(pos = 10)
    float outsideP;
    @DataField(pos = 11)
    double chamberRh;
    @DataField(pos = 12)
    double chamberT;
    @DataField(pos = 13)
    float chamberP;

}

package org.cgoro.rpas.dc.demo.simulation.model.csv;

import lombok.Data;
import org.apache.camel.dataformat.bindy.annotation.CsvRecord;
import org.apache.camel.dataformat.bindy.annotation.DataField;

@Data
@CsvRecord( separator = "," , skipFirstLine = true)
public class Result {

    @DataField(pos = 1)
    Long timestamp;
    @DataField(pos = 2)
    Long flightid;
    @DataField(pos = 3)
    String shipnameMMSI;
    @DataField(pos = 4)
    String IMO;
    @DataField(pos = 5)
    String latitude;
    @DataField(pos = 6)
    String longitude;
    @DataField(pos = 7)
    String destination;
    @DataField(pos = 8)
    String operator;
    @DataField(pos = 9)
    String FSC;
    @DataField(pos = 10)
    String confidencelevel;
    @DataField(pos = 11)
    String flagstate;
    @DataField(pos = 12)
    String SECA;
    @DataField(pos = 13)
    String shipatberth;
    @DataField(pos = 14)
    String comment;
    @DataField(pos = 15)
    String navigationalstatus;
    @DataField(pos = 16)
    String SOG;
    @DataField(pos = 17)
    String COG;
    @DataField(pos = 18)
    String trueheading;
}

package org.cgoro.rpas.dc.demo.simulation.model.csv;

import lombok.Data;
import org.apache.camel.dataformat.bindy.annotation.CsvRecord;
import org.apache.camel.dataformat.bindy.annotation.DataField;

@Data
@CsvRecord( separator = "," , skipFirstLine = true)
public class AisData {

    @DataField(pos = 1)
    Long timestamp;
    @DataField(pos = 2)
    String shipname;
    @DataField(pos = 3)
    String MMSI;
    @DataField(pos = 4)
    String IMO;
    @DataField(pos = 5)
    String latitude;
    @DataField(pos = 6)
    String longitude;
    @DataField(pos = 7)
    String destination;
    @DataField(pos = 8)
    String navigationalstatus;
    @DataField(pos = 9)
    String SOG;
    @DataField(pos = 10)
    String COG;
    @DataField(pos = 11)
    String trueheading;
    @DataField(pos = 12)
    String draught;
    @DataField(pos = 13)
    String length;
    @DataField(pos = 14)
    String shiptype;
}

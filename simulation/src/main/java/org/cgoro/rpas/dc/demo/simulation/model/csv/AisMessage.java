package org.cgoro.rpas.dc.demo.simulation.model.csv;

import lombok.Data;
import org.apache.camel.dataformat.bindy.annotation.CsvRecord;
import org.apache.camel.dataformat.bindy.annotation.DataField;

@Data
@CsvRecord( separator = "," , skipFirstLine = true)
public class AisMessage {

    @DataField(pos = 1)
    Long timestamp;
    @DataField(pos = 2)
    String message;
}

package org.nrg.xnat.pojo.experiments.scans;

import org.nrg.xnat.pojo.DataType;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.Scan;

public class CTScan extends Scan {

    public CTScan(ImagingSession session, String id) {
        super(session, id);
        setXsiType(DataType.CT_SCAN.getXsiType());
    }

    public CTScan() {
        this(null, null);
    }

}

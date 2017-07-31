package org.nrg.xnat.pojo.experiments.scans;

import org.nrg.xnat.pojo.DataType;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.Scan;

public class MRScan extends Scan {

    public MRScan(ImagingSession session, String id) {
        super(session, id);
        setXsiType(DataType.MR_SCAN.getXsiType());
    }

    public MRScan() {
        this(null, null);
    }

}

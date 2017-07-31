package org.nrg.xnat.pojo.experiments.scans;

import org.nrg.xnat.pojo.DataType;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.Scan;

public class PETScan extends Scan {

    public PETScan(ImagingSession session, String id) {
        super(session, id);
        setXsiType(DataType.PET_SCAN.getXsiType());
    }

    public PETScan() {
        this(null, null);
    }

}

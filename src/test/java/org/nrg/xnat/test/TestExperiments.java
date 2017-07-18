package org.nrg.xnat.test;

import org.apache.commons.lang3.StringUtils;
import org.joda.time.LocalDate;
import org.nrg.xnat.pojo.DataType;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.Scan;
import org.nrg.xnat.pojo.experiments.sessions.MRSession;
import org.testng.annotations.Test;

import java.util.Collections;

import static org.testng.AssertJUnit.*;

public class TestExperiments {

    @Test
    public void testImagingSession() {
        final ImagingSession genericSession = new ImagingSession();
        assertTrue(StringUtils.isNotEmpty(genericSession.getLabel()));
    }

    @Test
    public void testMRSession() {
        final LocalDate date = new LocalDate("2014-02-20");
        final Scan scan = new Scan().id("scan1");

        final MRSession mrSession = new MRSession().date(date);
        mrSession.addScan(scan);

        assertEquals(2014, mrSession.getDate().getYear());
        assertEquals(Collections.singletonList(scan), mrSession.getScans());
        assertEquals(DataType.MR_SESSION, mrSession.getDataType());
    }
}

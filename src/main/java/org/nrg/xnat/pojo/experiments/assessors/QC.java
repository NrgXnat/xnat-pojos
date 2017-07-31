package org.nrg.xnat.pojo.experiments.assessors;

import org.nrg.xnat.pojo.DataType;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.SessionAssessor;

public class QC extends SessionAssessor {

    public QC(Project project, Subject subject, ImagingSession parentSession, String label) {
        super(project, subject, parentSession, label);
        setDataType(DataType.QC);
    }

    public QC(Project project, Subject subject, ImagingSession parentSession) {
        this(project, subject, parentSession, null);
    }

    public QC() {
        this(null, null, null, null);
    }

}

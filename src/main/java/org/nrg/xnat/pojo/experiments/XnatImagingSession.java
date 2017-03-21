package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.List;

public class XnatImagingSession extends XnatSubjectAssessor {

    protected final List<XnatScan> scans = new ArrayList<>();
    protected final List<XnatSessionAssessor> assessors = new ArrayList<>();

    public XnatImagingSession(XnatProject project, XnatSubject subject, String label) {
        this.primaryProject = project;
        this.subject = subject;
        this.label = label;
    }

    public XnatImagingSession(XnatProject project, XnatSubject subject) {
        this(project, subject, RandomUtils.randomID());
    }

    public List<XnatScan> getScans() {
        return scans;
    }

    public void setScans(List<XnatScan> scans) {
        ListUtils.copyInto(scans, this.scans);
    }

    public List<XnatSessionAssessor> getAssessors() {
        return assessors;
    }

    public void setAssessors(List<XnatSessionAssessor> assessors) {
        ListUtils.copyInto(assessors, this.assessors);
    }

    public XnatImagingSession scans(List<XnatScan> scans) {
        ListUtils.copyInto(scans, this.scans);
        return this;
    }

    public XnatImagingSession addScan(XnatScan scan) {
        scans.add(scan);
        return this;
    }

    public XnatImagingSession assessors(List<XnatSessionAssessor> assessors) {
        ListUtils.copyInto(assessors, this.assessors);
        return this;
    }

    public XnatImagingSession addAssessor(XnatSessionAssessor assessor) {
        assessors.add(assessor);
        return this;
    }

}

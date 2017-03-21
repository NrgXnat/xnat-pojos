package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;

public class XnatSessionAssessor extends XnatExperiment {

    private XnatImagingSession parentSession;

    public XnatSessionAssessor(XnatProject project, XnatSubject subject, XnatImagingSession parentSession, String label) {
        this.primaryProject = project;
        this.subject = subject;
        this.parentSession = parentSession;
        this.label = label;
    }

}

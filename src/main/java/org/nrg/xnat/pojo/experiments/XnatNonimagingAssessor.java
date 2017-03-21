package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;

public class XnatNonimagingAssessor extends XnatSubjectAssessor {

    public XnatNonimagingAssessor(XnatProject project, XnatSubject subject, String label) {
        this.primaryProject = project;
        this.subject = subject;
        this.label = label;
    }

}

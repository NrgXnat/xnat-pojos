package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.Scan;

public class ScanResource extends Resource {

    public ScanResource(Project project, Subject subject, ImagingSession session, Scan scan) {
        setProject(project);
        setSubject(subject);
        setSubjectAssessor(session);
        setScan(scan);
        if (scan != null) {
            scan.addResource(this);
        }
    }

    @Override
    public String resourceUrl() {
        return String.format("data/projects/%s/subjects/%s/experiments/%s/scans/%s", project, subject, subjectAssessor, scan);
    }

}

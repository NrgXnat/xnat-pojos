package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.SessionAssessor;

public class SessionAssessorResource extends Resource {

    public SessionAssessorResource(Project project, Subject subject, ImagingSession session, SessionAssessor assessor) {
        setProject(project);
        setSubject(subject);
        setSubjectAssessor(session);
        if (assessor != null) {
            setSessionAssessor(assessor);
            assessor.addResource(this);
        }
    }

    @Override
    public String resourceUrl() {
        return String.format("data/projects/%s/subjects/%s/experiments/%s/assessors/%s", project, subject, subjectAssessor, sessionAssessor);
    }

}

package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.extensions.SessionAssessorExtension;

public class SessionAssessor extends Experiment {

    private ImagingSession parentSession;

    public SessionAssessor(Project project, Subject subject, ImagingSession parentSession, String label) {
        this.primaryProject = project;
        this.subject = subject;
        setParentSession(parentSession);
        this.label = label;
    }

    public SessionAssessor() {}

    public ImagingSession getParentSession() {
        return parentSession;
    }

    public void setParentSession(ImagingSession parentSession) {
        this.parentSession = parentSession;
        if (parentSession != null) parentSession.addAssessor(this);
    }

    @SuppressWarnings("unchecked")
    public <T extends SessionAssessor> T parentSession(ImagingSession parentSession) {
        setParentSession(parentSession);
        return (T)this;
    }

    public SessionAssessorExtension getExtension() {
        return (SessionAssessorExtension)super.getExtension();
    }

    public void setExtension(SessionAssessorExtension extension) {
        super.setExtension(extension);
    }

    public <T extends Experiment> T extension(SessionAssessorExtension extension) {
        return super.extension(extension);
    }

}

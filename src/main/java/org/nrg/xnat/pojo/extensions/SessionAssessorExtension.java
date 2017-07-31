package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.experiments.Experiment;
import org.nrg.xnat.pojo.experiments.ImagingSession;
import org.nrg.xnat.pojo.experiments.SessionAssessor;
import org.nrg.xnat.pojo.users.User;

public abstract class SessionAssessorExtension extends Extension<Experiment> {

    public SessionAssessorExtension(SessionAssessor sessionAssessor) {
        super(sessionAssessor);
    }

    public abstract void create(User authUser, Project project, Subject subject, ImagingSession session);

}
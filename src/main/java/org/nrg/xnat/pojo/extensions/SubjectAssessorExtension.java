package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.experiments.Experiment;
import org.nrg.xnat.pojo.experiments.SubjectAssessor;
import org.nrg.xnat.pojo.users.User;

public abstract class SubjectAssessorExtension extends Extension<Experiment> {

    public SubjectAssessorExtension(SubjectAssessor subjectAssessor) {
        super(subjectAssessor);
    }

    public abstract void create(User authUser, Project project, Subject subject);

}

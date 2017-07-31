package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.extensions.SubjectAssessorExtension;
import org.nrg.xnat.util.RandomUtils;

public abstract class SubjectAssessor extends Experiment {

    public SubjectAssessor(Project project, Subject subject, String label) {
        setPrimaryProject(project);
        setSubject(subject);
        this.label = (label != null) ? label : RandomUtils.randomID();
    }

    @Override
    public void setSubject(Subject subject) {
        super.setSubject(subject);
        if (subject != null) subject.addExperiment(this);
    }

    public SubjectAssessorExtension getExtension() {
        return (SubjectAssessorExtension)super.getExtension();
    }

    public void setExtension(SubjectAssessorExtension extension) {
        super.setExtension(extension);
    }

    public <T extends Experiment> T extension(SubjectAssessorExtension extension) {
        return super.extension(extension);
    }

}

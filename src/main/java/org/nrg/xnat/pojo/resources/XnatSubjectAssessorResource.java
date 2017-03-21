package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.pojo.experiments.XnatSubjectAssessor;

public class XnatSubjectAssessorResource extends XnatResource {

    @Override
    public String resourceUrl() {
        return String.format("/data/projects/%s/subjects/%s/experiments/%s", project, subject, subjectAssessor);
    }

    public XnatSubjectAssessorResource(XnatProject project, XnatSubject subject, XnatSubjectAssessor subjectAssessor, String label) {
        setProject(project);
        setSubject(subject);
        setSubjectAssessor(subjectAssessor);
        setFolder(label);
    }

}

package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;

public class XnatSubjectResource extends XnatResource {

    @Override
    public String resourceUrl() {
        return String.format("/data/projects/%s/subjects/%s", project, subject);
    }

    public XnatSubjectResource(XnatProject project, XnatSubject subject, String label) {
        setProject(project);
        setSubject(subject);
        setFolder(label);
    }

}

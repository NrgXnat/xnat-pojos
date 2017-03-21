package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.XnatProject;

public class XnatProjectResource extends XnatResource {

    @Override
    public String resourceUrl() {
        return String.format("/data/projects/%s", project);
    }

    public XnatProjectResource(XnatProject project, String label) {
        setProject(project);
        setFolder(label);
    }

}

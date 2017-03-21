package org.nrg.xnat.pojo.resources;

public class XnatSessionAssessorResource extends XnatResource {

    @Override
    public String resourceUrl() {
        return String.format("/data/projects/%s/subjects/%s/experiments/%s/assessors/%s", project, subject, subjectAssessor, sessionAssessor);
    }

}

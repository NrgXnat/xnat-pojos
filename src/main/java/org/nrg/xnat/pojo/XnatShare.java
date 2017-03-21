package org.nrg.xnat.pojo;

public class XnatShare {
    protected XnatProject destinationProject;
    protected String destinationLabel;

    public XnatShare(XnatProject project, String label) {
        destinationProject = project;
        destinationLabel = label;
    }

    public XnatProject getDestinationProject() {
        return destinationProject;
    }

    public void setDestinationProject(XnatProject destinationProject) {
        this.destinationProject = destinationProject;
    }

    public String getDestinationLabel() {
        return destinationLabel;
    }

    public void setDestinationLabel(String destinationLabel) {
        this.destinationLabel = destinationLabel;
    }
}

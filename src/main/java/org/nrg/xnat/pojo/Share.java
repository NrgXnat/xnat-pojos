package org.nrg.xnat.pojo;

public class Share extends Extensible<Share> {
    private String destinationProject;
    private String destinationLabel;

    public Share(String project, String label) {
        destinationProject = project;
        destinationLabel = label;
    }

    public Share(Project project, String label) {
        this(project.getId(), label);
    }

    public Share(String project) {
        this(project, null);
    }

    public Share(Project project) {
        this(project.getId());
    }

    public Share() {}

    public String getDestinationProject() {
        return destinationProject;
    }

    public void setDestinationProject(String destinationProject) {
        this.destinationProject = destinationProject;
    }

    public String getDestinationLabel() {
        return destinationLabel;
    }

    public void setDestinationLabel(String destinationLabel) {
        this.destinationLabel = destinationLabel;
    }

    public Extension<Share> getExtension() {
        return super.getExtension();
    }

    public void setExtension(Extension<Share> extension) {
        super.setExtension(extension);
    }

    public Share destinationProject(String project) {
        setDestinationProject(project);
        return this;
    }

    public Share destinationLabel(String label) {
        setDestinationLabel(label);
        return this;
    }

    public Share extension(Extension<Share> extension) {
        setExtension(extension);
        return this;
    }
}

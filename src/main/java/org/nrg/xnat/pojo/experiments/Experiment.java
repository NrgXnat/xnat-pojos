package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.Extension;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Share;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.resources.Resource;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.List;

public abstract class Experiment {

    protected Project primaryProject;
    protected Subject subject;
    protected String label;
    protected String xsiType;
    protected final List<Resource> resources = new ArrayList<>();
    protected final List<Share> shares = new ArrayList<>();
    protected Extension<? extends Experiment> extension;

    public Project getPrimaryProject() {
        return primaryProject;
    }

    public void setPrimaryProject(Project primaryProject) {
        this.primaryProject = primaryProject;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getXsiType() {
        return xsiType;
    }

    public void setXsiType(String xsiType) {
        this.xsiType = xsiType;
    }

    public List<Resource> getResources() {
        return resources;
    }

    public void setResources(List<Resource> resources) {
        ListUtils.copyInto(resources, this.resources);
    }

    public List<Share> getShares() {
        return shares;
    }

    public void setShares(List<Share> shares) {
        ListUtils.copyInto(shares, this.shares);
    }

    public Extension<? extends Experiment> getExtension() {
        return extension;
    }

    public void setExtension(Extension<? extends Experiment> extension) {
        this.extension = extension;
    }

    public Experiment project(Project project) {
        setPrimaryProject(project);
        return this;
    }

    public Experiment subject(Subject subject) {
        setSubject(subject);
        return this;
    }

    public Experiment label(String label) {
        setLabel(label);
        return this;
    }

    public Experiment randomLabel() {
        return label(RandomUtils.randomID());
    }

    public Experiment xsiType(String xsiType) {
        setXsiType(xsiType);
        return this;
    }

    public Experiment resources(List<Resource> resources) {
        setResources(resources);
        return this;
    }

    public Experiment addResource(Resource resource) {
        resources.add(resource);
        return this;
    }

    public Experiment shares(List<Share> shares) {
        setShares(shares);
        return this;
    }

    public Experiment addShare(Share share) {
        shares.add(share);
        return this;
    }

    public Experiment extension(Extension<? extends Experiment> extension) {
        setExtension(extension);
        return this;
    }

    @Override
    public String toString() {
        return label;
    }

}

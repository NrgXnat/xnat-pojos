package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatShare;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.pojo.resources.XnatResource;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.List;

public abstract class XnatExperiment {

    protected XnatProject primaryProject;
    protected XnatSubject subject;
    protected String label;
    protected String xsiType;
    protected final List<XnatResource> resources = new ArrayList<>();
    protected final List<XnatShare> shares = new ArrayList<>();

    public XnatProject getPrimaryProject() {
        return primaryProject;
    }

    public void setPrimaryProject(XnatProject primaryProject) {
        this.primaryProject = primaryProject;
    }

    public XnatSubject getSubject() {
        return subject;
    }

    public void setSubject(XnatSubject subject) {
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

    public List<XnatResource> getResources() {
        return resources;
    }

    public void setResources(List<XnatResource> resources) {
        ListUtils.copyInto(resources, this.resources);
    }

    public List<XnatShare> getShares() {
        return shares;
    }

    public void setShares(List<XnatShare> shares) {
        ListUtils.copyInto(shares, this.shares);
    }

    public XnatExperiment project(XnatProject project) {
        setPrimaryProject(project);
        return this;
    }

    public XnatExperiment subject(XnatSubject subject) {
        setSubject(subject);
        return this;
    }

    public XnatExperiment label(String label) {
        setLabel(label);
        return this;
    }

    public XnatExperiment randomLabel() {
        return label(RandomUtils.randomID());
    }

    public XnatExperiment xsiType(String xsiType) {
        setXsiType(xsiType);
        return this;
    }

    public XnatExperiment resources(List<XnatResource> resources) {
        setResources(resources);
        return this;
    }

    public XnatExperiment addResource(XnatResource resource) {
        resources.add(resource);
        return this;
    }

    public XnatExperiment shares(List<XnatShare> shares) {
        setShares(shares);
        return this;
    }

    public XnatExperiment addShare(XnatShare share) {
        shares.add(share);
        return this;
    }

    @Override
    public String toString() {
        return label;
    }

}

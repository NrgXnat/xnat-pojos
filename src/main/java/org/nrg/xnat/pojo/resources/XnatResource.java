package org.nrg.xnat.pojo.resources;

import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.pojo.experiments.XnatScan;
import org.nrg.xnat.pojo.experiments.XnatSessionAssessor;
import org.nrg.xnat.pojo.experiments.XnatSubjectAssessor;
import org.nrg.xnat.util.ListUtils;

import java.util.ArrayList;
import java.util.List;

public abstract class XnatResource {
    protected XnatProject project;
    protected XnatSubject subject;
    protected XnatSubjectAssessor subjectAssessor;
    protected XnatScan scan;
    protected XnatSessionAssessor sessionAssessor;
    protected String folder;
    protected final List<XnatResourceFile> resourceFiles = new ArrayList<>();

    public abstract String resourceUrl();

    public XnatProject getProject() {
        return project;
    }

    public void setProject(XnatProject project) {
        this.project = project;
    }

    public XnatSubject getSubject() {
        return subject;
    }

    public void setSubject(XnatSubject subject) {
        this.subject = subject;
    }

    public XnatSubjectAssessor getSubjectAssessor() {
        return subjectAssessor;
    }

    public void setSubjectAssessor(XnatSubjectAssessor subjectAssessor) {
        this.subjectAssessor = subjectAssessor;
    }

    public XnatScan getScan() {
        return scan;
    }

    public void setScan(XnatScan scan) {
        this.scan = scan;
    }

    public XnatSessionAssessor getSessionAssessor() {
        return sessionAssessor;
    }

    public void setSessionAssessor(XnatSessionAssessor sessionAssessor) {
        this.sessionAssessor = sessionAssessor;
    }

    public String getFolder() {
        return folder;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }

    public List<XnatResourceFile> getResourceFiles() {
        return resourceFiles;
    }

    public void setResourceFiles(List<XnatResourceFile> resourceFiles) {
        ListUtils.copyInto(resourceFiles, this.resourceFiles);
    }

    public XnatResource project(XnatProject project) {
        setProject(project);
        return this;
    }

    public XnatResource subject(XnatSubject subject) {
        setSubject(subject);
        return this;
    }

    public XnatResource subjectAssessor(XnatSubjectAssessor subjectAssessor) {
        setSubjectAssessor(subjectAssessor);
        return this;
    }

    public XnatResource scan(XnatScan scan) {
        setScan(scan);
        return this;
    }

    public XnatResource sessionAssessor(XnatSessionAssessor sessionAssessor) {
        setSessionAssessor(sessionAssessor);
        return this;
    }

    public XnatResource folder(String label) {
        setFolder(label);
        return this;
    }

    public XnatResource resourceFiles(List<XnatResourceFile> resourceFiles) {
        setResourceFiles(resourceFiles);
        return this;
    }

    public XnatResource addResourceFile(XnatResourceFile resourceFile) {
        resourceFiles.add(resourceFile);
        return this;
    }
}

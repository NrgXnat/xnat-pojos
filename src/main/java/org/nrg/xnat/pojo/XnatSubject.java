package org.nrg.xnat.pojo;

import org.nrg.xnat.enums.Gender;
import org.nrg.xnat.enums.Handedness;
import org.nrg.xnat.pojo.experiments.XnatSubjectAssessor;
import org.nrg.xnat.pojo.resources.XnatResource;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.List;

public class XnatSubject {

    protected XnatProject project;
    protected String label;
    protected Gender gender = Gender.UNKNOWN;
    protected int yob;
    protected int age;
    protected String dob;
    protected Handedness handedness = Handedness.UNKNOWN;
    protected String race;
    protected String ethnicity;
    protected int height;
    protected int weight;
    protected String src;
    protected final List<XnatShare> shares = new ArrayList<>();
    protected final List<XnatResource> resources = new ArrayList<>();
    protected final List<XnatSubjectAssessor> experiments = new ArrayList<>();

    public XnatSubject(XnatProject project, String label) {
        this.project = project;
        this.label = label;
    }

    public XnatSubject(XnatProject project) {
        this(project, RandomUtils.randomID());
    }

    public XnatProject getProject() {
        return project;
    }

    public void setProject(XnatProject project) {
        this.project = project;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public int getYob() {
        return yob;
    }

    public void setYob(int yob) {
        this.yob = yob;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public Handedness getHandedness() {
        return handedness;
    }

    public void setHandedness(Handedness handedness) {
        this.handedness = handedness;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String getEthnicity() {
        return ethnicity;
    }

    public void setEthnicity(String ethnicity) {
        this.ethnicity = ethnicity;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getSrc() {
        return src;
    }

    public void setSrc(String src) {
        this.src = src;
    }

    public List<XnatShare> getShares() {
        return shares;
    }

    public void setShares(List<XnatShare> shares) {
        ListUtils.copyInto(shares, this.shares);
    }

    public List<XnatResource> getResources() {
        return resources;
    }

    public void setResources(List<XnatResource> resources) {
        ListUtils.copyInto(resources, this.resources);
    }

    public List<XnatSubjectAssessor> getExperiments() {
        return experiments;
    }

    public void setExperiments(List<XnatSubjectAssessor> experiments) {
        ListUtils.copyInto(experiments, this.experiments);
    }

    public XnatSubject project(XnatProject project) {
        setProject(project);
        return this;
    }

    public XnatSubject label(String label) {
        setLabel(label);
        return this;
    }

    public XnatSubject randomLabel() {
        return label(RandomUtils.randomID());
    }

    public XnatSubject gender(Gender gender) {
        setGender(gender);
        return this;
    }

    public XnatSubject yob(int yob) {
        setYob(yob);
        return this;
    }

    public XnatSubject age(int age) {
        setAge(age);
        return this;
    }

    public XnatSubject dob(String dob) {
        setDob(dob);
        return this;
    }

    public XnatSubject handedness(Handedness handedness) {
        setHandedness(handedness);
        return this;
    }

    public XnatSubject race(String race) {
        setRace(race);
        return this;
    }

    public XnatSubject ethnicity(String ethnicity) {
        setEthnicity(ethnicity);
        return this;
    }

    public XnatSubject height(int height) {
        setHeight(height);
        return this;
    }

    public XnatSubject weight(int weight) {
        setWeight(weight);
        return this;
    }

    public XnatSubject src(String src) {
        setSrc(src);
        return this;
    }

    public XnatSubject shares(List<XnatShare> shares) {
        setShares(shares);
        return this;
    }

    public XnatSubject addShare(XnatShare share) {
        shares.add(share);
        return this;
    }

    public XnatSubject resources(List<XnatResource> resources) {
        setResources(resources);
        return this;
    }

    public XnatSubject addResource(XnatResource resource) {
        resources.add(resource);
        return this;
    }

    public XnatSubject experiments(List<XnatSubjectAssessor> experiments) {
        setExperiments(experiments);
        return this;
    }

    public XnatSubject addExperiment(XnatSubjectAssessor experiment) {
        experiments.add(experiment);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        XnatSubject that = (XnatSubject) o;

        if (project != null ? !project.equals(that.project) : that.project != null) return false;
        return label != null ? label.equals(that.label) : that.label == null;
    }

    @Override
    public int hashCode() {
        int result = project != null ? project.hashCode() : 0;
        result = 31 * result + (label != null ? label.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return label;
    }

}

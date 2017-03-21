package org.nrg.xnat.pojo;

import org.nrg.xnat.enums.Accessibility;
import org.nrg.xnat.pojo.resources.XnatResource;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.List;

public class XnatProject {

    protected String id;
    protected String runningTitle;
    protected String title;
    protected String description;
    protected final List<String> keywords = new ArrayList<>();
    protected final List<String> aliases = new ArrayList<>();
    protected XnatInvestigator pi;
    protected final List<XnatInvestigator> investigators = new ArrayList<>();
    protected final List<XnatUser> owners = new ArrayList<>();
    protected final List<XnatUser> members = new ArrayList<>();
    protected final List<XnatUser> collaborators = new ArrayList<>();
    protected Accessibility accessibility = Accessibility.PRIVATE;
    protected final List<XnatSubject> subjects = new ArrayList<>();
    protected final List<XnatResource> projectResources = new ArrayList<>();

    public XnatProject(String id) {
        setId(id);
    }

    public XnatProject() {
        this(RandomUtils.randomID());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRunningTitle() {
        return (runningTitle != null) ? runningTitle : id;
    }

    public void setRunningTitle(String runningTitle) {
        this.runningTitle = runningTitle;
    }

    public String getTitle() {
        return (title != null) ? title : id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        ListUtils.copyInto(keywords, this.keywords);
    }

    public List<String> getAliases() {
        return aliases;
    }

    public void setAliases(List<String> aliases) {
        ListUtils.copyInto(aliases, this.aliases);
    }

    public XnatInvestigator getPi() {
        return pi;
    }

    public void setPi(XnatInvestigator pi) {
        this.pi = pi;
    }

    public List<XnatInvestigator> getInvestigators() {
        return investigators;
    }

    public void setInvestigators(List<XnatInvestigator> investigators) {
        ListUtils.copyInto(investigators, this.investigators);
    }

    public List<XnatUser> getOwners() {
        return owners;
    }

    public void setOwners(List<XnatUser> owners) {
        ListUtils.copyInto(owners, this.owners);
    }

    public List<XnatUser> getMembers() {
        return members;
    }

    public void setMembers(List<XnatUser> members) {
        ListUtils.copyInto(members, this.members);
    }

    public List<XnatUser> getCollaborators() {
        return collaborators;
    }

    public void setCollaborators(List<XnatUser> collaborators) {
        ListUtils.copyInto(collaborators, this.collaborators);
    }

    public Accessibility getAccessibility() {
        return accessibility;
    }

    public void setAccessibility(Accessibility accessibility) {
        this.accessibility = accessibility;
    }

    public List<XnatSubject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<XnatSubject> subjects) {
        ListUtils.copyInto(subjects, this.subjects);
    }

    public List<XnatResource> getProjectResources() {
        return projectResources;
    }

    public void setProjectResources(List<XnatResource> projectResources) {
        ListUtils.copyInto(projectResources, this.projectResources);
    }

    public XnatProject id(String id) {
        setId(id);
        return this;
    }

    public XnatProject randomId() {
        return id(RandomUtils.randomID());
    }

    public XnatProject runningTitle(String runningTitle) {
        setRunningTitle(runningTitle);
        return this;
    }

    public XnatProject title(String title) {
        setTitle(title);
        return this;
    }

    public XnatProject description(String description) {
        setDescription(description);
        return this;
    }

    public XnatProject keywords(List<String> keywords) {
        setKeywords(keywords);
        return this;
    }

    public XnatProject addKeyword(String keyword) {
        keywords.add(keyword);
        return this;
    }

    public XnatProject aliases(List<String> aliases) {
        setAliases(aliases);
        return this;
    }

    public XnatProject addAlias(String alias) {
        aliases.add(alias);
        return this;
    }

    public XnatProject pi(XnatInvestigator pi) {
        setPi(pi);
        return this;
    }

    public XnatProject investigators(List<XnatInvestigator> investigators) {
        setInvestigators(investigators);
        return this;
    }

    public XnatProject owners(List<XnatUser> owners) {
        setOwners(owners);
        return this;
    }

    public XnatProject addOwner(XnatUser owner) {
        owners.add(owner);
        return this;
    }

    public XnatProject members(List<XnatUser> members) {
        setMembers(members);
        return this;
    }

    public XnatProject addMember(XnatUser member) {
        members.add(member);
        return this;
    }

    public XnatProject collaborators(List<XnatUser> collaborators) {
        setCollaborators(collaborators);
        return this;
    }

    public XnatProject addCollaborator(XnatUser collaborator) {
        collaborators.add(collaborator);
        return this;
    }

    public XnatProject accessibility(Accessibility accessibility) {
        setAccessibility(accessibility);
        return this;
    }

    public XnatProject subjects(List<XnatSubject> subjects) {
        setSubjects(subjects);
        return this;
    }

    public XnatProject addSubject(XnatSubject subject) {
        subjects.add(subject);
        return this;
    }

    public XnatProject resources(List<XnatResource> resources) {
        setProjectResources(resources);
        return this;
    }

    public XnatProject addResource(XnatResource resource) {
        projectResources.add(resource);
        return this;
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        XnatProject project = (XnatProject) o;

        return id != null ? id.equals(project.id) : project.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

}

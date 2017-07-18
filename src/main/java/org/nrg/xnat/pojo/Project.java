package org.nrg.xnat.pojo;

import org.nrg.xnat.Extension;
import org.nrg.xnat.enums.Accessibility;
import org.nrg.xnat.pojo.resources.Resource;
import org.nrg.xnat.pojo.users.User;
import org.nrg.xnat.pojo.users.UserGroup;
import org.nrg.xnat.pojo.users.UserGroups;
import org.nrg.xnat.util.ListUtils;
import org.nrg.xnat.util.RandomUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Project {

    private String id;
    private String runningTitle;
    private String title;
    private String description;
    private final List<String> keywords = new ArrayList<>();
    private final List<String> aliases = new ArrayList<>();
    private Investigator pi;
    private final List<Investigator> investigators = new ArrayList<>();
    private final Map<UserGroup, List<User>> users = constructDefaultUserMap();
    private Accessibility accessibility = Accessibility.PRIVATE;
    private final List<Subject> subjects = new ArrayList<>();
    private final List<Subject> secondarySubjects = new ArrayList<>();
    private final List<Resource> projectResources = new ArrayList<>();
    private Extension<Project> extension;

    public Project(String id) {
        setId(id);
    }

    public Project() {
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

    public Investigator getPi() {
        return pi;
    }

    public void setPi(Investigator pi) {
        this.pi = pi;
    }

    public List<Investigator> getInvestigators() {
        return investigators;
    }

    public void setInvestigators(List<Investigator> investigators) {
        ListUtils.copyInto(investigators, this.investigators);
    }

    public Map<UserGroup, List<User>> getUsers() {
        return users;
    }

    public List<User> getOwners() {
        return users.get(UserGroups.OWNER);
    }

    public void setOwners(List<User> owners) {
        ListUtils.copyInto(owners, getOwners());
    }

    public List<User> getMembers() {
        return users.get(UserGroups.MEMBER);
    }

    public void setMembers(List<User> members) {
        ListUtils.copyInto(members, getMembers());
    }

    public List<User> getCollaborators() {
        return users.get(UserGroups.COLLABORATOR);
    }

    public void setCollaborators(List<User> collaborators) {
        ListUtils.copyInto(collaborators, getCollaborators());
    }

    public Accessibility getAccessibility() {
        return accessibility;
    }

    public void setAccessibility(Accessibility accessibility) {
        this.accessibility = accessibility;
    }

    public void setAccessibility(String accessibility) {
        setAccessibility(Accessibility.get(accessibility));
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        ListUtils.copyInto(subjects, this.subjects);
    }

    public List<Subject> getSecondarySubjects() {
        return secondarySubjects;
    }

    public void setSecondarySubjects(List<Subject> secondarySubjects) {
        ListUtils.copyInto(secondarySubjects, this.secondarySubjects);
    }

    public List<Resource> getProjectResources() {
        return projectResources;
    }

    public void setProjectResources(List<Resource> projectResources) {
        ListUtils.copyInto(projectResources, this.projectResources);
    }

    public Extension<Project> getExtension() {
        return extension;
    }

    public void setExtension(Extension<Project> extension) {
        this.extension = extension;
    }

    public Project id(String id) {
        setId(id);
        return this;
    }

    public Project randomId() {
        return id(RandomUtils.randomID());
    }

    public Project runningTitle(String runningTitle) {
        setRunningTitle(runningTitle);
        return this;
    }

    public Project title(String title) {
        setTitle(title);
        return this;
    }

    public Project description(String description) {
        setDescription(description);
        return this;
    }

    public Project keywords(List<String> keywords) {
        setKeywords(keywords);
        return this;
    }

    public Project addKeyword(String keyword) {
        keywords.add(keyword);
        return this;
    }

    public Project aliases(List<String> aliases) {
        setAliases(aliases);
        return this;
    }

    public Project addAlias(String alias) {
        aliases.add(alias);
        return this;
    }

    public Project pi(Investigator pi) {
        setPi(pi);
        return this;
    }

    public Project investigators(List<Investigator> investigators) {
        setInvestigators(investigators);
        return this;
    }

    public Project owners(List<User> owners) {
        setOwners(owners);
        return this;
    }

    public Project addOwner(User owner) {
        getOwners().add(owner);
        return this;
    }

    public Project members(List<User> members) {
        setMembers(members);
        return this;
    }

    public Project addMember(User member) {
        getMembers().add(member);
        return this;
    }

    public Project collaborators(List<User> collaborators) {
        setCollaborators(collaborators);
        return this;
    }

    public Project addCollaborator(User collaborator) {
        getCollaborators().add(collaborator);
        return this;
    }

    public Project accessibility(Accessibility accessibility) {
        setAccessibility(accessibility);
        return this;
    }

    public Project accessibility(String accessibility) {
        setAccessibility(accessibility);
        return this;
    }

    public Project subjects(List<Subject> subjects) {
        setSubjects(subjects);
        return this;
    }

    public Project secondarySubjects(List<Subject> subjects) {
        setSecondarySubjects(subjects);
        return this;
    }

    public Project addSubject(Subject subject) {
        if (!subjects.contains(subject)) subjects.add(subject);
        return this;
    }

    public Project resources(List<Resource> resources) {
        setProjectResources(resources);
        return this;
    }

    public Project addResource(Resource resource) {
        projectResources.add(resource);
        return this;
    }

    public Project extension(Extension<Project> extension) {
        setExtension(extension);
        return this;
    }

    public Project addUserGroup(UserGroup userGroup, List<User> userList) {
        final List<User> listCopy = ListUtils.copy(userList);
        users.put(userGroup, listCopy);
        return this;
    }

    private Map<UserGroup, List<User>> constructDefaultUserMap() {
        final Map<UserGroup, List<User>> userMap = new HashMap<>();
        userMap.put(UserGroups.OWNER, new ArrayList<User>());
        userMap.put(UserGroups.MEMBER, new ArrayList<User>());
        userMap.put(UserGroups.COLLABORATOR, new ArrayList<User>());
        return userMap;
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Project project = (Project) o;

        return id != null ? id.equals(project.id) : project.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

}

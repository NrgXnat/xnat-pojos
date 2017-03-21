package org.nrg.xnat.test;

import org.nrg.xnat.enums.Accessibility;
import org.nrg.xnat.pojo.XnatInvestigator;
import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.pojo.XnatUser;
import org.nrg.xnat.pojo.resources.XnatProjectResource;
import org.nrg.xnat.pojo.resources.XnatResource;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.testng.AssertJUnit.*;

public class TestXnatProject {

    @Test
    public void testDefaults() {
        final XnatProject project = new XnatProject();
        final String generatedId = project.getId();

        assertNotNull(generatedId);
        assertEquals(generatedId, project.getRunningTitle());
        assertEquals(generatedId, project.getTitle());
        assertEquals(Accessibility.PRIVATE, project.getAccessibility());
    }

    @Test
    public void testFullProject() {
        final XnatInvestigator investigator1 = new XnatInvestigator().firstname("Test").lastname("User");
        final XnatInvestigator investigator2 = new XnatInvestigator().firstname("Other").lastname("Person");
        final XnatUser userA = new XnatUser("userA");
        final XnatUser userB = new XnatUser("userB");
        final XnatUser userC = new XnatUser("userC");
        final XnatUser userD = new XnatUser("userD");

        final String id = "test_project001";
        final String runningTitle = "Test Study 001";
        final String title = "XNAT POJO Test Study 001";
        final String description = "This is part of a unit test for xnat-pojos.";
        final List<String> keywords = Arrays.asList("key1", "key2");
        final List<String> aliases = Arrays.asList("altName1", "altNameA");
        final XnatInvestigator pi = investigator1;
        final List<XnatInvestigator> investigators = Collections.singletonList(investigator2);
        final List<XnatUser> owners = Collections.singletonList(userA);
        final List<XnatUser> members = Collections.singletonList(userB);
        final List<XnatUser> collaborators = Arrays.asList(userC, userD);
        final Accessibility accessibility = Accessibility.PUBLIC;

        final XnatProject project = new XnatProject(id).runningTitle(runningTitle).title(title).description(description).keywords(keywords).aliases(aliases).
                pi(pi).investigators(investigators).owners(owners).members(members).collaborators(collaborators).accessibility(accessibility);
        assertEquals(id, project.getId());
        assertEquals(runningTitle, project.getRunningTitle());
        assertEquals(title, project.getTitle());
        assertEquals(description, project.getDescription());
        assertEquals(keywords, project.getKeywords());
        assertEquals(aliases, project.getAliases());
        assertEquals(pi, project.getPi());
        assertEquals(investigators, project.getInvestigators());
        assertEquals(owners, project.getOwners());
        assertEquals(members, project.getMembers());
        assertEquals(collaborators, project.getCollaborators());
        assertEquals(accessibility, project.getAccessibility());
        assertTrue(project.getSubjects().isEmpty());
        assertTrue(project.getProjectResources().isEmpty());

        final XnatSubject subjectA = new XnatSubject(project, "testSubjectA");
        final XnatSubject subjectB = new XnatSubject(project, "testSubjectB");
        final XnatSubject subjectC = new XnatSubject(project, "testSubjectC");
        final List<XnatSubject> subjects = Arrays.asList(subjectA, subjectB, subjectC);
        final XnatResource resourceA = new XnatProjectResource(project, "resourceA");
        final XnatResource resourceB = new XnatProjectResource(project, "resourceB");
        final List<XnatResource> resources = Arrays.asList(resourceA, resourceB);

        project.resources(Arrays.asList(resourceA, resourceB)).subjects(Arrays.asList(subjectA, subjectB, subjectC));
        assertEquals(subjects, project.getSubjects());
        assertEquals(resources, project.getProjectResources());
    }

}

package org.nrg.xnat.test;

import org.nrg.xnat.enums.Gender;
import org.nrg.xnat.enums.Handedness;
import org.nrg.xnat.pojo.XnatProject;
import org.nrg.xnat.pojo.XnatShare;
import org.nrg.xnat.pojo.XnatSubject;
import org.nrg.xnat.pojo.experiments.XnatImagingSession;
import org.nrg.xnat.pojo.experiments.XnatNonimagingAssessor;
import org.nrg.xnat.pojo.experiments.XnatSubjectAssessor;
import org.nrg.xnat.pojo.resources.XnatResource;
import org.nrg.xnat.pojo.resources.XnatSubjectResource;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.testng.AssertJUnit.*;

public class TestXnatSubject {

    @Test
    public void testDefaults() {
        final Gender gender = Gender.UNKNOWN;
        final Handedness handedness = Handedness.UNKNOWN;
        final XnatProject project = new XnatProject();

        final XnatSubject subject = new XnatSubject(project);
        final String generatedLabel = subject.getLabel();

        assertNotNull(generatedLabel);
        assertEquals(gender, subject.getGender());
        assertEquals(handedness, subject.getHandedness());
    }

    @Test
    public void testFullSubject() {
        final XnatProject project = new XnatProject();
        final XnatProject otherProject = new XnatProject();
        final XnatProject otherProject2 = new XnatProject();

        final String label = "test_subjectA";
        final Gender gender = Gender.MALE;
        final int yob = 1990;
        final Handedness handedness = Handedness.LEFT;
        final String race = "Indianapolis 500";
        final String ethnicity = "Not latino";
        final int height = 72;
        final int weight = 200;
        final String src = "src";
        final XnatSubject subject = new XnatSubject(project, label).gender(gender).yob(yob).handedness(handedness).
                race(race).ethnicity(ethnicity).height(height).weight(weight).src(src);

        assertEquals(label, subject.getLabel());
        assertEquals(gender, subject.getGender());
        assertEquals(yob, subject.getYob());
        assertEquals(handedness, subject.getHandedness());
        assertEquals(race, subject.getRace());
        assertEquals(ethnicity, subject.getEthnicity());
        assertEquals(height, subject.getHeight());
        assertEquals(weight, subject.getWeight());
        assertEquals(src, subject.getSrc());

        final XnatShare share1 = new XnatShare(otherProject, "new_label");
        final XnatShare share2 = new XnatShare(otherProject2, "new_label2");
        final List<XnatShare> shares = Arrays.asList(share1, share2);
        final XnatResource resource = new XnatSubjectResource(project, subject, "resource");
        final List<XnatResource> resources = Collections.singletonList(resource);
        final XnatSubjectAssessor session = new XnatImagingSession(project, subject);
        final XnatSubjectAssessor assessor = new XnatNonimagingAssessor(project, subject, "form1");
        final List<XnatSubjectAssessor> subjectAssessors = Arrays.asList(session, assessor);
        subject.shares(shares).resources(resources).experiments(subjectAssessors);

        assertEquals(shares, subject.getShares());
        assertEquals(resources, subject.getResources());
        assertEquals(subjectAssessors, subject.getExperiments());
    }
}

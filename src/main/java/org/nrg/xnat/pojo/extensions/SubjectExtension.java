package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.Subject;
import org.nrg.xnat.pojo.users.User;

public abstract class SubjectExtension extends Extension<Subject> {

    public SubjectExtension(Subject subject) {
        super(subject);
    }

    public abstract void create(User authUser, Project project);

}

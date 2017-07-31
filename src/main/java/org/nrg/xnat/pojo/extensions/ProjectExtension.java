package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.Project;
import org.nrg.xnat.pojo.users.User;

public abstract class ProjectExtension extends Extension<Project> {

    public ProjectExtension(Project project) {
        super(project);
    }

    public abstract void create(User authUser);

}

package org.nrg.xnat.pojo.users;

import org.nrg.xnat.enums.DataAccessLevel;
import org.nrg.xnat.pojo.DataType;

public class CollaboratorGroup extends UserGroup {

    @Override
    public String singularName() {
        return "Collaborator";
    }

    @Override
    public String pluralName() {
        return "Collaborators";
    }

    @Override
    public DataAccessLevel getAccessLevel(DataType dataType) {
        return DataAccessLevel.READ_ONLY;
    }

}

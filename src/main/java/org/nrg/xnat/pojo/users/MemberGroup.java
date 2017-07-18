package org.nrg.xnat.pojo.users;

import org.nrg.xnat.enums.DataAccessLevel;
import org.nrg.xnat.pojo.DataType;

public class MemberGroup extends UserGroup {

    @Override
    public String singularName() {
        return "Member";
    }

    @Override
    public String pluralName() {
        return "Members";
    }

    @Override
    public DataAccessLevel getAccessLevel(DataType dataType) {
        return DataAccessLevel.CREATE_AND_EDIT;
    }

}

package org.nrg.xnat.pojo.users;

import org.nrg.xnat.enums.DataAccessLevel;
import org.nrg.xnat.pojo.DataType;

public class OwnerGroup extends UserGroup {

    @Override
    public String singularName() {
        return "Owner";
    }

    @Override
    public String pluralName() {
        return "Owners";
    }

    @Override
    public DataAccessLevel getAccessLevel(DataType dataType) {
        return DataAccessLevel.ALL;
    }

}

package org.nrg.xnat.pojo.users;

import org.nrg.xnat.enums.DataAccessLevel;
import org.nrg.xnat.pojo.DataType;

import java.util.HashMap;
import java.util.Map;

public abstract class UserGroup {

    public abstract String singularName();
    public abstract String pluralName();

    protected final Map<DataType, DataAccessLevel> accessLevelMap = new HashMap<>();

    public DataAccessLevel getAccessLevel(DataType dataType) {
        return accessLevelMap.get(dataType);
    }

}

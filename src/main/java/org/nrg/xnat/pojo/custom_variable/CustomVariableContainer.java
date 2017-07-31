package org.nrg.xnat.pojo.custom_variable;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.Extensible;
import org.nrg.xnat.util.MapUtils;

import java.util.HashMap;
import java.util.Map;

public abstract class CustomVariableContainer<X extends Extensible<X>> extends Extensible<X> {

    public CustomVariableContainer(Extension<X> extension) {
        super(extension);
    }

    public CustomVariableContainer() {
        super(null);
    }

    private final Map<CustomVariableSet, Map<CustomVariable, Object>> customVariables = new HashMap<>();

    public Map<CustomVariableSet, Map<CustomVariable, Object>> getCustomVariables() {
        return customVariables;
    }

    public void setCustomVariables(Map<CustomVariableSet, Map<CustomVariable, Object>> customVariables) {
        MapUtils.copyInto(customVariables, this.customVariables);
    }

    public void addCustomVariableSet(CustomVariableSet variableSet, Map<CustomVariable, Object> variables) {
        customVariables.put(variableSet, variables);
    }

}

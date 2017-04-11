package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.Extension;
import org.nrg.xnat.pojo.AnonScript;

public abstract class AnonScriptExtension implements Extension<AnonScript> {

    public abstract String readScript();

}

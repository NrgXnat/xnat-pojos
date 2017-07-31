package org.nrg.xnat.pojo.extensions;

import org.nrg.xnat.pojo.Extension;
import org.nrg.xnat.pojo.resources.ResourceFile;

import java.io.File;

public abstract class ResourceFileExtension extends Extension<ResourceFile> {

    public ResourceFileExtension(ResourceFile resourceFile) {
        super(resourceFile);
    }

    public abstract File getJavaFile();

}

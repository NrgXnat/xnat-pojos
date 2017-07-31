package org.nrg.xnat.pojo;

import org.nrg.xnat.enums.DicomEditVersion;
import org.nrg.xnat.pojo.extensions.AnonScriptExtension;

public class AnonScript extends Extensible<AnonScript> {

    private String contents;
    private DicomEditVersion version;

    public AnonScript(String contents, DicomEditVersion version) {
        this.contents = contents;
        this.version = version;
    }

    public AnonScript() {}

    public String getContents() {
        if (contents != null) return contents; // cache contents

        if (getExtension() == null) {
            throw new RuntimeException("You must either provide contents for an anon script, or extend AnonScriptExtension.class and provide a way to read a script in.");
        }
        contents = getExtension().readScript();
        return contents;
    }

    public void setContents(String contents) {
        this.contents = contents;
    }

    public DicomEditVersion getVersion() {
        return version;
    }

    public void setVersion(DicomEditVersion version) {
        this.version = version;
    }

    public AnonScriptExtension getExtension() {
        return (AnonScriptExtension) super.getExtension();
    }

    public void setExtension(AnonScriptExtension extension) {
        super.setExtension(extension);
    }

    public AnonScript contents(String contents) {
        setContents(contents);
        return this;
    }

    public AnonScript version(DicomEditVersion version) {
        setVersion(version);
        return this;
    }

    public AnonScript extension(AnonScriptExtension extension) {
        setExtension(extension);
        return this;
    }

}

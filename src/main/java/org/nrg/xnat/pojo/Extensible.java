package org.nrg.xnat.pojo;

public abstract class Extensible<X extends Extensible<X>> {

    private Extension<X> extension;

    public Extensible(Extension<X> extension) {
        setExtension(extension);
    }

    public Extensible() {
        this(null);
    }

    protected void setExtension(Extension<X> extension) {
        this.extension = extension;
        if (extension != null && extension.getParentObject() == null) {
            extension.setParentObject(this);
        }
    }

    public Extension<X> getExtension() {
        return extension;
    }

}

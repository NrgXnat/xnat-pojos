package org.nrg.xnat.pojo;

public abstract class Extension<X extends Extensible<X>> {

    private X parentObject;

    public Extension(X parentObject) {
        setParentObject(parentObject);
    }

    public Extension() {
        this(null);
    }

    public void setParentObject(Extensible<X> parentObject) {
        this.parentObject = (X)parentObject;
        if (parentObject != null && parentObject.getExtension() == null) {
            parentObject.setExtension(this);
        }
    }

    public X getParentObject() {
        return parentObject;
    }

}

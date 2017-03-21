package org.nrg.xnat.pojo.resources;

public class XnatResourceFile {

    private String name;
    private XnatResource resourceFolder;
    private boolean unzip = false;
    private String content;

    public XnatResourceFile(XnatResource resourceFolder, String name) {
        this.resourceFolder = resourceFolder;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public XnatResource getResourceFolder() {
        return resourceFolder;
    }

    public void setResourceFolder(XnatResource resourceFolder) {
        this.resourceFolder = resourceFolder;
    }

    public boolean isUnzip() {
        return unzip;
    }

    public void setUnzip(boolean unzip) {
        this.unzip = unzip;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}

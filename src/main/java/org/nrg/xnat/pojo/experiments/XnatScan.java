package org.nrg.xnat.pojo.experiments;

import org.nrg.xnat.pojo.resources.XnatResource;
import org.nrg.xnat.util.ListUtils;

import java.util.ArrayList;
import java.util.List;

public class XnatScan {

    private XnatImagingSession session;
    private String id;
    private String xsiType;
    private String seriesDescription;
    private String type;
    private String note;
    private String quality = "usable";
    private final List<XnatResource> scanResources = new ArrayList<>();

    public XnatScan(XnatImagingSession session, String id) {
        this.session = session;
        this.id = id;
    }

    public XnatImagingSession getSession() {
        return session;
    }

    public void setSession(XnatImagingSession session) {
        this.session = session;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getXsiType() {
        return xsiType;
    }

    public void setXsiType(String xsiType) {
        this.xsiType = xsiType;
    }

    public String getSeriesDescription() {
        return seriesDescription;
    }

    public void setSeriesDescription(String seriesDescription) {
        this.seriesDescription = seriesDescription;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public List<XnatResource> getScanResources() {
        return scanResources;
    }

    public void setScanResources(List<XnatResource> scanResources) {
        ListUtils.copyInto(scanResources, this.scanResources);
    }

    public XnatScan session(XnatImagingSession session) {
        setSession(session);
        return this;
    }

    public XnatScan id(String id) {
        setId(id);
        return this;
    }

    public XnatScan xsiType(String xsiType) {
        setXsiType(xsiType);
        return this;
    }

    public XnatScan seriesDescription(String seriesDescription) {
        setSeriesDescription(seriesDescription);
        return this;
    }

    public XnatScan type(String type) {
        setType(type);
        return this;
    }

    public XnatScan note(String note) {
        setNote(note);
        return this;
    }

    public XnatScan quality(String quality) {
        setQuality(quality);
        return this;
    }

    public XnatScan scanResources(List<XnatResource> scanResources) {
        setScanResources(scanResources);
        return this;
    }

    public XnatScan addResource(XnatResource resource) {
        scanResources.add(resource);
        return this;
    }

    @Override
    public String toString() {
        return id;
    }
}

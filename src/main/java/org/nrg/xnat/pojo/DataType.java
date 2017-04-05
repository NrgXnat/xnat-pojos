package org.nrg.xnat.pojo;

public class DataType {

    public static final DataType MR_SESSION = new DataType("mr");
    public static final DataType PET_SESSION = new DataType("pet");
    public static final DataType CT_SESSION = new DataType("ct");

    private String xsiType;
    private String code;
    private String singularName;
    private String pluralName;

    public DataType(String xsiType, String code, String singularName, String pluralName) {
        this.xsiType = xsiType;
        this.code = code;
        this.singularName = singularName;
        this.pluralName = pluralName;
    }

    public DataType(String sessionCode) {
        this(String.format("xnat:%sSessionData", sessionCode.toLowerCase()), sessionCode.toUpperCase(), String.format("%s Session", sessionCode.toUpperCase()), String.format("%s Sessions", sessionCode.toUpperCase()));
    }

    public DataType() {}

    public String getXsiType() {
        return xsiType;
    }

    public void setXsiType(String xsiType) {
        this.xsiType = xsiType;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSingularName() {
        return singularName;
    }

    public void setSingularName(String singularName) {
        this.singularName = singularName;
    }

    public String getPluralName() {
        return (pluralName == null) ? singularName + "s" : pluralName;
    }

    public void setPluralName(String pluralName) {
        this.pluralName = pluralName;
    }

    public DataType xsiType(String xsiType) {
        setXsiType(xsiType);
        return this;
    }

    public DataType code(String code) {
        setCode(code);
        return this;
    }

    public DataType singularName(String singularName) {
        setSingularName(singularName);
        return this;
    }

    public DataType pluralName(String pluralName) {
        setPluralName(pluralName);
        return this;
    }

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootFieldAndClass.java

package soot.jimple.infoflow.data;

import soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType;

public class SootFieldAndClass
{

    public SootFieldAndClass(String fieldName, String className, String fieldType, SourceSinkType sourceSinkType)
    {
        this.sourceSinkType = SourceSinkType.Undefined;
        hashCode = 0;
        signature = null;
        this.fieldName = fieldName;
        this.className = className;
        this.fieldType = fieldType;
        this.sourceSinkType = sourceSinkType;
    }

    public String getFieldName()
    {
        return fieldName;
    }

    public String getClassName()
    {
        return className;
    }

    public String getFieldType()
    {
        return fieldType;
    }

    public SourceSinkType getSourceSinkType()
    {
        return sourceSinkType;
    }

    public void setSourceSinkType(SourceSinkType sourceSinkType)
    {
        this.sourceSinkType = sourceSinkType;
    }

    public Boolean getStatic()
    {
        return isStatic;
    }

    public void setStatic(Boolean aStatic)
    {
        isStatic = aStatic;
    }

    public String getSignature()
    {
        if(signature != null)
            return signature;
        StringBuilder sb = new StringBuilder(10 + className.length() + fieldType.length() + fieldName.length());
        sb.append("<");
        sb.append(className);
        sb.append(": ");
        if(!fieldType.isEmpty())
        {
            sb.append(fieldType);
            sb.append(" ");
        }
        sb.append(fieldName);
        sb.append(">");
        signature = sb.toString();
        return signature;
    }

    public void setSignature(String signature)
    {
        this.signature = signature;
    }

    public int getHashCode()
    {
        return hashCode;
    }

    public int hashCode()
    {
        if(hashCode == 0)
            hashCode = fieldName.hashCode() + className.hashCode() * 5;
        return hashCode;
    }

    public boolean equals(Object another)
    {
        if(!(another instanceof SootFieldAndClass))
            return false;
        SootFieldAndClass otherMethod = (SootFieldAndClass)another;
        if(!fieldName.equals(otherMethod.fieldName))
            return false;
        if(!className.equals(otherMethod.className))
            return false;
        return fieldType.equals(otherMethod.fieldType);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(className);
        sb.append(": ");
        sb.append(fieldType);
        sb.append(" ");
        sb.append(fieldName);
        sb.append(">");
        return sb.toString();
    }

    private final String fieldName;
    private final String className;
    private final String fieldType;
    private Boolean isStatic;
    private SourceSinkType sourceSinkType;
    private int hashCode;
    private String signature;
}

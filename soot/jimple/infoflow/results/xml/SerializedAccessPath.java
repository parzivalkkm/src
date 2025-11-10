// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializedAccessPath.java

package soot.jimple.infoflow.results.xml;

import java.util.Arrays;

public class SerializedAccessPath
{

    SerializedAccessPath(String base, String baseType, boolean taintSubFields, String fields[], String types[])
    {
        this.base = base;
        this.baseType = baseType;
        this.taintSubFields = taintSubFields;
        this.fields = fields;
        this.types = types;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (base != null ? base.hashCode() : 0);
        result = 31 * result + (baseType != null ? baseType.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(fields);
        result = 31 * result + (taintSubFields ? 1231 : '\u04D5');
        result = 31 * result + Arrays.hashCode(types);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        SerializedAccessPath other = (SerializedAccessPath)obj;
        if(base == null)
        {
            if(other.base != null)
                return false;
        } else
        if(!base.equals(other.base))
            return false;
        if(baseType == null)
        {
            if(other.baseType != null)
                return false;
        } else
        if(!baseType.equals(other.baseType))
            return false;
        if(!Arrays.equals(fields, other.fields))
            return false;
        if(taintSubFields != other.taintSubFields)
            return false;
        return Arrays.equals(types, other.types);
    }

    public String getBase()
    {
        return base;
    }

    public String getBaseType()
    {
        return baseType;
    }

    public boolean getTaintSubFields()
    {
        return taintSubFields;
    }

    public String[] getFields()
    {
        return fields;
    }

    public String[] getTypes()
    {
        return types;
    }

    private final String base;
    private final String baseType;
    private final boolean taintSubFields;
    private final String fields[];
    private final String types[];
}

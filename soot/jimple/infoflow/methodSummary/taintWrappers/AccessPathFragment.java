// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathFragment.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import java.util.Arrays;
import soot.SootField;
import soot.Type;
import soot.jimple.infoflow.data.AccessPath;

public class AccessPathFragment
{

    public AccessPathFragment(String fields[], String fieldTypes[])
    {
        this.fields = fields;
        this.fieldTypes = fieldTypes;
        if(fields != null && fieldTypes != null && fields.length != fieldTypes.length)
            throw new RuntimeException("Access path array and type array must be of equal length");
        else
            return;
    }

    public AccessPathFragment(SootField fields[], Type fieldTypes[])
    {
        this(fieldArrayToStringArray(fields), typeArrayToStringArray(fieldTypes));
    }

    public AccessPathFragment(AccessPath accessPath)
    {
        this(accessPath.getFields(), accessPath.getFieldTypes());
    }

    private static String[] fieldArrayToStringArray(SootField fields[])
    {
        if(fields == null)
            return null;
        String stringFields[] = new String[fields.length];
        for(int i = 0; i < fields.length; i++)
            stringFields[i] = fields[i].toString();

        return stringFields;
    }

    private static String[] typeArrayToStringArray(Type types[])
    {
        if(types == null)
            return null;
        String stringTypes[] = new String[types.length];
        for(int i = 0; i < types.length; i++)
            stringTypes[i] = types[i].toString();

        return stringTypes;
    }

    public int length()
    {
        return fields != null ? fields.length : 0;
    }

    public String[] getFields()
    {
        return fields;
    }

    public String[] getFieldTypes()
    {
        return fieldTypes;
    }

    public String getLastFieldName()
    {
        if(fields == null || fields.length == 0)
            return null;
        else
            return fields[fields.length - 1];
    }

    public String getFirstFieldName()
    {
        if(fields == null || fields.length == 0)
            return null;
        else
            return fields[0];
    }

    public String getLastFieldType()
    {
        if(fieldTypes == null || fieldTypes.length == 0)
            return null;
        else
            return fieldTypes[fieldTypes.length - 1];
    }

    public String getFirstFieldType()
    {
        if(fieldTypes == null || fieldTypes.length == 0)
            return null;
        else
            return fieldTypes[0];
    }

    public boolean isEmpty()
    {
        return fields == null || fields.length == 0;
    }

    public AccessPathFragment append(AccessPathFragment toAppend)
    {
        if(toAppend == null || toAppend.isEmpty())
            if(isEmpty())
                return null;
            else
                return this;
        if(isEmpty())
        {
            return toAppend;
        } else
        {
            String toAppendFields[] = toAppend.getFields();
            String toAppendFieldTypes[] = toAppend.getFieldTypes();
            String appendedFields[] = new String[fields.length + toAppendFields.length];
            System.arraycopy(fields, 0, appendedFields, 0, fields.length);
            System.arraycopy(toAppendFields, 0, appendedFields, fields.length, toAppendFields.length);
            String appendedTypes[] = new String[fieldTypes.length + toAppendFieldTypes.length];
            System.arraycopy(fieldTypes, 0, appendedTypes, 0, fieldTypes.length);
            System.arraycopy(toAppendFieldTypes, 0, appendedTypes, fieldTypes.length, toAppendFieldTypes.length);
            return new AccessPathFragment(appendedFields, appendedTypes);
        }
    }

    public AccessPathFragment updateFieldType(int idx, String fieldType)
    {
        String newFieldTypes[] = (String[])Arrays.copyOf(fieldTypes, fieldTypes.length);
        newFieldTypes[idx] = fieldType;
        return new AccessPathFragment(fields, newFieldTypes);
    }

    public String getField(int idx)
    {
        if(idx < 0 || idx >= fields.length)
            return null;
        else
            return fields[idx];
    }

    public AccessPathFragment prefix(int length)
    {
        if(length < 0)
            return this;
        if(length() <= length)
        {
            return this;
        } else
        {
            String newFields[] = new String[length];
            String newFieldTypes[] = new String[length];
            System.arraycopy(fields, 0, newFields, 0, length);
            System.arraycopy(fieldTypes, 0, newFieldTypes, 0, length);
            return new AccessPathFragment(newFields, newFieldTypes);
        }
    }

    public String toString()
    {
        return fields != null ? Arrays.toString(fields) : "<null>";
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(fieldTypes);
        result = 31 * result + Arrays.hashCode(fields);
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
        AccessPathFragment other = (AccessPathFragment)obj;
        if(!Arrays.equals(fieldTypes, other.fieldTypes))
            return false;
        return Arrays.equals(fields, other.fields);
    }

    public static String toString(AccessPathFragment accessPath)
    {
        return accessPath.fields != null ? Arrays.toString(accessPath.fields) : "";
    }

    public static AccessPathFragment append(AccessPathFragment accessPath, AccessPathFragment suffix)
    {
        if(accessPath == null)
            return suffix;
        if(suffix == null)
            return accessPath;
        else
            return accessPath.append(suffix);
    }

    private final String fields[];
    private final String fieldTypes[];
}

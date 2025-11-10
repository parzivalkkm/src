// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPath.java

package soot.jimple.infoflow.data;

import java.util.Arrays;
import soot.*;
import soot.jimple.*;

public class AccessPath
    implements Cloneable
{
    public static final class ArrayTaintType extends Enum
    {

        public static ArrayTaintType[] values()
        {
            return (ArrayTaintType[])$VALUES.clone();
        }

        public static ArrayTaintType valueOf(String name)
        {
            return (ArrayTaintType)Enum.valueOf(soot/jimple/infoflow/data/AccessPath$ArrayTaintType, name);
        }

        public static final ArrayTaintType Contents;
        public static final ArrayTaintType Length;
        public static final ArrayTaintType ContentsAndLength;
        private static final ArrayTaintType $VALUES[];

        static 
        {
            Contents = new ArrayTaintType("Contents", 0);
            Length = new ArrayTaintType("Length", 1);
            ContentsAndLength = new ArrayTaintType("ContentsAndLength", 2);
            $VALUES = (new ArrayTaintType[] {
                Contents, Length, ContentsAndLength
            });
        }

        private ArrayTaintType(String s, int i)
        {
            super(s, i);
        }
    }


    private AccessPath()
    {
        hashCode = 0;
        value = null;
        fields = null;
        baseType = null;
        fieldTypes = null;
        taintSubFields = true;
        cutOffApproximation = false;
        arrayTaintType = ArrayTaintType.ContentsAndLength;
        canHaveImmutableAliases = false;
    }

    AccessPath(Local val, SootField appendingFields[], Type valType, Type appendingFieldTypes[], boolean taintSubFields, boolean isCutOffApproximation, ArrayTaintType arrayTaintType, 
            boolean canHaveImmutableAliases)
    {
        hashCode = 0;
        value = val;
        fields = appendingFields;
        baseType = valType;
        fieldTypes = appendingFieldTypes;
        this.taintSubFields = taintSubFields;
        cutOffApproximation = isCutOffApproximation;
        this.arrayTaintType = arrayTaintType;
        this.canHaveImmutableAliases = canHaveImmutableAliases;
    }

    public static boolean canContainValue(Value val)
    {
        if(val == null)
            return false;
        else
            return (val instanceof Local) || (val instanceof InstanceFieldRef) || (val instanceof StaticFieldRef) || (val instanceof ArrayRef);
    }

    public Local getPlainValue()
    {
        return value;
    }

    public Value getCompleteValue()
    {
        SootField f = getFirstField();
        if(value == null)
            if(f == null)
                return null;
            else
                return Jimple.v().newStaticFieldRef(f.makeRef());
        if(f == null)
            return value;
        else
            return Jimple.v().newInstanceFieldRef(value, f.makeRef());
    }

    public SootField getLastField()
    {
        if(fields == null || fields.length == 0)
            return null;
        else
            return fields[fields.length - 1];
    }

    public Type getLastFieldType()
    {
        if(fieldTypes == null || fieldTypes.length == 0)
            return baseType;
        else
            return fieldTypes[fieldTypes.length - 1];
    }

    public SootField getFirstField()
    {
        if(fields == null || fields.length == 0)
            return null;
        else
            return fields[0];
    }

    public boolean firstFieldMatches(SootField field)
    {
        if(fields == null || fields.length == 0)
            return false;
        return field == fields[0];
    }

    public Type getFirstFieldType()
    {
        if(fieldTypes == null || fieldTypes.length == 0)
            return null;
        else
            return fieldTypes[0];
    }

    public SootField[] getFields()
    {
        return fields;
    }

    public Type[] getFieldTypes()
    {
        return fieldTypes;
    }

    public int getFieldCount()
    {
        return fields != null ? fields.length : 0;
    }

    public int hashCode()
    {
        if(hashCode != 0)
        {
            return hashCode;
        } else
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (value != null ? value.hashCode() : 0);
            result = 31 * result + (baseType != null ? baseType.hashCode() : 0);
            result = 31 * result + (fields != null ? Arrays.hashCode(fields) : 0);
            result = 31 * result + (fieldTypes != null ? Arrays.hashCode(fieldTypes) : 0);
            result = 31 * result + (taintSubFields ? 1 : 0);
            result = 31 * result + arrayTaintType.hashCode();
            result = 31 * result + (canHaveImmutableAliases ? 1 : 0);
            hashCode = result;
            return hashCode;
        }
    }

    public int getHashCode()
    {
        return hashCode;
    }

    public boolean equals(Object obj)
    {
        if(obj == this || super.equals(obj))
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        AccessPath other = (AccessPath)obj;
        if(hashCode != 0 && other.hashCode != 0 && hashCode != other.hashCode)
            return false;
        if(value == null)
        {
            if(other.value != null)
                return false;
        } else
        if(!value.equals(other.value))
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
        if(!Arrays.equals(fieldTypes, other.fieldTypes))
            return false;
        if(taintSubFields != other.taintSubFields)
            return false;
        if(arrayTaintType != other.arrayTaintType)
            return false;
        if(canHaveImmutableAliases != other.canHaveImmutableAliases)
            return false;
        if(!$assertionsDisabled && hashCode() != obj.hashCode())
            throw new AssertionError();
        else
            return true;
    }

    public boolean isStaticFieldRef()
    {
        return value == null && fields != null && fields.length > 0;
    }

    public boolean isInstanceFieldRef()
    {
        return value != null && fields != null && fields.length > 0;
    }

    public boolean isFieldRef()
    {
        return fields != null && fields.length > 0;
    }

    public boolean isLocal()
    {
        return value != null && (value instanceof Local) && (fields == null || fields.length == 0);
    }

    public String toString()
    {
        String str = "";
        if(value != null)
            str = (new StringBuilder()).append(str).append(value.toString()).append("(").append(value.getType()).append(")").toString();
        if(fields != null)
        {
            for(int i = 0; i < fields.length; i++)
            {
                if(fields[i] == null)
                    continue;
                if(!str.isEmpty())
                    str = (new StringBuilder()).append(str).append(" ").toString();
                str = (new StringBuilder()).append(str).append(fields[i]).toString();
            }

        }
        if(taintSubFields)
            str = (new StringBuilder()).append(str).append(" *").toString();
        if(arrayTaintType == ArrayTaintType.ContentsAndLength)
            str = (new StringBuilder()).append(str).append(" <+length>").toString();
        else
        if(arrayTaintType == ArrayTaintType.Length)
            str = (new StringBuilder()).append(str).append(" <length>").toString();
        return str;
    }

    public AccessPath clone()
    {
        if(this == emptyAccessPath)
            return this;
        AccessPath a = new AccessPath(value, fields, baseType, fieldTypes, taintSubFields, cutOffApproximation, arrayTaintType, canHaveImmutableAliases);
        if(!$assertionsDisabled && !a.equals(this))
            throw new AssertionError();
        else
            return a;
    }

    public static AccessPath getEmptyAccessPath()
    {
        return emptyAccessPath;
    }

    public boolean isEmpty()
    {
        return value == null && (fields == null || fields.length == 0);
    }

    public boolean entails(AccessPath a2)
    {
        if(isEmpty() || a2.isEmpty())
            return false;
        if(value != null && a2.value == null || value == null && a2.value != null)
            return false;
        if(value != null && !value.equals(a2.value))
            return false;
        if(fields != null && a2.fields != null)
        {
            if(fields.length > a2.fields.length)
                return false;
            for(int i = 0; i < fields.length; i++)
                if(!fields[i].equals(a2.fields[i]))
                    return false;

        }
        return true;
    }

    public AccessPath dropLastField()
    {
        if(fields == null || fields.length == 0)
            return this;
        SootField newFields[];
        Type newTypes[];
        if(fields.length > 1)
        {
            newFields = new SootField[fields.length - 1];
            System.arraycopy(fields, 0, newFields, 0, fields.length - 1);
            newTypes = new Type[fields.length - 1];
            System.arraycopy(fieldTypes, 0, newTypes, 0, fields.length - 1);
        } else
        {
            newFields = null;
            newTypes = null;
        }
        return new AccessPath(value, newFields, baseType, newTypes, taintSubFields, cutOffApproximation, arrayTaintType, canHaveImmutableAliases);
    }

    public Type getBaseType()
    {
        return baseType;
    }

    public boolean getTaintSubFields()
    {
        return taintSubFields;
    }

    public boolean isCutOffApproximation()
    {
        return cutOffApproximation;
    }

    public ArrayTaintType getArrayTaintType()
    {
        return arrayTaintType;
    }

    public boolean startsWith(Value val)
    {
        if(!canContainValue(val))
            return false;
        if((val instanceof Local) && value == val)
            return true;
        if(val instanceof StaticFieldRef)
            return value == null && fields != null && fields.length > 0 && fields[0] == ((StaticFieldRef)val).getField();
        if(val instanceof InstanceFieldRef)
        {
            InstanceFieldRef iref = (InstanceFieldRef)val;
            return value == iref.getBase() && fields != null && fields.length > 0 && fields[0] == iref.getField();
        } else
        {
            return false;
        }
    }

    public boolean getCanHaveImmutableAliases()
    {
        return canHaveImmutableAliases;
    }

    static AccessPath getZeroAccessPath()
    {
        if(zeroAccessPath == null)
            zeroAccessPath = new AccessPath(Jimple.v().newLocal("zero", NullType.v()), null, NullType.v(), null, false, false, ArrayTaintType.ContentsAndLength, false);
        return zeroAccessPath;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static AccessPath zeroAccessPath = null;
    private final Local value;
    private final SootField fields[];
    private final Type baseType;
    private final Type fieldTypes[];
    private final boolean taintSubFields;
    private final boolean cutOffApproximation;
    private final ArrayTaintType arrayTaintType;
    private final boolean canHaveImmutableAliases;
    private int hashCode;
    private static final AccessPath emptyAccessPath = new AccessPath();
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/AccessPath.desiredAssertionStatus();

}

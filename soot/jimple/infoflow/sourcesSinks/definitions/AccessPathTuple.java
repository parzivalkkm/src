// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathTuple.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;
import soot.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.data.AccessPathFactory;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ImmutableAccessPathTuple, InvalidAccessPathException, SourceSinkType

public class AccessPathTuple
{

    AccessPathTuple(String fields[], String fieldTypes[], SourceSinkType sinkSource)
    {
        this(null, fields, fieldTypes, sinkSource);
    }

    AccessPathTuple(String baseType, String fields[], String fieldTypes[], SourceSinkType sinkSource)
    {
        hashCode = 0;
        this.baseType = baseType;
        this.fields = fields;
        this.fieldTypes = fieldTypes;
        this.sinkSource = sinkSource;
    }

    AccessPathTuple(AccessPathTuple original)
    {
        hashCode = 0;
        baseType = original.baseType;
        fields = original.fields;
        fieldTypes = original.fields;
        sinkSource = original.sinkSource;
        description = original.description;
    }

    public static AccessPathTuple create(boolean isSource, boolean isSink)
    {
        return fromPathElements((String[])null, (String[])null, isSource, isSink);
    }

    public static AccessPathTuple fromPathElements(List fields, List fieldTypes, boolean isSource, boolean isSink)
    {
        String fieldArray[] = fields != null && !fields.isEmpty() ? (String[])fields.toArray(new String[fields.size()]) : null;
        String fieldTypeArray[] = fieldTypes != null && !fieldTypes.isEmpty() ? (String[])fieldTypes.toArray(new String[fieldTypes.size()]) : null;
        return fromPathElements(fieldArray, fieldTypeArray, isSource, isSink);
    }

    public static AccessPathTuple fromPathElements(List fields, List fieldTypes, SourceSinkType sourceSinkType)
    {
        return fromPathElements(((String) (null)), fields, fieldTypes, sourceSinkType);
    }

    public static AccessPathTuple fromPathElements(String field, String fieldType, SourceSinkType sourceSinkType)
    {
        return fromPathElements(((String) (null)), field, fieldType, sourceSinkType);
    }

    public static AccessPathTuple fromPathElements(String baseType, String field, String fieldType, SourceSinkType sourceSinkType)
    {
        return fromPathElements(baseType, Collections.singletonList(field), Collections.singletonList(fieldType), sourceSinkType);
    }

    public static AccessPathTuple fromPathElements(String baseType, List fields, List fieldTypes, SourceSinkType sourceSinkType)
    {
        String fieldArray[] = fields != null && !fields.isEmpty() ? (String[])fields.toArray(new String[fields.size()]) : null;
        String fieldTypeArray[] = fieldTypes != null && !fieldTypes.isEmpty() ? (String[])fieldTypes.toArray(new String[fieldTypes.size()]) : null;
        return new AccessPathTuple(baseType, fieldArray, fieldTypeArray, sourceSinkType);
    }

    public static AccessPathTuple fromPathElements(String fields[], String fieldTypes[], boolean isSource, boolean isSink)
    {
        return new AccessPathTuple(fields, fieldTypes, SourceSinkType.fromFlags(isSink, isSource));
    }

    public static AccessPathTuple fromPathElements(String baseType, String fields[], String fieldTypes[], boolean isSource, boolean isSink)
    {
        return new AccessPathTuple(baseType, fields, fieldTypes, SourceSinkType.fromFlags(isSink, isSource));
    }

    public String getBaseType()
    {
        return baseType;
    }

    public String[] getFields()
    {
        return fields;
    }

    public String[] getFieldTypes()
    {
        return fieldTypes;
    }

    public SourceSinkType getSourceSinkType()
    {
        return sinkSource;
    }

    public static AccessPathTuple getBlankSourceTuple()
    {
        if(SOURCE_TUPLE == null)
            SOURCE_TUPLE = new ImmutableAccessPathTuple(create(true, false));
        return SOURCE_TUPLE;
    }

    public static AccessPathTuple getBlankSinkTuple()
    {
        if(SINK_TUPLE == null)
            SINK_TUPLE = new ImmutableAccessPathTuple(create(false, true));
        return SINK_TUPLE;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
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
            result = 31 * result + (baseType != null ? baseType.hashCode() : 0);
            result = 31 * result + (description != null ? description.hashCode() : 0);
            result = 31 * result + Arrays.hashCode(fieldTypes);
            result = 31 * result + Arrays.hashCode(fields);
            result = 31 * result + (sinkSource != null ? sinkSource.hashCode() : 0);
            hashCode = result;
            return result;
        }
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AccessPathTuple other = (AccessPathTuple)obj;
        if(baseType == null)
        {
            if(other.baseType != null)
                return false;
        } else
        if(!baseType.equals(other.baseType))
            return false;
        if(description == null)
        {
            if(other.description != null)
                return false;
        } else
        if(!description.equals(other.description))
            return false;
        if(!Arrays.equals(fieldTypes, other.fieldTypes))
            return false;
        if(!Arrays.equals(fields, other.fields))
            return false;
        return sinkSource == other.sinkSource;
    }

    public AccessPathTuple simplify()
    {
        AccessPathTuple blankSource = getBlankSourceTuple();
        AccessPathTuple blankSink = getBlankSinkTuple();
        if(equals(blankSource))
            return blankSource;
        if(equals(blankSink))
            return blankSink;
        else
            return this;
    }

    public AccessPath toAccessPath(Value baseVal, InfoflowManager manager, boolean canHaveImmutableAliases)
    {
        if((baseVal.getType() instanceof PrimType) || this.fields == null || this.fields.length == 0)
            return manager.getAccessPathFactory().createAccessPath(baseVal, null, null, null, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength, canHaveImmutableAliases);
        RefType baseType = this.baseType != null && !this.baseType.isEmpty() ? RefType.v(this.baseType) : null;
        SootClass baseClass = baseType != null ? baseType.getSootClass() : ((RefType)baseVal.getType()).getSootClass();
        SootField fields[] = new SootField[this.fields.length];
        for(int i = 0; i < fields.length; i++)
        {
            String fieldName = this.fields[i];
            Type lastFieldType = ((Type) (i != 0 ? TypeUtils.getTypeFromString(fieldTypes[i - 1]) : ((Type) (baseClass.getType()))));
            if(!(lastFieldType instanceof RefType))
                throw new InvalidAccessPathException(String.format("Type %s cannot have fields (requested: %s)", new Object[] {
                    lastFieldType.toString(), fieldName
                }));
            SootClass lastFieldClass = ((RefType)lastFieldType).getSootClass();
            Type fieldType = TypeUtils.getTypeFromString(fieldTypes[i]);
            SootField fld = lastFieldClass.getFieldUnsafe(fieldName, fieldType);
            if(fld == null)
                synchronized(lastFieldClass)
                {
                    fld = lastFieldClass.getFieldUnsafe(fieldName, fieldType);
                    if(fld == null)
                    {
                        SootField f = Scene.v().makeSootField(fieldName, fieldType, 0);
                        f.setPhantom(true);
                        fld = lastFieldClass.getOrAddField(f);
                    }
                }
            if(fld == null)
                return null;
            fields[i] = fld;
        }

        return manager.getAccessPathFactory().createAccessPath(baseVal, fields, baseType, null, true, false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.ContentsAndLength, canHaveImmutableAliases);
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        if(fields != null && fields.length > 0)
        {
            for(int i = 0; i < fields.length; i++)
            {
                if(i > 0)
                    sb.append(".");
                sb.append(fields[i]);
            }

        } else
        {
            sb.append("<empty>");
        }
        if(description != null && !description.isEmpty())
        {
            sb.append(" (");
            sb.append(description);
            sb.append(")");
        }
        return sb.toString();
    }

    private final String baseType;
    private final String fields[];
    private final String fieldTypes[];
    private final SourceSinkType sinkSource;
    private String description;
    private int hashCode;
    private static AccessPathTuple SOURCE_TUPLE;
    private static AccessPathTuple SINK_TUPLE;
}

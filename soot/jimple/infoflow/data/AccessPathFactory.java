// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathFactory.java

package soot.jimple.infoflow.data;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.data:
//            AccessPath

public class AccessPathFactory
{
    public static class BasePair
    {

        public SootField[] getFields()
        {
            return fields;
        }

        public Type[] getTypes()
        {
            return types;
        }

        public int hashCode()
        {
            if(hashCode == 0)
            {
                int prime = 31;
                int result = 1;
                result = 31 * result + Arrays.hashCode(fields);
                result = 31 * result + Arrays.hashCode(types);
                hashCode = result;
            }
            return hashCode;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            BasePair other = (BasePair)obj;
            if(!Arrays.equals(fields, other.fields))
                return false;
            return Arrays.equals(types, other.types);
        }

        public String toString()
        {
            return Arrays.toString(fields);
        }

        private final SootField fields[];
        private final Type types[];
        private int hashCode;

        private BasePair(SootField fields[], Type types[])
        {
            hashCode = 0;
            this.fields = fields;
            this.types = types;
            if(fields == null || fields.length == 0)
                throw new RuntimeException("A base must contain at least one field");
            else
                return;
        }

    }


    public AccessPathFactory(InfoflowConfiguration config)
    {
        baseRegister = new MyConcurrentHashMap();
        this.config = config;
    }

    public AccessPath createAccessPath(Value val, boolean taintSubFields)
    {
        return createAccessPath(val, (SootField[])null, null, (Type[])null, taintSubFields, false, true, AccessPath.ArrayTaintType.ContentsAndLength);
    }

    public AccessPath createAccessPath(Value val, Type valType, boolean taintSubFields, AccessPath.ArrayTaintType arrayTaintType)
    {
        return createAccessPath(val, null, valType, null, taintSubFields, false, true, arrayTaintType);
    }

    public AccessPath createAccessPath(Value val, SootField appendingFields[], boolean taintSubFields)
    {
        return createAccessPath(val, appendingFields, null, null, taintSubFields, false, true, AccessPath.ArrayTaintType.ContentsAndLength);
    }

    public AccessPath createAccessPath(Value val, SootField appendingFields[], Type valType, Type appendingFieldTypes[], boolean taintSubFields, boolean cutFirstField, boolean reduceBases, 
            AccessPath.ArrayTaintType arrayTaintType)
    {
        return createAccessPath(val, appendingFields, valType, appendingFieldTypes, taintSubFields, cutFirstField, reduceBases, arrayTaintType, false);
    }

    public AccessPath createAccessPath(Value val, SootField appendingFields[], Type valType, Type appendingFieldTypes[], boolean taintSubFields, boolean cutFirstField, boolean reduceBases, 
            AccessPath.ArrayTaintType arrayTaintType, boolean canHaveImmutableAliases)
    {
        if(val != null && !AccessPath.canContainValue(val))
        {
            logger.error("Access paths cannot be rooted in values of type {}", val.getClass().getName());
            return null;
        }
        if(val == null && (appendingFields == null || appendingFields.length == 0))
            return null;
        soot.jimple.infoflow.InfoflowConfiguration.AccessPathConfiguration accessPathConfig = config.getAccessPathConfiguration();
        if(!config.getEnableTypeChecking())
        {
            valType = null;
            appendingFieldTypes = null;
        }
        if(appendingFields != null && appendingFieldTypes == null)
        {
            appendingFieldTypes = new Type[appendingFields.length];
            for(int i = 0; i < appendingFields.length; i++)
                appendingFieldTypes[i] = appendingFields[i].getType();

        }
        Local value;
        Type baseType;
        SootField fields[];
        Type fieldTypes[];
        if(val instanceof FieldRef)
        {
            FieldRef ref = (FieldRef)val;
            if(val instanceof InstanceFieldRef)
            {
                InstanceFieldRef iref = (InstanceFieldRef)val;
                value = (Local)iref.getBase();
                baseType = value.getType();
            } else
            {
                value = null;
                baseType = null;
            }
            fields = new SootField[(appendingFields != null ? appendingFields.length : 0) + 1];
            fields[0] = ref.getField();
            if(appendingFields != null)
                System.arraycopy(appendingFields, 0, fields, 1, appendingFields.length);
            fieldTypes = new Type[(appendingFieldTypes != null ? appendingFieldTypes.length : 0) + 1];
            fieldTypes[0] = valType == null ? fields[0].getType() : valType;
            if(appendingFieldTypes != null)
                System.arraycopy(appendingFieldTypes, 0, fieldTypes, 1, appendingFieldTypes.length);
        } else
        if(val instanceof ArrayRef)
        {
            ArrayRef ref = (ArrayRef)val;
            value = (Local)ref.getBase();
            baseType = valType != null ? valType : value.getType();
            fields = appendingFields != null ? (SootField[])Arrays.copyOf(appendingFields, appendingFields.length) : null;
            fieldTypes = appendingFieldTypes != null ? (Type[])Arrays.copyOf(appendingFieldTypes, appendingFieldTypes.length) : null;
        } else
        {
            value = (Local)val;
            baseType = valType != null ? valType : value != null ? value.getType() : null;
            fields = appendingFields != null ? (SootField[])Arrays.copyOf(appendingFields, appendingFields.length) : null;
            fieldTypes = appendingFieldTypes != null ? (Type[])Arrays.copyOf(appendingFieldTypes, appendingFieldTypes.length) : null;
        }
        if(accessPathConfig.getAccessPathLength() == 0)
        {
            fields = null;
            fieldTypes = null;
        }
        if(cutFirstField && fields != null && fields.length > 0)
        {
            SootField newFields[] = new SootField[fields.length - 1];
            Type newTypes[] = new Type[newFields.length];
            System.arraycopy(fields, 1, newFields, 0, newFields.length);
            System.arraycopy(fieldTypes, 1, newTypes, 0, newTypes.length);
            fields = newFields.length <= 0 ? null : newFields;
            fieldTypes = newTypes.length <= 0 ? null : newTypes;
        }
        if(config.getAccessPathConfiguration().getUseSameFieldReduction() && fields != null && fields.length > 1)
        {
            for(int bucketStart = fields.length - 2; bucketStart >= 0; bucketStart--)
            {
                int repeatPos = -1;
                int i = bucketStart + 1;
                do
                {
                    if(i >= fields.length)
                        break;
                    if(fields[i] == fields[bucketStart])
                    {
                        repeatPos = i;
                        break;
                    }
                    i++;
                } while(true);
                int repeatLen = repeatPos - bucketStart;
                if(repeatPos < 0)
                    continue;
                boolean matches = true;
                for(int i = 0; i < repeatPos - bucketStart; i++)
                    matches &= repeatPos + i < fields.length && fields[bucketStart + i] == fields[repeatPos + i];

                if(!matches)
                    continue;
                SootField newFields[] = new SootField[fields.length - repeatLen];
                Type newTypes[] = new Type[fields.length - repeatLen];
                System.arraycopy(fields, 0, newFields, 0, bucketStart + 1);
                System.arraycopy(fields, repeatPos + 1, newFields, bucketStart + 1, fields.length - repeatPos - 1);
                fields = newFields;
                System.arraycopy(fieldTypes, 0, newTypes, 0, bucketStart + 1);
                System.arraycopy(fieldTypes, repeatPos + 1, newTypes, bucketStart + 1, fieldTypes.length - repeatPos - 1);
                fieldTypes = newTypes;
                break;
            }

        }
        if(config.getEnableTypeChecking())
        {
            if(value != null && value.getType() != baseType)
            {
                baseType = TypeUtils.getMorePreciseType(baseType, value.getType());
                if(baseType == null)
                    return null;
                if(fields != null && fields.length > 0 && !(baseType instanceof ArrayType))
                    baseType = TypeUtils.getMorePreciseType(baseType, fields[0].getDeclaringClass().getType());
                if(baseType == null)
                    return null;
            }
            if(fields != null && fieldTypes != null)
            {
                for(int i = 0; i < fields.length; i++)
                {
                    fieldTypes[i] = TypeUtils.getMorePreciseType(fieldTypes[i], fields[i].getType());
                    if(fieldTypes[i] == null)
                        return null;
                    if(fields.length > i + 1 && !(fieldTypes[i] instanceof ArrayType))
                        fieldTypes[i] = TypeUtils.getMorePreciseType(fieldTypes[i], fields[i + 1].getDeclaringClass().getType());
                    if(fieldTypes[i] == null)
                        return null;
                }

            }
        }
        if(value != null && (value.getType() instanceof ArrayType))
        {
            ArrayType at = (ArrayType)value.getType();
            if(!(at.getArrayElementType() instanceof RefLikeType) && fields != null && fields.length > 0)
                return null;
        }
        if(accessPathConfig.getUseThisChainReduction() && reduceBases && fields != null)
        {
            for(int i = 0; i < fields.length; i++)
            {
                if(!fields[i].getName().startsWith("this$"))
                    continue;
                String outerClassName = ((RefType)fields[i].getType()).getClassName();
                int startIdx = -1;
                if(value != null && (value.getType() instanceof RefType) && ((RefType)value.getType()).getClassName().equals(outerClassName))
                {
                    startIdx = 0;
                } else
                {
                    int j = 0;
                    do
                    {
                        if(j >= i)
                            break;
                        if((fields[j].getType() instanceof RefType) && ((RefType)fields[j].getType()).getClassName().equals(outerClassName))
                        {
                            startIdx = j;
                            break;
                        }
                        j++;
                    } while(true);
                }
                if(startIdx < 0)
                    continue;
                SootField newFields[] = new SootField[fields.length - (i - startIdx) - 1];
                Type newFieldTypes[] = new Type[fieldTypes.length - (i - startIdx) - 1];
                System.arraycopy(fields, 0, newFields, 0, startIdx);
                System.arraycopy(fieldTypes, 0, newFieldTypes, 0, startIdx);
                System.arraycopy(fields, i + 1, newFields, startIdx, fields.length - i - 1);
                System.arraycopy(fieldTypes, i + 1, newFieldTypes, startIdx, fieldTypes.length - i - 1);
                fields = newFields;
                fieldTypes = newFieldTypes;
                break;
            }

        }
        boolean recursiveCutOff = false;
        if(accessPathConfig.getUseRecursiveAccessPaths() && reduceBases && fields != null)
        {
            for(int ei = (val instanceof StaticFieldRef) ? 1 : 0; ei < fields.length; ei++)
            {
                Type eiType = ei != 0 ? fieldTypes[ei - 1] : baseType;
                for(int ej = ei; ej < fields.length;)
                    if(fieldTypes[ej] == eiType || fields[ej].getType() == eiType)
                    {
                        SootField newFields[] = new SootField[fields.length - (ej - ei) - 1];
                        Type newTypes[] = new Type[newFields.length];
                        System.arraycopy(fields, 0, newFields, 0, ei);
                        System.arraycopy(fieldTypes, 0, newTypes, 0, ei);
                        if(fields.length > ej)
                        {
                            System.arraycopy(fields, ej + 1, newFields, ei, fields.length - ej - 1);
                            System.arraycopy(fieldTypes, ej + 1, newTypes, ei, fieldTypes.length - ej - 1);
                        }
                        SootField base[] = new SootField[(ej - ei) + 1];
                        Type baseTypes[] = new Type[(ej - ei) + 1];
                        System.arraycopy(fields, ei, base, 0, base.length);
                        System.arraycopy(fieldTypes, ei, baseTypes, 0, base.length);
                        registerBase(eiType, base, baseTypes);
                        fields = newFields;
                        fieldTypes = newTypes;
                        recursiveCutOff = true;
                    } else
                    {
                        ej++;
                    }

            }

        }
        boolean cutOffApproximation;
        if(fields != null)
        {
            int maxAccessPathLength = accessPathConfig.getAccessPathLength();
            if(maxAccessPathLength >= 0)
            {
                int fieldNum = Math.min(maxAccessPathLength, fields.length);
                if(fields.length > fieldNum)
                {
                    taintSubFields = true;
                    cutOffApproximation = true;
                } else
                {
                    cutOffApproximation = recursiveCutOff;
                }
                if(fieldNum == 0)
                {
                    fields = null;
                    fieldTypes = null;
                } else
                {
                    SootField newFields[] = new SootField[fieldNum];
                    Type newFieldTypes[] = new Type[fieldNum];
                    System.arraycopy(fields, 0, newFields, 0, fieldNum);
                    System.arraycopy(fieldTypes, 0, newFieldTypes, 0, fieldNum);
                    fields = newFields;
                    fieldTypes = newFieldTypes;
                }
            } else
            {
                cutOffApproximation = recursiveCutOff;
            }
        } else
        {
            cutOffApproximation = false;
            fields = null;
            fieldTypes = null;
        }
        if(!$assertionsDisabled && value != null && !(baseType instanceof ArrayType) && !TypeUtils.isObjectLikeType(baseType) && (value.getType() instanceof ArrayType))
            throw new AssertionError();
        if(!$assertionsDisabled && value != null && (baseType instanceof ArrayType) && !(value.getType() instanceof ArrayType) && !TypeUtils.isObjectLikeType(value.getType()))
            throw new AssertionError((new StringBuilder()).append("Type mismatch. Type was ").append(baseType).append(", value was: ").append(value != null ? ((Object) (value.getType())) : null).toString());
        if(fields == null && fieldTypes != null || fields != null && fieldTypes == null)
            throw new RuntimeException("When there are fields, there must be field types and vice versa");
        if(fields != null && fields.length != fieldTypes.length)
            throw new RuntimeException("Field and field type arrays must be of equal length");
        if((baseType instanceof PrimType) && fields != null)
        {
            logger.warn("Primitive types cannot have fields: baseType={} fields={}", baseType, Arrays.toString(fields));
            return null;
        }
        if(fields != null)
        {
            for(int i = 0; i < fields.length - 2; i++)
            {
                SootField f = fields[i];
                Type fieldType = f.getType();
                if(fieldType instanceof PrimType)
                {
                    logger.warn("Primitive types cannot have fields: field={} type={}", f, fieldType);
                    return null;
                }
            }

        }
        return new AccessPath(value, fields, baseType, fieldTypes, taintSubFields, cutOffApproximation, arrayTaintType, canHaveImmutableAliases);
    }

    private void registerBase(Type eiType, SootField base[], Type baseTypes[])
    {
        if(!$assertionsDisabled && base.length != baseTypes.length)
            throw new AssertionError();
        int i = 0;
        do
        {
            if(i >= base.length)
                break;
            if(baseTypes[i] == eiType)
            {
                SootField newBase[] = new SootField[i + 1];
                Type newTypes[] = new Type[i + 1];
                System.arraycopy(base, 0, newBase, 0, i + 1);
                System.arraycopy(baseTypes, 0, newTypes, 0, i + 1);
                base = newBase;
                baseTypes = newTypes;
                break;
            }
            i++;
        } while(true);
        Set bases = (Set)baseRegister.putIfAbsentElseGet(eiType, new ConcurrentHashSet());
        bases.add(new BasePair(base, baseTypes));
    }

    public Collection getBaseForType(Type tp)
    {
        return (Collection)baseRegister.get(tp);
    }

    public AccessPath copyWithNewValue(AccessPath original, Value val)
    {
        return copyWithNewValue(original, val, original.getBaseType(), false);
    }

    public AccessPath copyWithNewValue(AccessPath original, Value val, Type newType, boolean cutFirstField)
    {
        return copyWithNewValue(original, val, newType, cutFirstField, true);
    }

    public AccessPath copyWithNewValue(AccessPath original, Value val, Type newType, boolean cutFirstField, boolean reduceBases)
    {
        return copyWithNewValue(original, val, newType, cutFirstField, reduceBases, original.getArrayTaintType());
    }

    public AccessPath copyWithNewValue(AccessPath original, Value val, Type newType, boolean cutFirstField, boolean reduceBases, AccessPath.ArrayTaintType arrayTaintType)
    {
        if(original.getPlainValue() != null && original.getPlainValue().equals(val) && original.getBaseType().equals(newType) && original.getArrayTaintType() == arrayTaintType)
            return original;
        AccessPath newAP = createAccessPath(val, original.getFields(), newType, original.getFieldTypes(), original.getTaintSubFields(), cutFirstField, reduceBases, arrayTaintType, original.getCanHaveImmutableAliases());
        if(newAP != null && newAP.equals(original))
            return original;
        else
            return newAP;
    }

    public AccessPath merge(AccessPath ap1, AccessPath ap2)
    {
        return appendFields(ap1, ap2.getFields(), ap2.getFieldTypes(), ap2.getTaintSubFields());
    }

    public AccessPath appendFields(AccessPath original, SootField apFields[], Type apFieldTypes[], boolean taintSubFields)
    {
        int offset = original.getFields() != null ? original.getFields().length : 0;
        SootField fields[] = new SootField[offset + (apFields != null ? apFields.length : 0)];
        Type fieldTypes[] = new Type[offset + (apFields != null ? apFields.length : 0)];
        if(original.getFields() != null)
        {
            System.arraycopy(original.getFields(), 0, fields, 0, original.getFields().length);
            System.arraycopy(original.getFieldTypes(), 0, fieldTypes, 0, original.getFieldTypes().length);
        }
        if(apFields != null && apFields.length > 0)
        {
            System.arraycopy(apFields, 0, fields, offset, apFields.length);
            System.arraycopy(apFieldTypes, 0, fieldTypes, offset, apFieldTypes.length);
        }
        return createAccessPath(original.getPlainValue(), fields, original.getBaseType(), fieldTypes, taintSubFields, false, true, original.getArrayTaintType());
    }

    protected static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/data/AccessPathFactory);
    private final InfoflowConfiguration config;
    private MyConcurrentHashMap baseRegister;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/data/AccessPathFactory.desiredAssertionStatus();

}

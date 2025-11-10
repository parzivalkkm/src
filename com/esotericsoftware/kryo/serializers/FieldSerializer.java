// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.Generics;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import com.esotericsoftware.reflectasm.FieldAccess;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            CachedFields, ReflectField

public class FieldSerializer extends Serializer
{
    public static class FieldSerializerConfig
        implements Cloneable
    {

        public FieldSerializerConfig clone()
        {
            try
            {
                return (FieldSerializerConfig)super.clone();
            }
            catch(CloneNotSupportedException ex)
            {
                throw new KryoException(ex);
            }
        }

        public void setFieldsCanBeNull(boolean fieldsCanBeNull)
        {
            this.fieldsCanBeNull = fieldsCanBeNull;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig fieldsCanBeNull: ").append(fieldsCanBeNull).toString());
        }

        public boolean getFieldsCanBeNull()
        {
            return fieldsCanBeNull;
        }

        public void setFieldsAsAccessible(boolean setFieldsAsAccessible)
        {
            this.setFieldsAsAccessible = setFieldsAsAccessible;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig setFieldsAsAccessible: ").append(setFieldsAsAccessible).toString());
        }

        public boolean getSetFieldsAsAccessible()
        {
            return setFieldsAsAccessible;
        }

        public void setIgnoreSyntheticFields(boolean ignoreSyntheticFields)
        {
            this.ignoreSyntheticFields = ignoreSyntheticFields;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig ignoreSyntheticFields: ").append(ignoreSyntheticFields).toString());
        }

        public boolean getIgnoreSyntheticFields()
        {
            return ignoreSyntheticFields;
        }

        public void setFixedFieldTypes(boolean fixedFieldTypes)
        {
            this.fixedFieldTypes = fixedFieldTypes;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig fixedFieldTypes: ").append(fixedFieldTypes).toString());
        }

        public boolean getFixedFieldTypes()
        {
            return fixedFieldTypes;
        }

        public void setCopyTransient(boolean copyTransient)
        {
            this.copyTransient = copyTransient;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig copyTransient: ").append(copyTransient).toString());
        }

        public boolean getCopyTransient()
        {
            return copyTransient;
        }

        public void setSerializeTransient(boolean serializeTransient)
        {
            this.serializeTransient = serializeTransient;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig serializeTransient: ").append(serializeTransient).toString());
        }

        public boolean getSerializeTransient()
        {
            return serializeTransient;
        }

        public void setVariableLengthEncoding(boolean varEncoding)
        {
            this.varEncoding = varEncoding;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig variable length encoding: ").append(varEncoding).toString());
        }

        public boolean getVariableLengthEncoding()
        {
            return varEncoding;
        }

        public void setExtendedFieldNames(boolean extendedFieldNames)
        {
            this.extendedFieldNames = extendedFieldNames;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("FieldSerializerConfig extendedFieldNames: ").append(extendedFieldNames).toString());
        }

        public boolean getExtendedFieldNames()
        {
            return extendedFieldNames;
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        boolean fieldsCanBeNull;
        boolean setFieldsAsAccessible;
        boolean ignoreSyntheticFields;
        boolean fixedFieldTypes;
        boolean copyTransient;
        boolean serializeTransient;
        boolean varEncoding;
        boolean extendedFieldNames;

        public FieldSerializerConfig()
        {
            fieldsCanBeNull = true;
            setFieldsAsAccessible = true;
            ignoreSyntheticFields = true;
            copyTransient = true;
            varEncoding = true;
        }
    }

    public static interface NotNull
        extends Annotation
    {
    }

    public static interface Bind
        extends Annotation
    {

        public abstract Class valueClass();

        public abstract Class serializer();

        public abstract Class serializerFactory();

        public abstract boolean canBeNull();

        public abstract boolean variableLengthEncoding();

        public abstract boolean optimizePositive();
    }

    public static interface Optional
        extends Annotation
    {

        public abstract String value();
    }

    public static abstract class CachedField
    {

        public void setValueClass(Class valueClass)
        {
            this.valueClass = valueClass;
        }

        public Class getValueClass()
        {
            return valueClass;
        }

        public void setValueClass(Class valueClass, Serializer serializer)
        {
            this.valueClass = valueClass;
            this.serializer = serializer;
        }

        public void setSerializer(Serializer serializer)
        {
            this.serializer = serializer;
        }

        public Serializer getSerializer()
        {
            return serializer;
        }

        public void setCanBeNull(boolean canBeNull)
        {
            this.canBeNull = canBeNull;
        }

        public boolean getCanBeNull()
        {
            return canBeNull;
        }

        public void setVariableLengthEncoding(boolean varEncoding)
        {
            this.varEncoding = varEncoding;
        }

        public boolean getVariableLengthEncoding()
        {
            return varEncoding;
        }

        public void setOptimizePositive(boolean optimizePositive)
        {
            this.optimizePositive = optimizePositive;
        }

        public boolean getOptimizePositive()
        {
            return optimizePositive;
        }

        void setReuseSerializer(boolean reuseSerializer)
        {
            this.reuseSerializer = reuseSerializer;
        }

        boolean getReuseSerializer()
        {
            return reuseSerializer;
        }

        public String getName()
        {
            return name;
        }

        public Field getField()
        {
            return field;
        }

        public String toString()
        {
            return name;
        }

        public abstract void write(Output output, Object obj);

        public abstract void read(Input input, Object obj);

        public abstract void copy(Object obj, Object obj1);

        final Field field;
        String name;
        Class valueClass;
        Serializer serializer;
        boolean canBeNull;
        boolean varEncoding;
        boolean optimizePositive;
        boolean reuseSerializer;
        FieldAccess access;
        int accessIndex;
        long offset;
        int tag;

        public CachedField(Field field)
        {
            varEncoding = true;
            reuseSerializer = true;
            accessIndex = -1;
            this.field = field;
        }
    }


    public FieldSerializer(Kryo kryo, Class type)
    {
        this(kryo, type, new FieldSerializerConfig());
    }

    public FieldSerializer(Kryo kryo, Class type, FieldSerializerConfig config)
    {
        if(type == null)
            throw new IllegalArgumentException("type cannot be null.");
        if(type.isPrimitive())
            throw new IllegalArgumentException((new StringBuilder()).append("type cannot be a primitive class: ").append(type).toString());
        if(config == null)
        {
            throw new IllegalArgumentException("config cannot be null.");
        } else
        {
            this.kryo = kryo;
            this.type = type;
            this.config = config;
            genericsHierarchy = new com.esotericsoftware.kryo.util.Generics.GenericsHierarchy(type);
            cachedFields = new CachedFields(this);
            cachedFields.rebuild();
            return;
        }
    }

    protected void initializeCachedFields()
    {
    }

    public FieldSerializerConfig getFieldSerializerConfig()
    {
        return config;
    }

    public void updateFields()
    {
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Update fields: ").append(Util.className(type)).toString());
        cachedFields.rebuild();
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        int pop;
        CachedField fields[];
        int i;
        int n;
        pop = pushTypeVariables();
        fields = cachedFields.fields;
        i = 0;
        n = fields.length;
_L3:
        if(i >= n) goto _L2; else goto _L1
_L1:
        if(Log.TRACE)
            log("Write", fields[i], output.position());
        try
        {
            fields[i].write(output, object);
        }
        catch(KryoException e)
        {
            throw e;
        }
        catch(Throwable e)
        {
            throw new KryoException((new StringBuilder()).append("Error writing ").append(fields[i]).append(" at position ").append(output.position()).toString(), e);
        }
        i++;
          goto _L3
_L2:
        popTypeVariables(pop);
        return;
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        int pop;
        Object object;
        CachedField fields[];
        int i;
        int n;
        pop = pushTypeVariables();
        object = create(kryo, input, type);
        kryo.reference(object);
        fields = cachedFields.fields;
        i = 0;
        n = fields.length;
_L3:
        if(i >= n) goto _L2; else goto _L1
_L1:
        if(Log.TRACE)
            log("Read", fields[i], input.position());
        try
        {
            fields[i].read(input, object);
        }
        catch(KryoException e)
        {
            throw e;
        }
        catch(Throwable e)
        {
            throw new KryoException((new StringBuilder()).append("Error reading ").append(fields[i]).append(" at position ").append(input.position()).toString(), e);
        }
        i++;
          goto _L3
_L2:
        popTypeVariables(pop);
        return object;
    }

    protected int pushTypeVariables()
    {
        com.esotericsoftware.kryo.util.Generics.GenericType genericTypes[] = kryo.getGenerics().nextGenericTypes();
        if(genericTypes == null)
            return 0;
        int pop = kryo.getGenerics().pushTypeVariables(genericsHierarchy, genericTypes);
        if(Log.TRACE && pop > 0)
            Log.trace("kryo", (new StringBuilder()).append("Generics: ").append(kryo.getGenerics()).toString());
        return pop;
    }

    protected void popTypeVariables(int pop)
    {
        Generics generics = kryo.getGenerics();
        if(pop > 0)
            generics.popTypeVariables(pop);
        generics.popGenericType();
    }

    protected Object create(Kryo kryo, Input input, Class type)
    {
        return kryo.newInstance(type);
    }

    protected void log(String prefix, CachedField cachedField, int position)
    {
        String fieldClassName;
        if(cachedField instanceof ReflectField)
        {
            ReflectField reflectField = (ReflectField)cachedField;
            Class fieldClass = reflectField.resolveFieldClass();
            if(fieldClass == null)
                fieldClass = cachedField.field.getType();
            fieldClassName = Util.simpleName(fieldClass, reflectField.genericType);
        } else
        if(cachedField.valueClass != null)
            fieldClassName = cachedField.valueClass.getSimpleName();
        else
            fieldClassName = cachedField.field.getType().getSimpleName();
        Log.trace("kryo", (new StringBuilder()).append(prefix).append(" field ").append(fieldClassName).append(": ").append(cachedField.name).append(" (").append(Util.className(cachedField.field.getDeclaringClass())).append(')').append(Util.pos(position)).toString());
    }

    public CachedField getField(String fieldName)
    {
        CachedField acachedfield[] = cachedFields.fields;
        int i = acachedfield.length;
        for(int j = 0; j < i; j++)
        {
            CachedField cachedField = acachedfield[j];
            if(cachedField.name.equals(fieldName))
                return cachedField;
        }

        throw new IllegalArgumentException((new StringBuilder()).append("Field \"").append(fieldName).append("\" not found on class: ").append(type.getName()).toString());
    }

    public void removeField(String fieldName)
    {
        cachedFields.removeField(fieldName);
    }

    public void removeField(CachedField field)
    {
        cachedFields.removeField(field);
    }

    public CachedField[] getFields()
    {
        return cachedFields.fields;
    }

    public CachedField[] getCopyFields()
    {
        return cachedFields.copyFields;
    }

    public Class getType()
    {
        return type;
    }

    public Kryo getKryo()
    {
        return kryo;
    }

    protected Object createCopy(Kryo kryo, Object original)
    {
        return kryo.newInstance(original.getClass());
    }

    public Object copy(Kryo kryo, Object original)
    {
        Object copy = createCopy(kryo, original);
        kryo.reference(copy);
        int i = 0;
        for(int n = cachedFields.copyFields.length; i < n; i++)
            cachedFields.copyFields[i].copy(original, copy);

        return copy;
    }

    final Kryo kryo;
    final Class type;
    final FieldSerializerConfig config;
    final CachedFields cachedFields;
    private final com.esotericsoftware.kryo.util.Generics.GenericsHierarchy genericsHierarchy;
}

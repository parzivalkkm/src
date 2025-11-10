// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VersionFieldSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.minlog.Log;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            FieldSerializer, CachedFields

public class VersionFieldSerializer extends FieldSerializer
{
    public static class VersionFieldSerializerConfig extends FieldSerializer.FieldSerializerConfig
    {

        public VersionFieldSerializerConfig clone()
        {
            return (VersionFieldSerializerConfig)super.clone();
        }

        public void setCompatible(boolean compatible)
        {
            this.compatible = compatible;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("VersionFieldSerializerConfig setCompatible: ").append(compatible).toString());
        }

        public boolean getCompatible()
        {
            return compatible;
        }

        public volatile FieldSerializer.FieldSerializerConfig clone()
        {
            return clone();
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        boolean compatible;

        public VersionFieldSerializerConfig()
        {
            compatible = true;
        }
    }

    public static interface Since
        extends Annotation
    {

        public abstract int value();
    }


    public VersionFieldSerializer(Kryo kryo, Class type)
    {
        this(kryo, type, new VersionFieldSerializerConfig());
    }

    public VersionFieldSerializer(Kryo kryo, Class type, VersionFieldSerializerConfig config)
    {
        super(kryo, type, config);
        this.config = config;
        setAcceptsNull(true);
        initializeCachedFields();
    }

    protected void initializeCachedFields()
    {
        FieldSerializer.CachedField fields[] = cachedFields.fields;
        fieldVersion = new int[fields.length];
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            Field field = fields[i].field;
            Since since = (Since)field.getAnnotation(com/esotericsoftware/kryo/serializers/VersionFieldSerializer$Since);
            if(since != null)
            {
                fieldVersion[i] = since.value();
                typeVersion = Math.max(fieldVersion[i], typeVersion);
            } else
            {
                fieldVersion[i] = 0;
            }
        }

        if(Log.DEBUG)
            Log.debug((new StringBuilder()).append("Version for type ").append(getType().getName()).append(": ").append(typeVersion).toString());
    }

    public void removeField(String fieldName)
    {
        super.removeField(fieldName);
        initializeCachedFields();
    }

    public void removeField(FieldSerializer.CachedField field)
    {
        super.removeField(field);
        initializeCachedFields();
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        if(object == null)
        {
            output.writeByte((byte)0);
            return;
        }
        int pop = pushTypeVariables();
        FieldSerializer.CachedField fields[] = cachedFields.fields;
        output.writeVarInt(typeVersion + 1, true);
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            if(Log.TRACE)
                log("Write", fields[i], output.position());
            fields[i].write(output, object);
        }

        popTypeVariables(pop);
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        int version = input.readVarInt(true);
        if(version == 0)
            return null;
        version--;
        if(!config.compatible && version != typeVersion)
            throw new KryoException((new StringBuilder()).append("Version is not compatible: ").append(version).append(" != ").append(typeVersion).toString());
        int pop = pushTypeVariables();
        Object object = create(kryo, input, type);
        kryo.reference(object);
        FieldSerializer.CachedField fields[] = cachedFields.fields;
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            if(fieldVersion[i] > version)
            {
                if(Log.DEBUG)
                    Log.debug((new StringBuilder()).append("Skip field: ").append(fields[i].field.getName()).toString());
                continue;
            }
            if(Log.TRACE)
                log("Read", fields[i], input.position());
            fields[i].read(input, object);
        }

        popTypeVariables(pop);
        return object;
    }

    public VersionFieldSerializerConfig getVersionFieldSerializerConfig()
    {
        return config;
    }

    private final VersionFieldSerializerConfig config;
    private int typeVersion;
    private int fieldVersion[];
}

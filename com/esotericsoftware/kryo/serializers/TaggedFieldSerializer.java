// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaggedFieldSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.*;
import com.esotericsoftware.kryo.util.IntMap;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            FieldSerializer, CachedFields

public class TaggedFieldSerializer extends FieldSerializer
{
    public static class TaggedFieldSerializerConfig extends FieldSerializer.FieldSerializerConfig
    {

        public TaggedFieldSerializerConfig clone()
        {
            return (TaggedFieldSerializerConfig)super.clone();
        }

        public void setReadUnknownTagData(boolean readUnknownTagData)
        {
            this.readUnknownTagData = readUnknownTagData;
        }

        public boolean getReadUnknownTagData()
        {
            return readUnknownTagData;
        }

        public void setChunkedEncoding(boolean chunked)
        {
            this.chunked = chunked;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("TaggedFieldSerializerConfig setChunked: ").append(chunked).toString());
        }

        public boolean getChunkedEncoding()
        {
            return chunked;
        }

        public void setChunkSize(int chunkSize)
        {
            this.chunkSize = chunkSize;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("TaggedFieldSerializerConfig setChunkSize: ").append(chunkSize).toString());
        }

        public int getChunkSize()
        {
            return chunkSize;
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

        boolean readUnknownTagData;
        boolean chunked;
        int chunkSize;

        public TaggedFieldSerializerConfig()
        {
            chunkSize = 1024;
        }
    }

    public static interface Tag
        extends Annotation
    {

        public abstract int value();
    }


    public TaggedFieldSerializer(Kryo kryo, Class type)
    {
        this(kryo, type, new TaggedFieldSerializerConfig());
    }

    public TaggedFieldSerializer(Kryo kryo, Class type, TaggedFieldSerializerConfig config)
    {
        super(kryo, type, config);
        this.config = config;
        setAcceptsNull(true);
    }

    protected void initializeCachedFields()
    {
        FieldSerializer.CachedField fields[] = cachedFields.fields;
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            Field field = fields[i].field;
            if(field.getAnnotation(com/esotericsoftware/kryo/serializers/TaggedFieldSerializer$Tag) != null)
                continue;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Ignoring field without tag: ").append(fields[i]).toString());
            super.removeField(fields[i]);
        }

        fields = cachedFields.fields;
        ArrayList writeTags = new ArrayList(fields.length);
        readTags = new IntMap((int)((float)fields.length / 0.8F));
        FieldSerializer.CachedField acachedfield[] = fields;
        int j = acachedfield.length;
        for(int k = 0; k < j; k++)
        {
            FieldSerializer.CachedField cachedField = acachedfield[k];
            Field field = cachedField.field;
            int tag = ((Tag)field.getAnnotation(com/esotericsoftware/kryo/serializers/TaggedFieldSerializer$Tag)).value();
            if(readTags.containsKey(tag))
                throw new KryoException(String.format("Duplicate tag %d on fields: %s and %s", new Object[] {
                    Integer.valueOf(tag), field, writeTags.get(tag)
                }));
            readTags.put(tag, cachedField);
            if(field.getAnnotation(java/lang/Deprecated) == null)
                writeTags.add(cachedField);
            cachedField.tag = tag;
        }

        this.writeTags = (FieldSerializer.CachedField[])writeTags.toArray(new FieldSerializer.CachedField[writeTags.size()]);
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
        FieldSerializer.CachedField writeTags[] = this.writeTags;
        output.writeVarInt(writeTags.length + 1, true);
        writeHeader(kryo, output, object);
        boolean chunked = config.chunked;
        boolean readUnknownTagData = config.readUnknownTagData;
        OutputChunked outputChunked = null;
        Output fieldOutput;
        if(chunked)
            fieldOutput = outputChunked = new OutputChunked(output, config.chunkSize);
        else
            fieldOutput = output;
        int i = 0;
        for(int n = writeTags.length; i < n; i++)
        {
            FieldSerializer.CachedField cachedField = writeTags[i];
            if(Log.TRACE)
                log("Write", cachedField, output.position());
            output.writeVarInt(cachedField.tag, true);
            if(readUnknownTagData)
            {
                Class valueClass = null;
                try
                {
                    if(object != null)
                    {
                        Object value = cachedField.field.get(object);
                        if(value != null)
                            valueClass = value.getClass();
                    }
                }
                catch(IllegalAccessException illegalaccessexception) { }
                kryo.writeClass(fieldOutput, valueClass);
                if(valueClass == null)
                {
                    if(chunked)
                        outputChunked.endChunk();
                    continue;
                }
                cachedField.setCanBeNull(false);
                cachedField.setValueClass(valueClass);
                cachedField.setReuseSerializer(false);
            }
            cachedField.write(fieldOutput, object);
            if(chunked)
                outputChunked.endChunk();
        }

        popTypeVariables(pop);
    }

    protected void writeHeader(Kryo kryo1, Output output1, Object obj)
    {
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        int fieldCount = input.readVarInt(true);
        if(fieldCount == 0)
            return null;
        fieldCount--;
        int pop = pushTypeVariables();
        Object object = create(kryo, input, type);
        kryo.reference(object);
        boolean chunked = config.chunked;
        boolean readUnknownTagData = config.readUnknownTagData;
        InputChunked inputChunked = null;
        Input fieldInput;
        if(chunked)
            fieldInput = inputChunked = new InputChunked(input, config.chunkSize);
        else
            fieldInput = input;
        IntMap readTags = this.readTags;
        for(int i = 0; i < fieldCount; i++)
        {
            int tag = input.readVarInt(true);
            FieldSerializer.CachedField cachedField = (FieldSerializer.CachedField)readTags.get(tag);
            if(readUnknownTagData)
            {
                Registration registration;
                try
                {
                    registration = kryo.readClass(fieldInput);
                }
                catch(KryoException ex)
                {
                    String message = (new StringBuilder()).append("Unable to read unknown tag ").append(tag).append(" data (unknown type). (").append(getType().getName()).append("#").append(cachedField).append(")").toString();
                    if(!chunked)
                        throw new KryoException(message, ex);
                    if(Log.DEBUG)
                        Log.debug("kryo", message, ex);
                    inputChunked.nextChunk();
                    continue;
                }
                if(registration == null)
                {
                    if(chunked)
                        inputChunked.nextChunk();
                    continue;
                }
                Class valueClass = registration.getType();
                if(cachedField == null)
                {
                    if(Log.TRACE)
                        Log.trace("kryo", (new StringBuilder()).append("Read unknown tag ").append(tag).append(" data, type: ").append(Util.className(valueClass)).toString());
                    try
                    {
                        kryo.readObject(fieldInput, valueClass);
                    }
                    catch(KryoException ex)
                    {
                        String message = (new StringBuilder()).append("Unable to read unknown tag ").append(tag).append(" data, type: ").append(Util.className(valueClass)).append(" (").append(getType().getName()).append("#").append(cachedField).append(")").toString();
                        if(!chunked)
                            throw new KryoException(message, ex);
                        if(Log.DEBUG)
                            Log.debug("kryo", message, ex);
                    }
                    if(chunked)
                        inputChunked.nextChunk();
                    continue;
                }
                cachedField.setCanBeNull(false);
                cachedField.setValueClass(valueClass);
                cachedField.setReuseSerializer(false);
            } else
            if(cachedField == null)
            {
                if(!chunked)
                    throw new KryoException((new StringBuilder()).append("Unknown field tag: ").append(tag).append(" (").append(getType().getName()).append(")").toString());
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Skip unknown field tag: ").append(tag).toString());
                inputChunked.nextChunk();
                continue;
            }
            if(Log.TRACE)
                log("Read", cachedField, input.position());
            cachedField.read(fieldInput, object);
            if(chunked)
                inputChunked.nextChunk();
        }

        popTypeVariables(pop);
        return object;
    }

    public TaggedFieldSerializerConfig getTaggedFieldSerializerConfig()
    {
        return config;
    }

    private FieldSerializer.CachedField writeTags[];
    private IntMap readTags;
    private final TaggedFieldSerializerConfig config;
}

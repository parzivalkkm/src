// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompatibleFieldSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.*;
import com.esotericsoftware.kryo.util.ObjectMap;
import com.esotericsoftware.kryo.util.Util;
import com.esotericsoftware.minlog.Log;
import java.lang.reflect.Field;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            FieldSerializer, CachedFields

public class CompatibleFieldSerializer extends FieldSerializer
{
    public static class CompatibleFieldSerializerConfig extends FieldSerializer.FieldSerializerConfig
    {

        public CompatibleFieldSerializerConfig clone()
        {
            return (CompatibleFieldSerializerConfig)super.clone();
        }

        public void setReadUnknownFieldData(boolean readUnknownTagData)
        {
            readUnknownFieldData = readUnknownTagData;
        }

        public boolean getReadUnknownTagData()
        {
            return readUnknownFieldData;
        }

        public void setChunkedEncoding(boolean chunked)
        {
            this.chunked = chunked;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("CompatibleFieldSerializerConfig setChunked: ").append(chunked).toString());
        }

        public boolean getChunkedEncoding()
        {
            return chunked;
        }

        public void setChunkSize(int chunkSize)
        {
            this.chunkSize = chunkSize;
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("CompatibleFieldSerializerConfig setChunkSize: ").append(chunkSize).toString());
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

        boolean readUnknownFieldData;
        boolean chunked;
        int chunkSize;

        public CompatibleFieldSerializerConfig()
        {
            readUnknownFieldData = true;
            chunkSize = 1024;
        }
    }


    public CompatibleFieldSerializer(Kryo kryo, Class type)
    {
        this(kryo, type, new CompatibleFieldSerializerConfig());
    }

    public CompatibleFieldSerializer(Kryo kryo, Class type, CompatibleFieldSerializerConfig config)
    {
        super(kryo, type, config);
        this.config = config;
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        int pop = pushTypeVariables();
        FieldSerializer.CachedField fields[] = cachedFields.fields;
        ObjectMap context = kryo.getGraphContext();
        if(!context.containsKey(this))
        {
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Write fields for class: ").append(type.getName()).toString());
            context.put(this, null);
            output.writeVarInt(fields.length, true);
            int i = 0;
            for(int n = fields.length; i < n; i++)
            {
                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Write field name: ").append(fields[i].name).append(Util.pos(output.position())).toString());
                output.writeString(fields[i].name);
            }

        }
        boolean chunked = config.chunked;
        boolean readUnknownTagData = config.readUnknownFieldData;
        OutputChunked outputChunked = null;
        Output fieldOutput;
        if(chunked)
            fieldOutput = outputChunked = new OutputChunked(output, config.chunkSize);
        else
            fieldOutput = output;
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            FieldSerializer.CachedField cachedField = fields[i];
            if(Log.TRACE)
                log("Write", cachedField, output.position());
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

    public Object read(Kryo kryo, Input input, Class type)
    {
        int pop = pushTypeVariables();
        Object object = create(kryo, input, type);
        kryo.reference(object);
        FieldSerializer.CachedField fields[] = (FieldSerializer.CachedField[])kryo.getGraphContext().get(this);
        if(fields == null)
            fields = readFields(kryo, input);
        boolean chunked = config.chunked;
        boolean readUnknownTagData = config.readUnknownFieldData;
        InputChunked inputChunked = null;
        Input fieldInput;
        if(chunked)
            fieldInput = inputChunked = new InputChunked(input, config.chunkSize);
        else
            fieldInput = input;
        int i = 0;
        for(int n = fields.length; i < n; i++)
        {
            FieldSerializer.CachedField cachedField = fields[i];
            if(readUnknownTagData)
            {
                Registration registration;
                try
                {
                    registration = kryo.readClass(fieldInput);
                }
                catch(KryoException ex)
                {
                    String message = (new StringBuilder()).append("Unable to read unknown data (unknown type). (").append(getType().getName()).append("#").append(cachedField).append(")").toString();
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
                        Log.trace("kryo", (new StringBuilder()).append("Read unknown data, type: ").append(Util.className(valueClass)).append(Util.pos(input.position())).toString());
                    try
                    {
                        kryo.readObject(fieldInput, valueClass);
                    }
                    catch(KryoException ex)
                    {
                        String message = (new StringBuilder()).append("Unable to read unknown data, type: ").append(Util.className(valueClass)).append(" (").append(getType().getName()).append("#").append(cachedField).append(")").toString();
                        if(!chunked)
                            throw new KryoException(message, ex);
                        if(Log.DEBUG)
                            Log.debug("kryo", message, ex);
                    }
                    if(chunked)
                        inputChunked.nextChunk();
                    continue;
                }
                if(cachedField.valueClass != null && !Util.isAssignableTo(valueClass, cachedField.field.getType()))
                {
                    String message = (new StringBuilder()).append("Read type is incompatible with the field type: ").append(Util.className(valueClass)).append(" -> ").append(Util.className(cachedField.valueClass)).append(" (").append(getType().getName()).append("#").append(cachedField).append(")").toString();
                    if(!chunked)
                        throw new KryoException(message);
                    if(Log.DEBUG)
                        Log.debug("kryo", message);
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
                    throw new KryoException((new StringBuilder()).append("Unknown field. (").append(getType().getName()).append(")").toString());
                if(Log.TRACE)
                    Log.trace("kryo", "Skip unknown field.");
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

    private FieldSerializer.CachedField[] readFields(Kryo kryo, Input input)
    {
        if(Log.TRACE)
            Log.trace("kryo", (new StringBuilder()).append("Read fields for class: ").append(type.getName()).toString());
        int length = input.readVarInt(true);
        String names[] = new String[length];
        for(int i = 0; i < length; i++)
        {
            names[i] = input.readString();
            if(Log.TRACE)
                Log.trace("kryo", (new StringBuilder()).append("Read field name: ").append(names[i]).toString());
        }

        FieldSerializer.CachedField fields[] = new FieldSerializer.CachedField[length];
        FieldSerializer.CachedField allFields[] = cachedFields.fields;
        if(length < 32)
        {
            int i = 0;
label0:
            do
            {
label1:
                {
                    if(i >= length)
                        break label0;
                    String schemaName = names[i];
                    int ii = 0;
                    int nn = allFields.length;
                    do
                    {
                        if(ii >= nn)
                            break;
                        if(allFields[ii].name.equals(schemaName))
                        {
                            fields[i] = allFields[ii];
                            break label1;
                        }
                        ii++;
                    } while(true);
                    if(Log.TRACE)
                        Log.trace("kryo", (new StringBuilder()).append("Unknown field will be skipped: ").append(schemaName).toString());
                }
                i++;
            } while(true);
        } else
        {
            int lastFieldIndex = allFields.length - 1;
label2:
            for(int i = 0; i < length; i++)
            {
                String schemaName = names[i];
                int low = 0;
                for(int high = lastFieldIndex; low <= high;)
                {
                    int mid = low + high >>> 1;
                    int compare = schemaName.compareTo(allFields[mid].name);
                    if(compare < 0)
                        high = mid - 1;
                    else
                    if(compare > 0)
                    {
                        low = mid + 1;
                    } else
                    {
                        fields[i] = allFields[mid];
                        continue label2;
                    }
                }

                if(Log.TRACE)
                    Log.trace("kryo", (new StringBuilder()).append("Unknown field will be skipped: ").append(schemaName).toString());
            }

        }
        kryo.getGraphContext().put(this, fields);
        return fields;
    }

    public CompatibleFieldSerializerConfig getCompatibleFieldSerializerConfig()
    {
        return config;
    }

    private static final int binarySearchThreshold = 32;
    private final CompatibleFieldSerializerConfig config;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
import com.esotericsoftware.kryo.util.ObjectMap;
import java.io.*;

public class JavaSerializer extends Serializer
{
    private static class ObjectInputStreamWithKryoClassLoader extends ObjectInputStream
    {

        protected Class resolveClass(ObjectStreamClass type)
        {
            try
            {
                return Class.forName(type.getName(), false, kryo.getClassLoader());
            }
            catch(ClassNotFoundException ex)
            {
                throw new KryoException((new StringBuilder()).append("Class not found: ").append(type.getName()).toString(), ex);
            }
        }

        private final Kryo kryo;

        ObjectInputStreamWithKryoClassLoader(InputStream in, Kryo kryo)
            throws IOException
        {
            super(in);
            this.kryo = kryo;
        }
    }


    public JavaSerializer()
    {
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        try
        {
            ObjectMap graphContext = kryo.getGraphContext();
            ObjectOutputStream objectStream = (ObjectOutputStream)graphContext.get(this);
            if(objectStream == null)
            {
                objectStream = new ObjectOutputStream(output);
                graphContext.put(this, objectStream);
            }
            objectStream.writeObject(object);
            objectStream.flush();
        }
        catch(Exception ex)
        {
            throw new KryoException("Error during Java serialization.", ex);
        }
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        try
        {
            ObjectMap graphContext = kryo.getGraphContext();
            ObjectInputStream objectStream = (ObjectInputStream)graphContext.get(this);
            if(objectStream == null)
            {
                objectStream = new ObjectInputStreamWithKryoClassLoader(input, kryo);
                graphContext.put(this, objectStream);
            }
            return objectStream.readObject();
        }
        catch(Exception ex)
        {
            throw new KryoException("Error during Java deserialization.", ex);
        }
    }
}

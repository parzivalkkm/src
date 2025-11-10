// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalizableSerializer.java

package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.*;
import com.esotericsoftware.kryo.io.*;
import com.esotericsoftware.kryo.util.ObjectMap;
import java.io.*;
import java.lang.reflect.Method;

// Referenced classes of package com.esotericsoftware.kryo.serializers:
//            JavaSerializer

public class ExternalizableSerializer extends Serializer
{

    public ExternalizableSerializer()
    {
        objectInput = null;
        objectOutput = null;
    }

    public void write(Kryo kryo, Output output, Object object)
    {
        JavaSerializer serializer = getJavaSerializerIfRequired(object.getClass());
        if(serializer == null)
            writeExternal(kryo, output, object);
        else
            serializer.write(kryo, output, object);
    }

    public Object read(Kryo kryo, Input input, Class type)
    {
        JavaSerializer serializer = getJavaSerializerIfRequired(type);
        if(serializer == null)
            return readExternal(kryo, input, type);
        else
            return serializer.read(kryo, input, type);
    }

    private void writeExternal(Kryo kryo, Output output, Object object)
    {
        try
        {
            ((Externalizable)object).writeExternal(getObjectOutput(kryo, output));
        }
        catch(Exception ex)
        {
            throw new KryoException(ex);
        }
    }

    private Object readExternal(Kryo kryo, Input input, Class type)
    {
        try
        {
            Externalizable object = (Externalizable)kryo.newInstance(type);
            object.readExternal(getObjectInput(kryo, input));
            return object;
        }
        catch(Exception ex)
        {
            throw new KryoException(ex);
        }
    }

    private ObjectOutput getObjectOutput(Kryo kryo, Output output)
    {
        if(objectOutput == null)
            objectOutput = new KryoObjectOutput(kryo, output);
        else
            objectOutput.setOutput(output);
        return objectOutput;
    }

    private ObjectInput getObjectInput(Kryo kryo, Input input)
    {
        if(objectInput == null)
            objectInput = new KryoObjectInput(kryo, input);
        else
            objectInput.setInput(input);
        return objectInput;
    }

    private JavaSerializer getJavaSerializerIfRequired(Class type)
    {
        JavaSerializer javaSerializer = getCachedSerializer(type);
        if(javaSerializer == null && isJavaSerializerRequired(type))
            javaSerializer = new JavaSerializer();
        return javaSerializer;
    }

    private JavaSerializer getCachedSerializer(Class type)
    {
        if(javaSerializerByType == null)
        {
            javaSerializerByType = new ObjectMap();
            return null;
        } else
        {
            return (JavaSerializer)javaSerializerByType.get(type);
        }
    }

    private boolean isJavaSerializerRequired(Class type)
    {
        return hasInheritableReplaceMethod(type, "writeReplace") || hasInheritableReplaceMethod(type, "readResolve");
    }

    private static boolean hasInheritableReplaceMethod(Class type, String methodName)
    {
        Method method = null;
        Class current = type;
        do
        {
            if(current == null)
                break;
            try
            {
                method = current.getDeclaredMethod(methodName, new Class[0]);
                break;
            }
            catch(NoSuchMethodException ex)
            {
                current = current.getSuperclass();
            }
        } while(true);
        return method != null && method.getReturnType() == java/lang/Object;
    }

    private ObjectMap javaSerializerByType;
    private KryoObjectInput objectInput;
    private KryoObjectOutput objectOutput;
}

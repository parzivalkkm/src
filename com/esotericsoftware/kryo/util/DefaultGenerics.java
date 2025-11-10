// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultGenerics.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.Kryo;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Generics

public final class DefaultGenerics
    implements Generics
{

    public DefaultGenerics(Kryo kryo)
    {
        genericTypes = new Generics.GenericType[16];
        depths = new int[16];
        arguments = new Type[16];
        this.kryo = kryo;
    }

    public void pushGenericType(Generics.GenericType fieldType)
    {
        int size = genericTypesSize;
        if(size + 1 == genericTypes.length)
        {
            Generics.GenericType genericTypesNew[] = new Generics.GenericType[genericTypes.length << 1];
            System.arraycopy(genericTypes, 0, genericTypesNew, 0, size);
            genericTypes = genericTypesNew;
            int depthsNew[] = new int[depths.length << 1];
            System.arraycopy(depths, 0, depthsNew, 0, size);
            depths = depthsNew;
        }
        genericTypesSize = size + 1;
        genericTypes[size] = fieldType;
        depths[size] = kryo.getDepth();
    }

    public void popGenericType()
    {
        int size = genericTypesSize;
        if(size == 0)
            return;
        size--;
        if(depths[size] < kryo.getDepth())
        {
            return;
        } else
        {
            genericTypes[size] = null;
            genericTypesSize = size;
            return;
        }
    }

    public Generics.GenericType[] nextGenericTypes()
    {
        int index = genericTypesSize;
        if(index > 0)
        {
            index--;
            Generics.GenericType genericType = genericTypes[index];
            if(genericType.arguments == null)
                return null;
            if(depths[index] == kryo.getDepth() - 1)
            {
                pushGenericType(genericType.arguments[genericType.arguments.length - 1]);
                return genericType.arguments;
            }
        }
        return null;
    }

    public Class nextGenericClass()
    {
        Generics.GenericType arguments[] = nextGenericTypes();
        if(arguments == null)
            return null;
        else
            return arguments[0].resolve(this);
    }

    public int pushTypeVariables(Generics.GenericsHierarchy hierarchy, Generics.GenericType args[])
    {
        if(hierarchy.total == 0 || hierarchy.rootTotal > args.length)
            return 0;
        int startSize = argumentsSize;
        int sizeNeeded = startSize + hierarchy.total;
        if(sizeNeeded > arguments.length)
        {
            Type newArray[] = new Type[Math.max(sizeNeeded, arguments.length << 1)];
            System.arraycopy(arguments, 0, newArray, 0, startSize);
            arguments = newArray;
        }
        int counts[] = hierarchy.counts;
        TypeVariable params[] = hierarchy.parameters;
        int i = 0;
        int p = 0;
        for(int n = args.length; i < n; i++)
        {
            Generics.GenericType arg = args[i];
            Class resolved = arg.resolve(this);
            if(resolved == null)
                continue;
            int count = counts[i];
            if(arg == null)
            {
                p += count;
                continue;
            }
            for(int nn = p + count; p < nn; p++)
            {
                arguments[argumentsSize] = params[p];
                arguments[argumentsSize + 1] = resolved;
                argumentsSize += 2;
            }

        }

        return argumentsSize - startSize;
    }

    public void popTypeVariables(int count)
    {
        int n = argumentsSize;
        int i = n - count;
        argumentsSize = i;
        while(i < n) 
            arguments[i++] = null;
    }

    public Class resolveTypeVariable(TypeVariable typeVariable)
    {
        for(int i = argumentsSize - 2; i >= 0; i -= 2)
        {
            Type arg = arguments[i];
            if(arg == typeVariable || arg.equals(typeVariable))
                return (Class)arguments[i + 1];
        }

        return null;
    }

    public int getGenericTypesSize()
    {
        return genericTypesSize;
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        for(int i = 0; i < argumentsSize; i += 2)
        {
            if(i != 0)
                buffer.append(", ");
            buffer.append(((TypeVariable)arguments[i]).getName());
            buffer.append("=");
            buffer.append(((Class)arguments[i + 1]).getSimpleName());
        }

        return buffer.toString();
    }

    private final Kryo kryo;
    private int genericTypesSize;
    private Generics.GenericType genericTypes[];
    private int depths[];
    private int argumentsSize;
    private Type arguments[];
}

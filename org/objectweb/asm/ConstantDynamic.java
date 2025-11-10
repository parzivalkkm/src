// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantDynamic.java

package org.objectweb.asm;

import java.util.Arrays;

// Referenced classes of package org.objectweb.asm:
//            Handle

public final class ConstantDynamic
{

    public transient ConstantDynamic(String name, String descriptor, Handle bootstrapMethod, Object bootstrapMethodArguments[])
    {
        this.name = name;
        this.descriptor = descriptor;
        this.bootstrapMethod = bootstrapMethod;
        this.bootstrapMethodArguments = bootstrapMethodArguments;
    }

    public String getName()
    {
        return name;
    }

    public String getDescriptor()
    {
        return descriptor;
    }

    public Handle getBootstrapMethod()
    {
        return bootstrapMethod;
    }

    public int getBootstrapMethodArgumentCount()
    {
        return bootstrapMethodArguments.length;
    }

    public Object getBootstrapMethodArgument(int index)
    {
        return bootstrapMethodArguments[index];
    }

    Object[] getBootstrapMethodArgumentsUnsafe()
    {
        return bootstrapMethodArguments;
    }

    public int getSize()
    {
        char firstCharOfDescriptor = descriptor.charAt(0);
        return firstCharOfDescriptor != 'J' && firstCharOfDescriptor != 'D' ? 1 : 2;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof ConstantDynamic))
        {
            return false;
        } else
        {
            ConstantDynamic constantDynamic = (ConstantDynamic)object;
            return name.equals(constantDynamic.name) && descriptor.equals(constantDynamic.descriptor) && bootstrapMethod.equals(constantDynamic.bootstrapMethod) && Arrays.equals(bootstrapMethodArguments, constantDynamic.bootstrapMethodArguments);
        }
    }

    public int hashCode()
    {
        return name.hashCode() ^ Integer.rotateLeft(descriptor.hashCode(), 8) ^ Integer.rotateLeft(bootstrapMethod.hashCode(), 16) ^ Integer.rotateLeft(Arrays.hashCode(bootstrapMethodArguments), 24);
    }

    public String toString()
    {
        return (new StringBuilder()).append(name).append(" : ").append(descriptor).append(' ').append(bootstrapMethod).append(' ').append(Arrays.toString(bootstrapMethodArguments)).toString();
    }

    private final String name;
    private final String descriptor;
    private final Handle bootstrapMethod;
    private final Object bootstrapMethodArguments[];
}

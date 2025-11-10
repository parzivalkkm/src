// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Handle.java

package org.objectweb.asm;


public final class Handle
{

    /**
     * @deprecated Method Handle is deprecated
     */

    public Handle(int tag, String owner, String name, String descriptor)
    {
        this(tag, owner, name, descriptor, tag == 9);
    }

    public Handle(int tag, String owner, String name, String descriptor, boolean isInterface)
    {
        this.tag = tag;
        this.owner = owner;
        this.name = name;
        this.descriptor = descriptor;
        this.isInterface = isInterface;
    }

    public int getTag()
    {
        return tag;
    }

    public String getOwner()
    {
        return owner;
    }

    public String getName()
    {
        return name;
    }

    public String getDesc()
    {
        return descriptor;
    }

    public boolean isInterface()
    {
        return isInterface;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(!(object instanceof Handle))
        {
            return false;
        } else
        {
            Handle handle = (Handle)object;
            return tag == handle.tag && isInterface == handle.isInterface && owner.equals(handle.owner) && name.equals(handle.name) && descriptor.equals(handle.descriptor);
        }
    }

    public int hashCode()
    {
        return tag + (isInterface ? 64 : 0) + owner.hashCode() * name.hashCode() * descriptor.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append(owner).append('.').append(name).append(descriptor).append(" (").append(tag).append(isInterface ? " itf" : "").append(')').toString();
    }

    private final int tag;
    private final String owner;
    private final String name;
    private final String descriptor;
    private final boolean isInterface;
}

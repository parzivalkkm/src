// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KeyedObject.java

package org.jfree.data;

import java.io.Serializable;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

public class KeyedObject
    implements Cloneable, PublicCloneable, Serializable
{

    public KeyedObject(Comparable key, Object object)
    {
        this.key = key;
        this.object = object;
    }

    public Comparable getKey()
    {
        return key;
    }

    public Object getObject()
    {
        return object;
    }

    public void setObject(Object object)
    {
        this.object = object;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        KeyedObject clone = (KeyedObject)super.clone();
        if(object instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)object;
            clone.object = pc.clone();
        }
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof KeyedObject))
            return false;
        KeyedObject that = (KeyedObject)obj;
        if(!ObjectUtilities.equal(key, that.key))
            return false;
        return ObjectUtilities.equal(object, that.object);
    }

    private static final long serialVersionUID = 0x2529eb95254c5a67L;
    private Comparable key;
    private Object object;
}

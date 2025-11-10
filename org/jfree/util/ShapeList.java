// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeList.java

package org.jfree.util;

import java.awt.Shape;
import java.io.*;
import org.jfree.io.SerialUtilities;

// Referenced classes of package org.jfree.util:
//            AbstractObjectList, ShapeUtilities

public class ShapeList extends AbstractObjectList
{

    public ShapeList()
    {
    }

    public Shape getShape(int index)
    {
        return (Shape)get(index);
    }

    public void setShape(int index, Shape shape)
    {
        set(index, shape);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ShapeList))
            return false;
        ShapeList that = (ShapeList)obj;
        int listSize = size();
        for(int i = 0; i < listSize; i++)
            if(!ShapeUtilities.equal((Shape)get(i), (Shape)that.get(i)))
                return false;

        return true;
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        int count = size();
        stream.writeInt(count);
        for(int i = 0; i < count; i++)
        {
            Shape shape = getShape(i);
            if(shape != null)
            {
                stream.writeInt(i);
                SerialUtilities.writeShape(shape, stream);
            } else
            {
                stream.writeInt(-1);
            }
        }

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        int count = stream.readInt();
        for(int i = 0; i < count; i++)
        {
            int index = stream.readInt();
            if(index != -1)
                setShape(index, SerialUtilities.readShape(stream));
        }

    }
}

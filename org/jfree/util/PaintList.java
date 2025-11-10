// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaintList.java

package org.jfree.util;

import java.awt.Paint;
import java.io.*;
import org.jfree.io.SerialUtilities;

// Referenced classes of package org.jfree.util:
//            AbstractObjectList, PaintUtilities

public class PaintList extends AbstractObjectList
{

    public PaintList()
    {
    }

    public Paint getPaint(int index)
    {
        return (Paint)get(index);
    }

    public void setPaint(int index, Paint paint)
    {
        set(index, paint);
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(obj == this)
            return true;
        if(obj instanceof PaintList)
        {
            PaintList that = (PaintList)obj;
            int listSize = size();
            for(int i = 0; i < listSize; i++)
                if(!PaintUtilities.equal(getPaint(i), that.getPaint(i)))
                    return false;

        }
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
            Paint paint = getPaint(i);
            if(paint != null)
            {
                stream.writeInt(i);
                SerialUtilities.writePaint(paint, stream);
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
                setPaint(index, SerialUtilities.readPaint(stream));
        }

    }
}

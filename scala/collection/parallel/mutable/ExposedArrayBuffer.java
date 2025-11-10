// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel.mutable;

import scala.Array$;
import scala.collection.SeqLike;
import scala.collection.generic.Sizing;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.ResizableArray;

public class ExposedArrayBuffer extends ArrayBuffer
    implements Sizing
{

    public Object[] internalArray()
    {
        return array();
    }

    public void setInternalSize(int s)
    {
        size0_$eq(s);
    }

    public void sizeHint(int len)
    {
        if(len > size() && len >= 1)
        {
            Object newarray[] = new Object[len];
            Array$.MODULE$.copy(((Object) (array())), 0, ((Object) (newarray)), 0, size0());
            array_$eq(newarray);
        }
    }

    public ExposedArrayBuffer()
    {
    }
}

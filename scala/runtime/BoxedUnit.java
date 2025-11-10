// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package scala.runtime;

import java.io.Serializable;

public final class BoxedUnit
    implements Serializable
{

    private BoxedUnit()
    {
    }

    public boolean equals(Object obj)
    {
        return this == obj;
    }

    public int hashCode()
    {
        return 0;
    }

    public String toString()
    {
        return "()";
    }

    private static final long serialVersionUID = 0x74a67d471deccb9aL;
    public static final BoxedUnit UNIT = new BoxedUnit();
    public static final Class TYPE;

    static 
    {
        TYPE = Void.TYPE;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneralConstObject.java

package soot.jimple.toolkits.pointer.representations;

import soot.G;
import soot.Type;

// Referenced classes of package soot.jimple.toolkits.pointer.representations:
//            ConstantObject

public class GeneralConstObject extends ConstantObject
{

    public GeneralConstObject(Type t, String n)
    {
        type = t;
        name = n;
        id = G.v().GeneralConstObject_counter++;
    }

    public Type getType()
    {
        return type;
    }

    public String toString()
    {
        return name;
    }

    public int hashCode()
    {
        return id;
    }

    public boolean equals(Object other)
    {
        return this == other;
    }

    private Type type;
    private String name;
    private int id;
}

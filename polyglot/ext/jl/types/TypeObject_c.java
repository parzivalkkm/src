// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeObject_c.java

package polyglot.ext.jl.types;

import java.io.*;
import polyglot.types.TypeObject;
import polyglot.types.TypeSystem;
import polyglot.util.*;

public abstract class TypeObject_c
    implements TypeObject
{

    protected TypeObject_c()
    {
    }

    public TypeObject_c(TypeSystem ts)
    {
        this(ts, null);
    }

    public TypeObject_c(TypeSystem ts, Position pos)
    {
        this.ts = ts;
        position = pos;
    }

    public Object copy()
    {
        return (TypeObject_c)super.clone();
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone() weirdness.");
    }

    public TypeSystem typeSystem()
    {
        return ts;
    }

    public Position position()
    {
        return position;
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        if(in instanceof TypeInputStream)
            ts = ((TypeInputStream)in).getTypeSystem();
        in.defaultReadObject();
    }

    public final boolean equals(Object o)
    {
        return (o instanceof TypeObject) && ts.equals(this, (TypeObject)o);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    public boolean equalsImpl(TypeObject t)
    {
        return t == this;
    }

    void equalsImpl(Object obj)
    {
    }

    protected transient TypeSystem ts;
    protected Position position;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Local.java

package soot;

import soot.util.Numberable;

// Referenced classes of package soot:
//            Value, Immediate, Type

public interface Local
    extends Value, Numberable, Immediate
{

    public abstract String getName();

    public abstract void setName(String s);

    public abstract void setType(Type type);

    public abstract boolean isStackLocal();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootFieldRef.java

package soot;


// Referenced classes of package soot:
//            SootClass, Type, SootField

public interface SootFieldRef
{

    public abstract SootClass declaringClass();

    public abstract String name();

    public abstract Type type();

    public abstract boolean isStatic();

    public abstract String getSignature();

    public abstract SootField resolve();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJBBFactory.java

package soot.javaToJimple;


// Referenced classes of package soot.javaToJimple:
//            AbstractJimpleBodyBuilder

public abstract class AbstractJBBFactory
{

    public AbstractJBBFactory()
    {
    }

    protected abstract AbstractJimpleBodyBuilder createJimpleBodyBuilder();
}

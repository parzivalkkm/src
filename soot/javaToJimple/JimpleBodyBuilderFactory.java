// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleBodyBuilderFactory.java

package soot.javaToJimple;


// Referenced classes of package soot.javaToJimple:
//            AbstractJBBFactory, JimpleBodyBuilder, AbstractJimpleBodyBuilder

public class JimpleBodyBuilderFactory extends AbstractJBBFactory
{

    public JimpleBodyBuilderFactory()
    {
    }

    protected AbstractJimpleBodyBuilder createJimpleBodyBuilder()
    {
        return new JimpleBodyBuilder();
    }
}

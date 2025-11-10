// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitModel.java

package ch.qos.logback.core.model;


// Referenced classes of package ch.qos.logback.core.model:
//            ComponentModel, Model

public class ImplicitModel extends ComponentModel
{

    public ImplicitModel()
    {
    }

    protected ImplicitModel makeNewInstance()
    {
        return new ImplicitModel();
    }

    protected volatile ComponentModel makeNewInstance()
    {
        return makeNewInstance();
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x4c6d3b990928dda1L;
}

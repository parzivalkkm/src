// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElseModel.java

package ch.qos.logback.core.model.conditional;

import ch.qos.logback.core.model.Model;

public class ElseModel extends Model
{

    public ElseModel()
    {
    }

    protected ElseModel makeNewInstance()
    {
        return new ElseModel();
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 0x8b49f9500900a83aL;
}

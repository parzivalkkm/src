// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n.filter;


public class TrustedInput
{

    public TrustedInput(Object obj)
    {
        input = obj;
    }

    public Object getInput()
    {
        return input;
    }

    public String toString()
    {
        return input.toString();
    }

    protected Object input;
}

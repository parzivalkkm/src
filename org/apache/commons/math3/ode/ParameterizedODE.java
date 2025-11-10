// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterizedODE.java

package org.apache.commons.math3.ode;


// Referenced classes of package org.apache.commons.math3.ode:
//            Parameterizable, UnknownParameterException

public interface ParameterizedODE
    extends Parameterizable
{

    public abstract double getParameter(String s)
        throws UnknownParameterException;

    public abstract void setParameter(String s, double d)
        throws UnknownParameterException;
}

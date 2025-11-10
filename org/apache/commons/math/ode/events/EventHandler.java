// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventHandler.java

package org.apache.commons.math.ode.events;


// Referenced classes of package org.apache.commons.math.ode.events:
//            EventException

public interface EventHandler
{

    public abstract double g(double d, double ad[])
        throws EventException;

    public abstract int eventOccurred(double d, double ad[], boolean flag)
        throws EventException;

    public abstract void resetState(double d, double ad[])
        throws EventException;

    public static final int STOP = 0;
    public static final int RESET_STATE = 1;
    public static final int RESET_DERIVATIVES = 2;
    public static final int CONTINUE = 3;
}

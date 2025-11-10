// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventHandlerWithJacobians.java

package org.apache.commons.math.ode.jacobians;

import org.apache.commons.math.ode.events.EventException;

public interface EventHandlerWithJacobians
{

    public abstract double g(double d, double ad[], double ad1[][], double ad2[][])
        throws EventException;

    public abstract int eventOccurred(double d, double ad[], double ad1[][], double ad2[][], boolean flag)
        throws EventException;

    public abstract void resetState(double d, double ad[], double ad1[][], double ad2[][])
        throws EventException;

    public static final int STOP = 0;
    public static final int RESET_STATE = 1;
    public static final int RESET_DERIVATIVES = 2;
    public static final int CONTINUE = 3;
}

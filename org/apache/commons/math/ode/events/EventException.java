// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventException.java

package org.apache.commons.math.ode.events;

import org.apache.commons.math.MathException;

public class EventException extends MathException
{

    public transient EventException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    public EventException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xf388e5f22aa62826L;
}

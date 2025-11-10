// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathConfigurationException.java

package org.apache.commons.math;

import java.io.Serializable;

// Referenced classes of package org.apache.commons.math:
//            MathException

public class MathConfigurationException extends MathException
    implements Serializable
{

    public MathConfigurationException()
    {
    }

    public transient MathConfigurationException(String pattern, Object arguments[])
    {
        super(pattern, arguments);
    }

    public MathConfigurationException(Throwable cause)
    {
        super(cause);
    }

    public transient MathConfigurationException(Throwable cause, String pattern, Object arguments[])
    {
        super(cause, pattern, arguments);
    }

    private static final long serialVersionUID = 0x49048501fae12846L;
}

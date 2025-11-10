// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LegacyAbstractLogger.java

package org.slf4j.helpers;

import org.slf4j.Marker;

// Referenced classes of package org.slf4j.helpers:
//            AbstractLogger

public abstract class LegacyAbstractLogger extends AbstractLogger
{

    public LegacyAbstractLogger()
    {
    }

    public boolean isTraceEnabled(Marker marker)
    {
        return isTraceEnabled();
    }

    public boolean isDebugEnabled(Marker marker)
    {
        return isDebugEnabled();
    }

    public boolean isInfoEnabled(Marker marker)
    {
        return isInfoEnabled();
    }

    public boolean isWarnEnabled(Marker marker)
    {
        return isWarnEnabled();
    }

    public boolean isErrorEnabled(Marker marker)
    {
        return isErrorEnabled();
    }

    private static final long serialVersionUID = 0x9e4633b754b46f4aL;
}

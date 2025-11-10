// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoStackTrace.scala

package scala.util.control;

import scala.Serializable;
import scala.sys.BooleanProp;
import scala.sys.SystemProperties$;

public final class NoStackTrace$
    implements Serializable
{

    public final boolean noSuppression()
    {
        return _noSuppression();
    }

    private final boolean _noSuppression()
    {
        return _noSuppression;
    }

    private final void _noSuppression_$eq(boolean x$1)
    {
        _noSuppression = x$1;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private NoStackTrace$()
    {
        _noSuppression = false;
        _noSuppression_$eq(SystemProperties$.MODULE$.noTraceSupression().value());
    }

    public static final NoStackTrace$ MODULE$ = this;
    private boolean _noSuppression;

    static 
    {
        new NoStackTrace$();
    }
}

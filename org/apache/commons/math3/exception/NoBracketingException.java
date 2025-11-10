// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoBracketingException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalArgumentException

public class NoBracketingException extends MathIllegalArgumentException
{

    public NoBracketingException(double lo, double hi, double fLo, double fHi)
    {
        this(((Localizable) (LocalizedFormats.SAME_SIGN_AT_ENDPOINTS)), lo, hi, fLo, fHi, new Object[0]);
    }

    public transient NoBracketingException(Localizable specific, double lo, double hi, double fLo, 
            double fHi, Object args[])
    {
        super(specific, new Object[] {
            Double.valueOf(lo), Double.valueOf(hi), Double.valueOf(fLo), Double.valueOf(fHi), args
        });
        this.lo = lo;
        this.hi = hi;
        this.fLo = fLo;
        this.fHi = fHi;
    }

    public double getLo()
    {
        return lo;
    }

    public double getHi()
    {
        return hi;
    }

    public double getFLo()
    {
        return fLo;
    }

    public double getFHi()
    {
        return fHi;
    }

    private static final long serialVersionUID = 0xcda20c9f44e68f35L;
    private final double lo;
    private final double hi;
    private final double fLo;
    private final double fHi;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldElement.java

package org.apache.commons.math3;

import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.NullArgumentException;

// Referenced classes of package org.apache.commons.math3:
//            Field

public interface FieldElement
{

    public abstract Object add(Object obj)
        throws NullArgumentException;

    public abstract Object subtract(Object obj)
        throws NullArgumentException;

    public abstract Object negate();

    public abstract Object multiply(int i);

    public abstract Object multiply(Object obj)
        throws NullArgumentException;

    public abstract Object divide(Object obj)
        throws NullArgumentException, MathArithmeticException;

    public abstract Object reciprocal()
        throws MathArithmeticException;

    public abstract Field getField();
}

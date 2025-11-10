// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldElement.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            Field

public interface FieldElement
{

    public abstract Object add(Object obj);

    public abstract Object subtract(Object obj);

    public abstract Object multiply(Object obj);

    public abstract Object divide(Object obj)
        throws ArithmeticException;

    public abstract Field getField();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingularMatrixException.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            InvalidMatrixException

public class SingularMatrixException extends InvalidMatrixException
{

    public SingularMatrixException()
    {
        super("matrix is singular", new Object[0]);
    }

    private static final long serialVersionUID = 0x99980436a0303640L;
}

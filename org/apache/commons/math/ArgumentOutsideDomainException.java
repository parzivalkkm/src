// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArgumentOutsideDomainException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            FunctionEvaluationException

public class ArgumentOutsideDomainException extends FunctionEvaluationException
{

    public ArgumentOutsideDomainException(double argument, double lower, double upper)
    {
        super(argument, "Argument {0} outside domain [{1} ; {2}]", new Object[] {
            Double.valueOf(argument), Double.valueOf(lower), Double.valueOf(upper)
        });
    }

    private static final long serialVersionUID = 0xbb15520306445ef6L;
}

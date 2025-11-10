// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonMonotonicSequenceException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.exception:
//            MathIllegalNumberException

public class NonMonotonicSequenceException extends MathIllegalNumberException
{

    public NonMonotonicSequenceException(Number wrong, Number previous, int index)
    {
        this(wrong, previous, index, org.apache.commons.math3.util.MathArrays.OrderDirection.INCREASING, true);
    }

    public NonMonotonicSequenceException(Number wrong, Number previous, int index, org.apache.commons.math3.util.MathArrays.OrderDirection direction, boolean strict)
    {
        super(direction != org.apache.commons.math3.util.MathArrays.OrderDirection.INCREASING ? ((org.apache.commons.math3.exception.util.Localizable) (strict ? ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.NOT_STRICTLY_DECREASING_SEQUENCE)) : ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.NOT_DECREASING_SEQUENCE)))) : ((org.apache.commons.math3.exception.util.Localizable) (strict ? ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.NOT_STRICTLY_INCREASING_SEQUENCE)) : ((org.apache.commons.math3.exception.util.Localizable) (LocalizedFormats.NOT_INCREASING_SEQUENCE)))), wrong, new Object[] {
            previous, Integer.valueOf(index), Integer.valueOf(index - 1)
        });
        this.direction = direction;
        this.strict = strict;
        this.index = index;
        this.previous = previous;
    }

    public org.apache.commons.math3.util.MathArrays.OrderDirection getDirection()
    {
        return direction;
    }

    public boolean getStrict()
    {
        return strict;
    }

    public int getIndex()
    {
        return index;
    }

    public Number getPrevious()
    {
        return previous;
    }

    private static final long serialVersionUID = 0x31ea934592847abfL;
    private final org.apache.commons.math3.util.MathArrays.OrderDirection direction;
    private final boolean strict;
    private final int index;
    private final Number previous;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultTransformer.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            NumberTransformer

public class DefaultTransformer
    implements NumberTransformer, Serializable
{

    public DefaultTransformer()
    {
    }

    public double transform(Object o)
        throws NullArgumentException, MathIllegalArgumentException
    {
        if(o == null)
            throw new NullArgumentException(LocalizedFormats.OBJECT_TRANSFORMATION, new Object[0]);
        if(o instanceof Number)
            return ((Number)o).doubleValue();
        try
        {
            return Double.parseDouble(o.toString());
        }
        catch(NumberFormatException e)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.CANNOT_TRANSFORM_TO_DOUBLE, new Object[] {
                o.toString()
            });
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        else
            return other instanceof DefaultTransformer;
    }

    public int hashCode()
    {
        return 0x17f5ed57;
    }

    private static final long serialVersionUID = 0x37c9b055d20f3a87L;
}

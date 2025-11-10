// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultTransformer.java

package org.apache.commons.math.util;

import java.io.Serializable;
import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.util:
//            NumberTransformer

public class DefaultTransformer
    implements NumberTransformer, Serializable
{

    public DefaultTransformer()
    {
    }

    public double transform(Object o)
        throws MathException
    {
        if(o == null)
            throw new MathException("Conversion Exception in Transformation, Object is null", new Object[0]);
        if(o instanceof Number)
            return ((Number)o).doubleValue();
        try
        {
            return Double.valueOf(o.toString()).doubleValue();
        }
        catch(NumberFormatException e)
        {
            throw new MathException(e, "Conversion Exception in Transformation: {0}", new Object[] {
                e.getMessage()
            });
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other == null)
            return false;
        else
            return other instanceof DefaultTransformer;
    }

    public int hashCode()
    {
        return 0x17f5ed57;
    }

    private static final long serialVersionUID = 0x37c9b055d20f3a87L;
}

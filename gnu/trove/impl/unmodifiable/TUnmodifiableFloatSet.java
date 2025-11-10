// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableFloatSet.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.set.TFloatSet;
import java.io.Serializable;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableFloatCollection

public class TUnmodifiableFloatSet extends TUnmodifiableFloatCollection
    implements TFloatSet, Serializable
{

    public TUnmodifiableFloatSet(TFloatSet s)
    {
        super(s);
    }

    public boolean equals(Object o)
    {
        return o == this || c.equals(o);
    }

    public int hashCode()
    {
        return c.hashCode();
    }

    private static final long serialVersionUID = 0x801d92d18f9b8055L;
}

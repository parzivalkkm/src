// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessFloatList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TFloatList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableFloatList

public class TUnmodifiableRandomAccessFloatList extends TUnmodifiableFloatList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessFloatList(TFloatList list)
    {
        super(list);
    }

    public TFloatList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessFloatList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableFloatList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

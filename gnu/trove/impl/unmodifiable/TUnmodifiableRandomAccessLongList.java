// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessLongList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TLongList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableLongList

public class TUnmodifiableRandomAccessLongList extends TUnmodifiableLongList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessLongList(TLongList list)
    {
        super(list);
    }

    public TLongList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessLongList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableLongList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

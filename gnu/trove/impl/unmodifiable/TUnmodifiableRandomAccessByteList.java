// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessByteList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TByteList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableByteList

public class TUnmodifiableRandomAccessByteList extends TUnmodifiableByteList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessByteList(TByteList list)
    {
        super(list);
    }

    public TByteList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessByteList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableByteList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

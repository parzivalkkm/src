// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessCharList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TCharList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableCharList

public class TUnmodifiableRandomAccessCharList extends TUnmodifiableCharList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessCharList(TCharList list)
    {
        super(list);
    }

    public TCharList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessCharList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableCharList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

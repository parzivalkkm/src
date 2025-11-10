// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessIntList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TIntList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableIntList

public class TUnmodifiableRandomAccessIntList extends TUnmodifiableIntList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessIntList(TIntList list)
    {
        super(list);
    }

    public TIntList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessIntList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableIntList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

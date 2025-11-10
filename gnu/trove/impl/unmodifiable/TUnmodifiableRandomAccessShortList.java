// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessShortList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TShortList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableShortList

public class TUnmodifiableRandomAccessShortList extends TUnmodifiableShortList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessShortList(TShortList list)
    {
        super(list);
    }

    public TShortList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessShortList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableShortList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

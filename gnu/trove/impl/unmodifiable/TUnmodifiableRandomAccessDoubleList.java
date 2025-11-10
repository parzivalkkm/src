// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnmodifiableRandomAccessDoubleList.java

package gnu.trove.impl.unmodifiable;

import gnu.trove.list.TDoubleList;
import java.util.RandomAccess;

// Referenced classes of package gnu.trove.impl.unmodifiable:
//            TUnmodifiableDoubleList

public class TUnmodifiableRandomAccessDoubleList extends TUnmodifiableDoubleList
    implements RandomAccess
{

    public TUnmodifiableRandomAccessDoubleList(TDoubleList list)
    {
        super(list);
    }

    public TDoubleList subList(int fromIndex, int toIndex)
    {
        return new TUnmodifiableRandomAccessDoubleList(list.subList(fromIndex, toIndex));
    }

    private Object writeReplace()
    {
        return new TUnmodifiableDoubleList(list);
    }

    private static final long serialVersionUID = 0xdcb7e7951f48464fL;
}

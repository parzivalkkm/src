// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import java.util.*;

// Referenced classes of package org.bouncycastle.util:
//            Store, Selector

public class CollectionStore
    implements Store
{

    public CollectionStore(Collection collection)
    {
        _local = new ArrayList(collection);
    }

    public Collection getMatches(Selector selector)
    {
        if(selector == null)
            return new ArrayList(_local);
        ArrayList arraylist = new ArrayList();
        Iterator iterator = _local.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object obj = iterator.next();
            if(selector.match(obj))
                arraylist.add(obj);
        } while(true);
        return arraylist;
    }

    private Collection _local;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterAttachableImpl.java

package ch.qos.logback.core.spi;

import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.util.COWArrayList;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.spi:
//            FilterReply, FilterAttachable

public final class FilterAttachableImpl
    implements FilterAttachable
{

    public FilterAttachableImpl()
    {
        filterList = new COWArrayList(new Filter[0]);
    }

    public void addFilter(Filter newFilter)
    {
        filterList.add(newFilter);
    }

    public void clearAllFilters()
    {
        filterList.clear();
    }

    public FilterReply getFilterChainDecision(Object event)
    {
        Filter filterArrray[] = (Filter[])filterList.asTypedArray();
        int len = filterArrray.length;
        for(int i = 0; i < len; i++)
        {
            FilterReply r = filterArrray[i].decide(event);
            if(r == FilterReply.DENY || r == FilterReply.ACCEPT)
                return r;
        }

        return FilterReply.NEUTRAL;
    }

    public List getCopyOfAttachedFiltersList()
    {
        return new ArrayList(filterList);
    }

    COWArrayList filterList;
}

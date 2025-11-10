// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChainedModelFilter.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.spi.FilterReply;
import java.util.*;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            AllowModelFilter, DenyModelFilter, DenyAllModelFilter, AllowAllModelFilter, 
//            ModelFilter

public class ChainedModelFilter
    implements ModelFilter
{

    public ChainedModelFilter()
    {
        modelFilters = new ArrayList();
    }

    public static ChainedModelFilter newInstance()
    {
        return new ChainedModelFilter();
    }

    public ChainedModelFilter allow(Class allowedType)
    {
        modelFilters.add(new AllowModelFilter(allowedType));
        return this;
    }

    public ChainedModelFilter deny(Class allowedType)
    {
        modelFilters.add(new DenyModelFilter(allowedType));
        return this;
    }

    public ChainedModelFilter denyAll()
    {
        modelFilters.add(new DenyAllModelFilter());
        return this;
    }

    public ChainedModelFilter allowAll()
    {
        modelFilters.add(new AllowAllModelFilter());
        return this;
    }

    public FilterReply decide(Model model)
    {
        Iterator iterator = modelFilters.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ModelFilter modelFilter = (ModelFilter)iterator.next();
            FilterReply reply = modelFilter.decide(model);
            static class _cls1
            {

                static final int $SwitchMap$ch$qos$logback$core$spi$FilterReply[];

                static 
                {
                    $SwitchMap$ch$qos$logback$core$spi$FilterReply = new int[FilterReply.values().length];
                    try
                    {
                        $SwitchMap$ch$qos$logback$core$spi$FilterReply[FilterReply.ACCEPT.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$ch$qos$logback$core$spi$FilterReply[FilterReply.DENY.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$ch$qos$logback$core$spi$FilterReply[FilterReply.NEUTRAL.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                }
            }

            switch(_cls1..SwitchMap.ch.qos.logback.core.spi.FilterReply[reply.ordinal()])
            {
            case 1: // '\001'
            case 2: // '\002'
                return reply;
            }
        } while(true);
        return FilterReply.NEUTRAL;
    }

    List modelFilters;
}

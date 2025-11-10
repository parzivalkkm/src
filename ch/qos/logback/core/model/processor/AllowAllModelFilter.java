// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllowAllModelFilter.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.spi.FilterReply;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            ModelFilter

public class AllowAllModelFilter
    implements ModelFilter
{

    public AllowAllModelFilter()
    {
    }

    public FilterReply decide(Model model)
    {
        return FilterReply.ACCEPT;
    }
}

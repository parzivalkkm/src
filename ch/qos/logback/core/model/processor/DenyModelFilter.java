// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DenyModelFilter.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.spi.FilterReply;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            ModelFilter

public class DenyModelFilter
    implements ModelFilter
{

    DenyModelFilter(Class deniedModelType)
    {
        this.deniedModelType = deniedModelType;
    }

    public FilterReply decide(Model model)
    {
        if(model.getClass() == deniedModelType)
            return FilterReply.DENY;
        else
            return FilterReply.NEUTRAL;
    }

    final Class deniedModelType;
}

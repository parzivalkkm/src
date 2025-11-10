// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextPropertyAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.ActionException;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            Action

public class ContextPropertyAction extends Action
{

    public ContextPropertyAction()
    {
    }

    public void begin(SaxEventInterpretationContext ec, String name, Attributes attributes)
        throws ActionException
    {
        addError("The [contextProperty] element has been removed. Please use [property] element instead");
    }

    public void end(SaxEventInterpretationContext saxeventinterpretationcontext, String s)
        throws ActionException
    {
    }
}

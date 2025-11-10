// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShutdownHookAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.ShutdownHookModel;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, Action

public class ShutdownHookAction extends BaseModelAction
{

    public ShutdownHookAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        return true;
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        ShutdownHookModel shutdownHookModel = new ShutdownHookModel();
        String className = attributes.getValue("class");
        shutdownHookModel.setClassName(className);
        return shutdownHookModel;
    }
}

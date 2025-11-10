// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppenderRefAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.JoranConstants;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.AppenderRefModel;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, PreconditionValidator

public class AppenderRefAction extends BaseModelAction
{

    public AppenderRefAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext intercon, String name, Attributes attributes)
    {
        PreconditionValidator pv = new PreconditionValidator(this, intercon, name, attributes);
        pv.validateRefAttribute();
        return pv.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        AppenderRefModel arm = new AppenderRefModel();
        String ref = attributes.getValue("ref");
        arm.setRef(ref);
        return arm;
    }
}

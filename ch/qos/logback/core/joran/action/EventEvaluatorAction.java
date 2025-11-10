// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventEvaluatorAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.EventEvaluatorModel;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, PreconditionValidator, Action

public class EventEvaluatorAction extends BaseModelAction
{

    public EventEvaluatorAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext intercon, String name, Attributes attributes)
    {
        PreconditionValidator pv = new PreconditionValidator(this, intercon, name, attributes);
        pv.validateNameAttribute();
        return pv.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        EventEvaluatorModel eem = new EventEvaluatorModel();
        eem.setClassName(attributes.getValue("class"));
        eem.setName(attributes.getValue("name"));
        return eem;
    }
}

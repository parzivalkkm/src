// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReceiverAction.java

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.classic.model.ReceiverModel;
import ch.qos.logback.core.joran.action.*;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

public class ReceiverAction extends BaseModelAction
{

    public ReceiverAction()
    {
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        ReceiverModel rm = new ReceiverModel();
        rm.setClassName(attributes.getValue("class"));
        return rm;
    }

    protected boolean validPreconditions(SaxEventInterpretationContext seic, String name, Attributes attributes)
    {
        PreconditionValidator validator = new PreconditionValidator(this, seic, name, attributes);
        validator.validateClassAttribute();
        return validator.isValid();
    }
}

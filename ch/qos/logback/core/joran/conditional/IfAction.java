// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfAction.java

package ch.qos.logback.core.joran.conditional;

import ch.qos.logback.core.joran.action.BaseModelAction;
import ch.qos.logback.core.joran.action.PreconditionValidator;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.conditional.IfModel;
import org.xml.sax.Attributes;

public class IfAction extends BaseModelAction
{

    public IfAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpcont, String name, Attributes attributes)
    {
        PreconditionValidator pv = new PreconditionValidator(this, interpcont, name, attributes);
        pv.generic("condition");
        return pv.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        IfModel ifModel = new IfModel();
        String condition = attributes.getValue("condition");
        ifModel.setCondition(condition);
        return ifModel;
    }

    public static final String CONDITION_ATTRIBUTE = "condition";
}

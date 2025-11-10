// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThenAction.java

package ch.qos.logback.core.joran.conditional;

import ch.qos.logback.core.joran.action.BaseModelAction;
import ch.qos.logback.core.joran.action.PreconditionValidator;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.conditional.ThenModel;
import org.xml.sax.Attributes;

public class ThenAction extends BaseModelAction
{

    public ThenAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpcont, String name, Attributes attributes)
    {
        PreconditionValidator pv = new PreconditionValidator(this, interpcont, name, attributes);
        pv.validateZeroAttributes();
        return pv.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        ThenModel thenModel = new ThenModel();
        return thenModel;
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceNumberGeneratorAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.SequenceNumberGeneratorModel;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, Action, PreconditionValidator

public class SequenceNumberGeneratorAction extends BaseModelAction
{

    public SequenceNumberGeneratorAction()
    {
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        SequenceNumberGeneratorModel sngm = new SequenceNumberGeneratorModel();
        sngm.setClassName(attributes.getValue("class"));
        return sngm;
    }

    protected boolean validPreconditions(SaxEventInterpretationContext seic, String name, Attributes attributes)
    {
        PreconditionValidator validator = new PreconditionValidator(this, seic, name, attributes);
        validator.validateClassAttribute();
        return validator.isValid();
    }
}

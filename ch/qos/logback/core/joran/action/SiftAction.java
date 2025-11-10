// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiftAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.SiftModel;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, PreconditionValidator

public class SiftAction extends BaseModelAction
{

    public SiftAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext intercon, String name, Attributes attributes)
    {
        PreconditionValidator pv = new PreconditionValidator(this, intercon, name, attributes);
        pv.validateZeroAttributes();
        return pv.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String localName, Attributes attributes)
    {
        SiftModel siftModel = new SiftModel();
        return siftModel;
    }
}

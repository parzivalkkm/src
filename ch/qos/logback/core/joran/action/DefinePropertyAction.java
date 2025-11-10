// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefinePropertyAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.DefineModel;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, PreconditionValidator, Action

public class DefinePropertyAction extends BaseModelAction
{

    public DefinePropertyAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext ic, String name, Attributes attributes)
    {
        PreconditionValidator validator = new PreconditionValidator(this, ic, name, attributes);
        validator.validateClassAttribute();
        validator.validateNameAttribute();
        return validator.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        DefineModel defineModel = new DefineModel();
        defineModel.setClassName(attributes.getValue("class"));
        defineModel.setName(attributes.getValue("name"));
        defineModel.setScopeStr(attributes.getValue("scope"));
        return defineModel;
    }
}

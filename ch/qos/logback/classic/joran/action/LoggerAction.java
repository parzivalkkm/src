// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerAction.java

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.classic.model.LoggerModel;
import ch.qos.logback.core.joran.JoranConstants;
import ch.qos.logback.core.joran.action.*;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

public class LoggerAction extends BaseModelAction
{

    public LoggerAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext ic, String name, Attributes attributes)
    {
        PreconditionValidator validator = new PreconditionValidator(this, ic, name, attributes);
        validator.validateNameAttribute();
        return validator.isValid();
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        LoggerModel loggerModel = new LoggerModel();
        String nameStr = attributes.getValue("name");
        loggerModel.setName(nameStr);
        String levelStr = attributes.getValue("level");
        loggerModel.setLevel(levelStr);
        String additivityStr = attributes.getValue("additivity");
        loggerModel.setAdditivity(additivityStr);
        return loggerModel;
    }
}

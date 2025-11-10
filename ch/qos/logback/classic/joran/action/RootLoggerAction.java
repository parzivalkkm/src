// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootLoggerAction.java

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.model.RootLoggerModel;
import ch.qos.logback.core.joran.JoranConstants;
import ch.qos.logback.core.joran.action.BaseModelAction;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.spi.ErrorCodes;
import org.xml.sax.Attributes;

public class RootLoggerAction extends BaseModelAction
{

    public RootLoggerAction()
    {
        inError = false;
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpcont, String name, Attributes attributes)
    {
        String levelStr = attributes.getValue("level");
        if("NULL".equalsIgnoreCase(levelStr) || "INHERITED".equalsIgnoreCase(levelStr))
        {
            addError("The level for the ROOT logger cannot be set to NULL or INHERITED. Ignoring.");
            return false;
        } else
        {
            return true;
        }
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        RootLoggerModel rootLoggerModel = new RootLoggerModel();
        String levelStr = attributes.getValue("level");
        rootLoggerModel.setLevel(levelStr);
        return rootLoggerModel;
    }

    Logger root;
    boolean inError;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsertFromJNDIAction.java

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.core.joran.action.*;
import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.InsertFromJNDIModel;
import ch.qos.logback.core.model.Model;
import org.xml.sax.Attributes;

public class InsertFromJNDIAction extends BaseModelAction
{

    public InsertFromJNDIAction()
    {
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        InsertFromJNDIModel ifjm = new InsertFromJNDIModel();
        ifjm.setEnvEntryName(attributes.getValue("env-entry-name"));
        ifjm.setAs(attributes.getValue("as"));
        ifjm.setScopeStr(attributes.getValue("scope"));
        return ifjm;
    }

    protected boolean validPreconditions(SaxEventInterpretationContext seic, String name, Attributes attributes)
    {
        PreconditionValidator validator = new PreconditionValidator(this, seic, name, attributes);
        validator.generic("env-entry-name");
        validator.generic("as");
        return validator.isValid();
    }

    public static final String ENV_ENTRY_NAME_ATTR = "env-entry-name";
    public static final String AS_ATTR = "as";
}

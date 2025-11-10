// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimestampAction.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.SaxEventInterpretationContext;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.TimestampModel;
import ch.qos.logback.core.util.OptionHelper;
import org.xml.sax.Attributes;

// Referenced classes of package ch.qos.logback.core.joran.action:
//            BaseModelAction, Action

public class TimestampAction extends BaseModelAction
{

    public TimestampAction()
    {
    }

    protected boolean validPreconditions(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        boolean valid = true;
        String keyStr = attributes.getValue("key");
        if(OptionHelper.isNullOrEmpty(keyStr))
        {
            addError("Attribute named [key] cannot be empty");
            valid = false;
        }
        String datePatternStr = attributes.getValue("datePattern");
        if(OptionHelper.isNullOrEmpty(datePatternStr))
        {
            addError("Attribute named [datePattern] cannot be empty");
            valid = false;
        }
        return valid;
    }

    protected Model buildCurrentModel(SaxEventInterpretationContext interpretationContext, String name, Attributes attributes)
    {
        TimestampModel timestampModel = new TimestampModel();
        timestampModel.setKey(attributes.getValue("key"));
        timestampModel.setDatePattern(attributes.getValue("datePattern"));
        timestampModel.setTimeReference(attributes.getValue("timeReference"));
        timestampModel.setScopeStr(attributes.getValue("scope"));
        return timestampModel;
    }

    public static final String DATE_PATTERN_ATTRIBUTE = "datePattern";
    public static final String TIME_REFERENCE_ATTRIBUTE = "timeReference";
}

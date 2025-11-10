// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package javax.xml.bind.helpers;

import java.text.MessageFormat;
import java.util.ResourceBundle;

class Messages
{

    Messages()
    {
    }

    static String format(String property)
    {
        return format(property, ((Object []) (null)));
    }

    static String format(String property, Object arg1)
    {
        return format(property, new Object[] {
            arg1
        });
    }

    static String format(String property, Object arg1, Object arg2)
    {
        return format(property, new Object[] {
            arg1, arg2
        });
    }

    static String format(String property, Object arg1, Object arg2, Object arg3)
    {
        return format(property, new Object[] {
            arg1, arg2, arg3
        });
    }

    static String format(String property, Object args[])
    {
        String text = ResourceBundle.getBundle(javax/xml/bind/helpers/Messages.getName()).getString(property);
        return MessageFormat.format(text, args);
    }

    static final String INPUTSTREAM_NOT_NULL = "AbstractUnmarshallerImpl.ISNotNull";
    static final String MUST_BE_BOOLEAN = "AbstractMarshallerImpl.MustBeBoolean";
    static final String MUST_BE_STRING = "AbstractMarshallerImpl.MustBeString";
    static final String SEVERITY_MESSAGE = "DefaultValidationEventHandler.SeverityMessage";
    static final String LOCATION_UNAVAILABLE = "DefaultValidationEventHandler.LocationUnavailable";
    static final String UNRECOGNIZED_SEVERITY = "DefaultValidationEventHandler.UnrecognizedSeverity";
    static final String WARNING = "DefaultValidationEventHandler.Warning";
    static final String ERROR = "DefaultValidationEventHandler.Error";
    static final String FATAL_ERROR = "DefaultValidationEventHandler.FatalError";
    static final String ILLEGAL_SEVERITY = "ValidationEventImpl.IllegalSeverity";
    static final String MUST_NOT_BE_NULL = "Shared.MustNotBeNull";
}

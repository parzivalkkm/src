// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationEventImpl.java

package javax.xml.bind.helpers;

import java.text.MessageFormat;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.ValidationEventLocator;

// Referenced classes of package javax.xml.bind.helpers:
//            Messages

public class ValidationEventImpl
    implements ValidationEvent
{

    public ValidationEventImpl(int _severity, String _message, ValidationEventLocator _locator)
    {
        this(_severity, _message, _locator, null);
    }

    public ValidationEventImpl(int _severity, String _message, ValidationEventLocator _locator, Throwable _linkedException)
    {
        setSeverity(_severity);
        message = _message;
        locator = _locator;
        linkedException = _linkedException;
    }

    public int getSeverity()
    {
        return severity;
    }

    public void setSeverity(int _severity)
    {
        if(_severity != 0 && _severity != 1 && _severity != 2)
        {
            throw new IllegalArgumentException(Messages.format("ValidationEventImpl.IllegalSeverity"));
        } else
        {
            severity = _severity;
            return;
        }
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String _message)
    {
        message = _message;
    }

    public Throwable getLinkedException()
    {
        return linkedException;
    }

    public void setLinkedException(Throwable _linkedException)
    {
        linkedException = _linkedException;
    }

    public ValidationEventLocator getLocator()
    {
        return locator;
    }

    public void setLocator(ValidationEventLocator _locator)
    {
        locator = _locator;
    }

    public String toString()
    {
        String s;
        switch(getSeverity())
        {
        case 0: // '\0'
            s = "WARNING";
            break;

        case 1: // '\001'
            s = "ERROR";
            break;

        case 2: // '\002'
            s = "FATAL_ERROR";
            break;

        default:
            s = String.valueOf(getSeverity());
            break;
        }
        return MessageFormat.format("[severity={0},message={1},locator={2}]", new Object[] {
            s, getMessage(), getLocator()
        });
    }

    private int severity;
    private String message;
    private Throwable linkedException;
    private ValidationEventLocator locator;
}

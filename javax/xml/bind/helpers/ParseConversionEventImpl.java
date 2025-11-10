// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParseConversionEventImpl.java

package javax.xml.bind.helpers;

import javax.xml.bind.ParseConversionEvent;
import javax.xml.bind.ValidationEventLocator;

// Referenced classes of package javax.xml.bind.helpers:
//            ValidationEventImpl

public class ParseConversionEventImpl extends ValidationEventImpl
    implements ParseConversionEvent
{

    public ParseConversionEventImpl(int _severity, String _message, ValidationEventLocator _locator)
    {
        super(_severity, _message, _locator);
    }

    public ParseConversionEventImpl(int _severity, String _message, ValidationEventLocator _locator, Throwable _linkedException)
    {
        super(_severity, _message, _locator, _linkedException);
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrintConversionEventImpl.java

package javax.xml.bind.helpers;

import javax.xml.bind.PrintConversionEvent;
import javax.xml.bind.ValidationEventLocator;

// Referenced classes of package javax.xml.bind.helpers:
//            ValidationEventImpl

public class PrintConversionEventImpl extends ValidationEventImpl
    implements PrintConversionEvent
{

    public PrintConversionEventImpl(int _severity, String _message, ValidationEventLocator _locator)
    {
        super(_severity, _message, _locator);
    }

    public PrintConversionEventImpl(int _severity, String _message, ValidationEventLocator _locator, Throwable _linkedException)
    {
        super(_severity, _message, _locator, _linkedException);
    }
}

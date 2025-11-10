// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotIdentifiableEventImpl.java

package javax.xml.bind.helpers;

import javax.xml.bind.NotIdentifiableEvent;
import javax.xml.bind.ValidationEventLocator;

// Referenced classes of package javax.xml.bind.helpers:
//            ValidationEventImpl

public class NotIdentifiableEventImpl extends ValidationEventImpl
    implements NotIdentifiableEvent
{

    public NotIdentifiableEventImpl(int _severity, String _message, ValidationEventLocator _locator)
    {
        super(_severity, _message, _locator);
    }

    public NotIdentifiableEventImpl(int _severity, String _message, ValidationEventLocator _locator, Throwable _linkedException)
    {
        super(_severity, _message, _locator, _linkedException);
    }
}

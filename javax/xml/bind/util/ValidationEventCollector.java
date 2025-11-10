// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationEventCollector.java

package javax.xml.bind.util;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.ValidationEventHandler;

// Referenced classes of package javax.xml.bind.util:
//            Messages

public class ValidationEventCollector
    implements ValidationEventHandler
{

    public ValidationEventCollector()
    {
    }

    public ValidationEvent[] getEvents()
    {
        return (ValidationEvent[])events.toArray(new ValidationEvent[events.size()]);
    }

    public void reset()
    {
        events.clear();
    }

    public boolean hasEvents()
    {
        return !events.isEmpty();
    }

    public boolean handleEvent(ValidationEvent event)
    {
        events.add(event);
        boolean retVal = true;
        switch(event.getSeverity())
        {
        case 0: // '\0'
            retVal = true;
            break;

        case 1: // '\001'
            retVal = true;
            break;

        case 2: // '\002'
            retVal = false;
            break;

        default:
            _assert(false, Messages.format("ValidationEventCollector.UnrecognizedSeverity", Integer.valueOf(event.getSeverity())));
            break;
        }
        return retVal;
    }

    private static void _assert(boolean b, String msg)
    {
        if(!b)
            throw new InternalError(msg);
        else
            return;
    }

    private final List events = new ArrayList();
}

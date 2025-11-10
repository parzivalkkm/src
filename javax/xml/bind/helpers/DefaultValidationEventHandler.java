// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultValidationEventHandler.java

package javax.xml.bind.helpers;

import java.io.PrintStream;
import java.net.URL;
import javax.xml.bind.*;
import org.w3c.dom.Node;

// Referenced classes of package javax.xml.bind.helpers:
//            Messages

public class DefaultValidationEventHandler
    implements ValidationEventHandler
{

    public DefaultValidationEventHandler()
    {
    }

    public boolean handleEvent(ValidationEvent event)
    {
        if(event == null)
            throw new IllegalArgumentException();
        String severity = null;
        boolean retVal = false;
        switch(event.getSeverity())
        {
        case 0: // '\0'
            severity = Messages.format("DefaultValidationEventHandler.Warning");
            retVal = true;
            break;

        case 1: // '\001'
            severity = Messages.format("DefaultValidationEventHandler.Error");
            retVal = false;
            break;

        case 2: // '\002'
            severity = Messages.format("DefaultValidationEventHandler.FatalError");
            retVal = false;
            break;

        default:
            if(!$assertionsDisabled)
                throw new AssertionError(Messages.format("DefaultValidationEventHandler.UnrecognizedSeverity", Integer.valueOf(event.getSeverity())));
            break;
        }
        String location = getLocation(event);
        System.out.println(Messages.format("DefaultValidationEventHandler.SeverityMessage", severity, event.getMessage(), location));
        return retVal;
    }

    private String getLocation(ValidationEvent event)
    {
        StringBuffer msg = new StringBuffer();
        ValidationEventLocator locator = event.getLocator();
        if(locator != null)
        {
            URL url = locator.getURL();
            Object obj = locator.getObject();
            Node node = locator.getNode();
            int line = locator.getLineNumber();
            if(url != null || line != -1)
            {
                msg.append((new StringBuilder()).append("line ").append(line).toString());
                if(url != null)
                    msg.append((new StringBuilder()).append(" of ").append(url).toString());
            } else
            if(obj != null)
                msg.append((new StringBuilder()).append(" obj: ").append(obj.toString()).toString());
            else
            if(node != null)
                msg.append((new StringBuilder()).append(" node: ").append(node.toString()).toString());
        } else
        {
            msg.append(Messages.format("DefaultValidationEventHandler.LocationUnavailable"));
        }
        return msg.toString();
    }

    static final boolean $assertionsDisabled = !javax/xml/bind/helpers/DefaultValidationEventHandler.desiredAssertionStatus();

}

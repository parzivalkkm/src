// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBResult.java

package javax.xml.bind.util;

import javax.xml.bind.*;
import javax.xml.transform.sax.SAXResult;

// Referenced classes of package javax.xml.bind.util:
//            Messages

public class JAXBResult extends SAXResult
{

    public JAXBResult(JAXBContext context)
        throws JAXBException
    {
        this(context != null ? context.createUnmarshaller() : assertionFailed());
    }

    public JAXBResult(Unmarshaller _unmarshaller)
        throws JAXBException
    {
        if(_unmarshaller == null)
        {
            throw new JAXBException(Messages.format("JAXBResult.NullUnmarshaller"));
        } else
        {
            unmarshallerHandler = _unmarshaller.getUnmarshallerHandler();
            super.setHandler(unmarshallerHandler);
            return;
        }
    }

    public Object getResult()
        throws JAXBException
    {
        return unmarshallerHandler.getResult();
    }

    private static Unmarshaller assertionFailed()
        throws JAXBException
    {
        throw new JAXBException(Messages.format("JAXBResult.NullContext"));
    }

    private final UnmarshallerHandler unmarshallerHandler;
}

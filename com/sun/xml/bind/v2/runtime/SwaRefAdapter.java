// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwaRefAdapter.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import javax.activation.DataHandler;
import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.attachment.AttachmentUnmarshaller;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            XMLSerializer

public final class SwaRefAdapter extends XmlAdapter
{

    public SwaRefAdapter()
    {
    }

    public DataHandler unmarshal(String cid)
    {
        AttachmentUnmarshaller au = UnmarshallingContext.getInstance().parent.getAttachmentUnmarshaller();
        return au.getAttachmentAsDataHandler(cid);
    }

    public String marshal(DataHandler data)
    {
        if(data == null)
        {
            return null;
        } else
        {
            AttachmentMarshaller am = XMLSerializer.getInstance().attachmentMarshaller;
            return am.addSwaRefAttachment(data);
        }
    }

    public volatile Object marshal(Object obj)
        throws Exception
    {
        return marshal((DataHandler)obj);
    }

    public volatile Object unmarshal(Object obj)
        throws Exception
    {
        return unmarshal((String)obj);
    }
}

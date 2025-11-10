// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIDResolver.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.IDResolver;
import java.util.HashMap;
import java.util.concurrent.Callable;
import javax.xml.bind.ValidationEventHandler;
import org.xml.sax.SAXException;

final class DefaultIDResolver extends IDResolver
{

    DefaultIDResolver()
    {
        idmap = null;
    }

    public void startDocument(ValidationEventHandler eventHandler)
        throws SAXException
    {
        if(idmap != null)
            idmap.clear();
    }

    public void bind(String id, Object obj)
    {
        if(idmap == null)
            idmap = new HashMap();
        idmap.put(id, obj);
    }

    public Callable resolve(final String id, Class targetType)
    {
        return new Callable() {

            public Object call()
                throws Exception
            {
                if(idmap == null)
                    return null;
                else
                    return idmap.get(id);
            }

            final String val$id;
            final DefaultIDResolver this$0;

            
            {
                this.this$0 = DefaultIDResolver.this;
                id = s;
                super();
            }
        }
;
    }

    private HashMap idmap;

}

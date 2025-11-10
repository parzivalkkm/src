// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URLObjectDescription.java

package org.jfree.xml.factory.objects;

import java.net.URL;
import org.jfree.io.IOUtils;
import org.jfree.util.Configuration;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.factory.objects:
//            AbstractObjectDescription, ObjectFactoryException

public class URLObjectDescription extends AbstractObjectDescription
{

    public URLObjectDescription()
    {
        super(java.net.URL.class);
        setParameterDefinition("value", java.lang.String.class);
    }

    public Object createObject()
    {
        String o;
        String baseURL;
        o = (String)getParameter("value");
        baseURL = getConfig().getConfigProperty("content-base");
        URL bURL = new URL(baseURL);
        return new URL(bURL, o);
        Exception e;
        e;
        Log.warn("BaseURL is invalid: ", e);
        return new URL(o);
        e;
        return null;
    }

    public void setParameterFromObject(Object o)
        throws ObjectFactoryException
    {
        if(!(o instanceof URL))
            throw new ObjectFactoryException("Is no instance of java.net.URL");
        URL comp = (URL)o;
        String baseURL = getConfig().getConfigProperty("content-base");
        try
        {
            URL bURL = new URL(baseURL);
            setParameter("value", IOUtils.getInstance().createRelativeURL(comp, bURL));
        }
        catch(Exception e)
        {
            Log.warn("BaseURL is invalid: ", e);
        }
        setParameter("value", comp.toExternalForm());
    }
}

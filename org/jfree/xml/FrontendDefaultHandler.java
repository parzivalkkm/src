// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FrontendDefaultHandler.java

package org.jfree.xml;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import org.jfree.util.Configuration;
import org.jfree.util.DefaultConfiguration;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.xml:
//            CommentHandler

public abstract class FrontendDefaultHandler extends DefaultHandler
    implements Configuration
{

    protected FrontendDefaultHandler()
    {
        parserConfiguration = new DefaultConfiguration();
    }

    public CommentHandler getCommentHandler()
    {
        return commentHandler;
    }

    public void setDocumentLocator(Locator locator)
    {
        this.locator = locator;
    }

    public Locator getLocator()
    {
        return locator;
    }

    public String getConfigProperty(String key)
    {
        return getConfigProperty(key, null);
    }

    public String getConfigProperty(String key, String defaultValue)
    {
        return parserConfiguration.getConfigProperty(key, defaultValue);
    }

    public void setConfigProperty(String key, String value)
    {
        if(value == null)
            parserConfiguration.remove(key);
        else
            parserConfiguration.setProperty(key, value);
    }

    public Enumeration getConfigProperties()
    {
        return parserConfiguration.getConfigProperties();
    }

    public abstract FrontendDefaultHandler newInstance();

    public Iterator findPropertyKeys(String prefix)
    {
        return parserConfiguration.findPropertyKeys(prefix);
    }

    public abstract Object getResult()
        throws SAXException;

    public URL getContentBase()
    {
        String contentBase;
        contentBase = getConfigProperty("content-base");
        if(contentBase == null)
            return null;
        return new URL(contentBase);
        MalformedURLException mfe;
        mfe;
        throw new IllegalStateException("Content Base is illegal." + contentBase);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        FrontendDefaultHandler o = (FrontendDefaultHandler)super.clone();
        o.parserConfiguration = (DefaultConfiguration)parserConfiguration.clone();
        return o;
    }

    public static final String CONTENTBASE_KEY = "content-base";
    private DefaultConfiguration parserConfiguration;
    private Locator locator;
    private final CommentHandler commentHandler = new CommentHandler();
}

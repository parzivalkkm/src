// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationEventLocatorImpl.java

package javax.xml.bind.helpers;

import java.net.MalformedURLException;
import java.net.URL;
import java.text.MessageFormat;
import javax.xml.bind.ValidationEventLocator;
import org.w3c.dom.Node;
import org.xml.sax.Locator;
import org.xml.sax.SAXParseException;

// Referenced classes of package javax.xml.bind.helpers:
//            Messages

public class ValidationEventLocatorImpl
    implements ValidationEventLocator
{

    public ValidationEventLocatorImpl()
    {
        url = null;
        offset = -1;
        lineNumber = -1;
        columnNumber = -1;
        object = null;
        node = null;
    }

    public ValidationEventLocatorImpl(Locator loc)
    {
        url = null;
        offset = -1;
        lineNumber = -1;
        columnNumber = -1;
        object = null;
        node = null;
        if(loc == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "loc"));
        } else
        {
            url = toURL(loc.getSystemId());
            columnNumber = loc.getColumnNumber();
            lineNumber = loc.getLineNumber();
            return;
        }
    }

    public ValidationEventLocatorImpl(SAXParseException e)
    {
        url = null;
        offset = -1;
        lineNumber = -1;
        columnNumber = -1;
        object = null;
        node = null;
        if(e == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "e"));
        } else
        {
            url = toURL(e.getSystemId());
            columnNumber = e.getColumnNumber();
            lineNumber = e.getLineNumber();
            return;
        }
    }

    public ValidationEventLocatorImpl(Node _node)
    {
        url = null;
        offset = -1;
        lineNumber = -1;
        columnNumber = -1;
        object = null;
        node = null;
        if(_node == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "_node"));
        } else
        {
            node = _node;
            return;
        }
    }

    public ValidationEventLocatorImpl(Object _object)
    {
        url = null;
        offset = -1;
        lineNumber = -1;
        columnNumber = -1;
        object = null;
        node = null;
        if(_object == null)
        {
            throw new IllegalArgumentException(Messages.format("Shared.MustNotBeNull", "_object"));
        } else
        {
            object = _object;
            return;
        }
    }

    private static URL toURL(String systemId)
    {
        try
        {
            return new URL(systemId);
        }
        catch(MalformedURLException e)
        {
            return null;
        }
    }

    public URL getURL()
    {
        return url;
    }

    public void setURL(URL _url)
    {
        url = _url;
    }

    public int getOffset()
    {
        return offset;
    }

    public void setOffset(int _offset)
    {
        offset = _offset;
    }

    public int getLineNumber()
    {
        return lineNumber;
    }

    public void setLineNumber(int _lineNumber)
    {
        lineNumber = _lineNumber;
    }

    public int getColumnNumber()
    {
        return columnNumber;
    }

    public void setColumnNumber(int _columnNumber)
    {
        columnNumber = _columnNumber;
    }

    public Object getObject()
    {
        return object;
    }

    public void setObject(Object _object)
    {
        object = _object;
    }

    public Node getNode()
    {
        return node;
    }

    public void setNode(Node _node)
    {
        node = _node;
    }

    public String toString()
    {
        return MessageFormat.format("[node={0},object={1},url={2},line={3},col={4},offset={5}]", new Object[] {
            getNode(), getObject(), getURL(), String.valueOf(getLineNumber()), String.valueOf(getColumnNumber()), String.valueOf(getOffset())
        });
    }

    private URL url;
    private int offset;
    private int lineNumber;
    private int columnNumber;
    private Object object;
    private Node node;
}

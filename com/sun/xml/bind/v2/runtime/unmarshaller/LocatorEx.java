// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocatorEx.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import java.net.URL;
import javax.xml.bind.ValidationEventLocator;
import org.w3c.dom.Node;
import org.xml.sax.Locator;

public interface LocatorEx
    extends Locator
{
    public static final class Snapshot
        implements LocatorEx, ValidationEventLocator
    {

        public Object getObject()
        {
            return object;
        }

        public Node getNode()
        {
            return node;
        }

        public int getOffset()
        {
            return offset;
        }

        public URL getURL()
        {
            return url;
        }

        public int getColumnNumber()
        {
            return columnNumber;
        }

        public int getLineNumber()
        {
            return lineNumber;
        }

        public String getSystemId()
        {
            return systemId;
        }

        public String getPublicId()
        {
            return publicId;
        }

        public ValidationEventLocator getLocation()
        {
            return this;
        }

        private final int columnNumber;
        private final int lineNumber;
        private final int offset;
        private final String systemId;
        private final String publicId;
        private final URL url;
        private final Object object;
        private final Node node;

        public Snapshot(LocatorEx loc)
        {
            columnNumber = loc.getColumnNumber();
            lineNumber = loc.getLineNumber();
            systemId = loc.getSystemId();
            publicId = loc.getPublicId();
            ValidationEventLocator vel = loc.getLocation();
            offset = vel.getOffset();
            url = vel.getURL();
            object = vel.getObject();
            node = vel.getNode();
        }
    }


    public abstract ValidationEventLocator getLocation();
}

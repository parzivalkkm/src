// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   C14nXmlOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.marshaller.CharacterEscapeHandler;
import com.sun.xml.bind.v2.runtime.Name;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collections;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            UTF8XmlOutput, NamespaceContextImpl, Encoded

public class C14nXmlOutput extends UTF8XmlOutput
{
    final class DynamicAttribute
        implements Comparable
    {

        private String getURI()
        {
            if(prefix == -1)
                return "";
            else
                return nsContext.getNamespaceURI(prefix);
        }

        public int compareTo(DynamicAttribute that)
        {
            int r = getURI().compareTo(that.getURI());
            if(r != 0)
                return r;
            else
                return localName.compareTo(that.localName);
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((DynamicAttribute)obj);
        }

        final int prefix;
        final String localName;
        final String value;
        final C14nXmlOutput this$0;

        public DynamicAttribute(int prefix, String localName, String value)
        {
            this.this$0 = C14nXmlOutput.this;
            super();
            this.prefix = prefix;
            this.localName = localName;
            this.value = value;
        }
    }

    final class StaticAttribute
        implements Comparable
    {

        public void set(Name name, String value)
        {
            this.name = name;
            this.value = value;
        }

        void write()
            throws IOException
        {
            attribute(name, value);
        }

        DynamicAttribute toDynamicAttribute()
        {
            int nsUriIndex = name.nsUriIndex;
            int prefix;
            if(nsUriIndex == -1)
                prefix = -1;
            else
                prefix = nsUriIndex2prefixIndex[nsUriIndex];
            return new DynamicAttribute(prefix, name.localName, value);
        }

        public int compareTo(StaticAttribute that)
        {
            return name.compareTo(that.name);
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((StaticAttribute)obj);
        }

        Name name;
        String value;
        final C14nXmlOutput this$0;

        StaticAttribute()
        {
            this.this$0 = C14nXmlOutput.this;
            super();
        }
    }


    public C14nXmlOutput(OutputStream out, Encoded localNames[], boolean namedAttributesAreOrdered, CharacterEscapeHandler escapeHandler)
    {
        super(out, localNames, escapeHandler);
        staticAttributes = new StaticAttribute[8];
        len = 0;
        nsBuf = new int[8];
        this.namedAttributesAreOrdered = namedAttributesAreOrdered;
        for(int i = 0; i < staticAttributes.length; i++)
            staticAttributes[i] = new StaticAttribute();

    }

    public void attribute(Name name, String value)
        throws IOException
    {
        if(staticAttributes.length == len)
        {
            int newLen = len * 2;
            StaticAttribute newbuf[] = new StaticAttribute[newLen];
            System.arraycopy(staticAttributes, 0, newbuf, 0, len);
            for(int i = len; i < newLen; i++)
                staticAttributes[i] = new StaticAttribute();

            staticAttributes = newbuf;
        }
        staticAttributes[len++].set(name, value);
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException
    {
        otherAttributes.add(new DynamicAttribute(prefix, localName, value));
    }

    public void endStartTag()
        throws IOException
    {
        if(otherAttributes.isEmpty())
        {
            if(len != 0)
            {
                if(!namedAttributesAreOrdered)
                    Arrays.sort(staticAttributes, 0, len);
                for(int i = 0; i < len; i++)
                    staticAttributes[i].write();

                len = 0;
            }
        } else
        {
            for(int i = 0; i < len; i++)
                otherAttributes.add(staticAttributes[i].toDynamicAttribute());

            len = 0;
            Collections.sort(otherAttributes);
            int size = otherAttributes.size();
            for(int i = 0; i < size; i++)
            {
                DynamicAttribute a = (DynamicAttribute)otherAttributes.get(i);
                super.attribute(a.prefix, a.localName, a.value);
            }

            otherAttributes.clear();
        }
        super.endStartTag();
    }

    protected void writeNsDecls(int base)
        throws IOException
    {
        int count = nsContext.getCurrent().count();
        if(count == 0)
            return;
        if(count > nsBuf.length)
            nsBuf = new int[count];
        for(int i = count - 1; i >= 0; i--)
            nsBuf[i] = base + i;

        for(int i = 0; i < count; i++)
        {
            for(int j = i + 1; j < count; j++)
            {
                String p = nsContext.getPrefix(nsBuf[i]);
                String q = nsContext.getPrefix(nsBuf[j]);
                if(p.compareTo(q) > 0)
                {
                    int t = nsBuf[j];
                    nsBuf[j] = nsBuf[i];
                    nsBuf[i] = t;
                }
            }

        }

        for(int i = 0; i < count; i++)
            writeNsDecl(nsBuf[i]);

    }

    private StaticAttribute staticAttributes[];
    private int len;
    private int nsBuf[];
    private final FinalArrayList otherAttributes = new FinalArrayList();
    private final boolean namedAttributesAreOrdered;

}

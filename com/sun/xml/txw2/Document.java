// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.java

package com.sun.xml.txw2;

import com.sun.xml.txw2.output.XmlSerializer;
import java.util.*;

// Referenced classes of package com.sun.xml.txw2:
//            NamespaceSupport, DatatypeWriter, StartDocument, Content, 
//            NamespaceDecl, ContentVisitor, NamespaceResolver, Attribute

public final class Document
{

    Document(XmlSerializer out)
    {
        started = false;
        current = null;
        iota = 1;
        prefixIota = 0;
        this.out = out;
        DatatypeWriter dw;
        for(Iterator iterator = DatatypeWriter.BUILTIN.iterator(); iterator.hasNext(); datatypeWriters.put(dw.getType(), dw))
            dw = (DatatypeWriter)iterator.next();

    }

    void flush()
    {
        out.flush();
    }

    void setFirstContent(Content c)
    {
        if(!$assertionsDisabled && current != null)
        {
            throw new AssertionError();
        } else
        {
            current = new StartDocument();
            current.setNext(this, c);
            return;
        }
    }

    public void addDatatypeWriter(DatatypeWriter dw)
    {
        datatypeWriters.put(dw.getType(), dw);
    }

    void run()
    {
        do
        {
            Content next = current.getNext();
            if(next == null || !next.isReadyToCommit())
                return;
            next.accept(visitor);
            next.written();
            current = next;
        } while(true);
    }

    void writeValue(Object obj, NamespaceResolver nsResolver, StringBuilder buf)
    {
        if(obj == null)
            throw new IllegalArgumentException("argument contains null");
        if(obj instanceof Object[])
        {
            Object aobj[] = (Object[])obj;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object o = aobj[j];
                writeValue(o, nsResolver, buf);
            }

            return;
        }
        if(obj instanceof Iterable)
        {
            Object o;
            for(Iterator iterator = ((Iterable)obj).iterator(); iterator.hasNext(); writeValue(o, nsResolver, buf))
                o = iterator.next();

            return;
        }
        if(buf.length() > 0)
            buf.append(' ');
        for(Class c = obj.getClass(); c != null; c = c.getSuperclass())
        {
            DatatypeWriter dw = (DatatypeWriter)datatypeWriters.get(c);
            if(dw != null)
            {
                dw.print(obj, nsResolver, buf);
                return;
            }
        }

        buf.append(obj);
    }

    private String newPrefix()
    {
        prefixSeed.setLength(2);
        prefixSeed.append(++prefixIota);
        return prefixSeed.toString();
    }

    private StringBuilder fixPrefix(StringBuilder buf)
    {
        if(!$assertionsDisabled && activeNamespaces == null)
            throw new AssertionError();
        int len = buf.length();
        int i;
        for(i = 0; i < len && buf.charAt(i) != 0; i++);
        if(i == len)
            return buf;
        while(i < len) 
        {
            char uriIdx = buf.charAt(i + 1);
            NamespaceDecl ns;
            for(ns = activeNamespaces; ns != null && ns.uniqueId != uriIdx; ns = ns.next);
            if(ns == null)
                throw new IllegalStateException((new StringBuilder()).append("Unexpected use of prefixes ").append(buf).toString());
            int length = 2;
            String prefix = ns.prefix;
            if(prefix.length() == 0)
            {
                if(buf.length() <= i + 2 || buf.charAt(i + 2) != ':')
                    throw new IllegalStateException((new StringBuilder()).append("Unexpected use of prefixes ").append(buf).toString());
                length = 3;
            }
            buf.replace(i, i + length, prefix);
            len += prefix.length() - length;
            while(i < len && buf.charAt(i) != 0) 
                i++;
        }
        return buf;
    }

    char assignNewId()
    {
        return (char)(iota++);
    }

    private final XmlSerializer out;
    private boolean started;
    private Content current;
    private final Map datatypeWriters = new HashMap();
    private int iota;
    private final NamespaceSupport inscopeNamespace = new NamespaceSupport();
    private NamespaceDecl activeNamespaces;
    private final ContentVisitor visitor = new ContentVisitor() {

        public void onStartDocument()
        {
            throw new IllegalStateException();
        }

        public void onEndDocument()
        {
            out.endDocument();
        }

        public void onEndTag()
        {
            out.endTag();
            inscopeNamespace.popContext();
            activeNamespaces = null;
        }

        public void onPcdata(StringBuilder buffer)
        {
            if(activeNamespaces != null)
                buffer = fixPrefix(buffer);
            out.text(buffer);
        }

        public void onCdata(StringBuilder buffer)
        {
            if(activeNamespaces != null)
                buffer = fixPrefix(buffer);
            out.cdata(buffer);
        }

        public void onComment(StringBuilder buffer)
        {
            if(activeNamespaces != null)
                buffer = fixPrefix(buffer);
            out.comment(buffer);
        }

        public void onStartTag(String nsUri, String localName, Attribute attributes, NamespaceDecl namespaces)
        {
            if(!$assertionsDisabled && nsUri == null)
                throw new AssertionError();
            if(!$assertionsDisabled && localName == null)
                throw new AssertionError();
            activeNamespaces = namespaces;
            if(!started)
            {
                started = true;
                out.startDocument();
            }
            inscopeNamespace.pushContext();
            for(NamespaceDecl ns = namespaces; ns != null; ns = ns.next)
            {
                ns.declared = false;
                if(ns.prefix == null)
                    continue;
                String uri = inscopeNamespace.getURI(ns.prefix);
                if(uri == null || !uri.equals(ns.uri))
                {
                    inscopeNamespace.declarePrefix(ns.prefix, ns.uri);
                    ns.declared = true;
                }
            }

            for(NamespaceDecl ns = namespaces; ns != null; ns = ns.next)
            {
                if(ns.prefix != null)
                    continue;
                if(inscopeNamespace.getURI("").equals(ns.uri))
                {
                    ns.prefix = "";
                    continue;
                }
                String p = inscopeNamespace.getPrefix(ns.uri);
                if(p == null)
                {
                    while(inscopeNamespace.getURI(p = newPrefix()) != null) ;
                    ns.declared = true;
                    inscopeNamespace.declarePrefix(p, ns.uri);
                }
                ns.prefix = p;
            }

            if(!$assertionsDisabled && !namespaces.uri.equals(nsUri))
                throw new AssertionError();
            if(!$assertionsDisabled && namespaces.prefix == null)
                throw new AssertionError("a prefix must have been all allocated");
            out.beginStartTag(nsUri, localName, namespaces.prefix);
            for(NamespaceDecl ns = namespaces; ns != null; ns = ns.next)
                if(ns.declared)
                    out.writeXmlns(ns.prefix, ns.uri);

            for(Attribute a = attributes; a != null; a = a.next)
            {
                String prefix;
                if(a.nsUri.length() == 0)
                    prefix = "";
                else
                    prefix = inscopeNamespace.getPrefix(a.nsUri);
                out.writeAttribute(a.nsUri, a.localName, prefix, fixPrefix(a.value));
            }

            out.endStartTag(nsUri, localName, namespaces.prefix);
        }

        static final boolean $assertionsDisabled = !com/sun/xml/txw2/Document.desiredAssertionStatus();
        final Document this$0;


            
            {
                this.this$0 = Document.this;
                super();
            }
    }
;
    private final StringBuilder prefixSeed = new StringBuilder("ns");
    private int prefixIota;
    static final char MAGIC = 0;
    static final boolean $assertionsDisabled = !com/sun/xml/txw2/Document.desiredAssertionStatus();









}

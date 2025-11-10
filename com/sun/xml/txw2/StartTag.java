// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartTag.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Content, Attribute, NamespaceDecl, NamespaceResolver, 
//            Document, ContainerElement, ContentVisitor

class StartTag extends Content
    implements NamespaceResolver
{

    public StartTag(ContainerElement owner, String uri, String localName)
    {
        this(owner.document, uri, localName);
        this.owner = owner;
    }

    public StartTag(Document document, String uri, String localName)
    {
        if(!$assertionsDisabled && uri == null)
            throw new AssertionError();
        if(!$assertionsDisabled && localName == null)
        {
            throw new AssertionError();
        } else
        {
            this.uri = uri;
            this.localName = localName;
            this.document = document;
            addNamespaceDecl(uri, null, false);
            return;
        }
    }

    public void addAttribute(String nsUri, String localName, Object arg)
    {
        checkWritable();
        Attribute a;
        for(a = firstAtt; a != null && !a.hasName(nsUri, localName); a = a.next);
        if(a == null)
        {
            a = new Attribute(nsUri, localName);
            if(lastAtt == null)
            {
                if(!$assertionsDisabled && firstAtt != null)
                    throw new AssertionError();
                firstAtt = lastAtt = a;
            } else
            {
                if(!$assertionsDisabled && firstAtt == null)
                    throw new AssertionError();
                lastAtt.next = a;
                lastAtt = a;
            }
            if(nsUri.length() > 0)
                addNamespaceDecl(nsUri, null, true);
        }
        document.writeValue(arg, this, a.value);
    }

    public NamespaceDecl addNamespaceDecl(String uri, String prefix, boolean requirePrefix)
    {
        checkWritable();
        if(uri == null)
            throw new IllegalArgumentException();
        if(uri.length() == 0)
        {
            if(requirePrefix)
                throw new IllegalArgumentException("The empty namespace cannot have a non-empty prefix");
            if(prefix != null && prefix.length() > 0)
                throw new IllegalArgumentException("The empty namespace can be only bound to the empty prefix");
            prefix = "";
        }
        for(NamespaceDecl n = firstNs; n != null; n = n.next)
        {
            if(uri.equals(n.uri))
            {
                if(prefix == null)
                {
                    n.requirePrefix |= requirePrefix;
                    return n;
                }
                if(n.prefix == null)
                {
                    n.prefix = prefix;
                    n.requirePrefix |= requirePrefix;
                    return n;
                }
                if(prefix.equals(n.prefix))
                {
                    n.requirePrefix |= requirePrefix;
                    return n;
                }
            }
            if(prefix != null && n.prefix != null && n.prefix.equals(prefix))
                throw new IllegalArgumentException((new StringBuilder()).append("Prefix '").append(prefix).append("' is already bound to '").append(n.uri).append('\'').toString());
        }

        NamespaceDecl ns = new NamespaceDecl(document.assignNewId(), uri, prefix, requirePrefix);
        if(lastNs == null)
        {
            if(!$assertionsDisabled && firstNs != null)
                throw new AssertionError();
            firstNs = lastNs = ns;
        } else
        {
            if(!$assertionsDisabled && firstNs == null)
                throw new AssertionError();
            lastNs.next = ns;
            lastNs = ns;
        }
        return ns;
    }

    private void checkWritable()
    {
        if(isWritten())
            throw new IllegalStateException((new StringBuilder()).append("The start tag of ").append(localName).append(" has already been written. If you need out of order writing, see the TypedXmlWriter.block method").toString());
        else
            return;
    }

    boolean isWritten()
    {
        return uri == null;
    }

    boolean isReadyToCommit()
    {
        if(owner != null && owner.isBlocked())
            return false;
        for(Content c = getNext(); c != null; c = c.getNext())
            if(c.concludesPendingStartTag())
                return true;

        return false;
    }

    public void written()
    {
        firstAtt = lastAtt = null;
        uri = null;
        if(owner != null)
        {
            if(!$assertionsDisabled && owner.startTag != this)
                throw new AssertionError();
            owner.startTag = null;
        }
    }

    boolean concludesPendingStartTag()
    {
        return true;
    }

    void accept(ContentVisitor visitor)
    {
        visitor.onStartTag(uri, localName, firstAtt, firstNs);
    }

    public String getPrefix(String nsUri)
    {
        NamespaceDecl ns = addNamespaceDecl(nsUri, null, false);
        if(ns.prefix != null)
            return ns.prefix;
        else
            return ns.dummyPrefix;
    }

    private String uri;
    private final String localName;
    private Attribute firstAtt;
    private Attribute lastAtt;
    private ContainerElement owner;
    private NamespaceDecl firstNs;
    private NamespaceDecl lastNs;
    final Document document;
    static final boolean $assertionsDisabled = !com/sun/xml/txw2/StartTag.desiredAssertionStatus();

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceContextImpl.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.NamespacePrefixMapper;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.runtime.*;
import java.io.IOException;
import java.util.*;
import javax.xml.XMLConstants;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XmlOutput

public final class NamespaceContextImpl
    implements NamespaceContext2
{
    public final class Element
    {

        public boolean isRootElement()
        {
            return depth == 1;
        }

        public Element push()
        {
            if(next == null)
                next = new Element(context, this);
            next.onPushed();
            return next;
        }

        public Element pop()
        {
            if(oldDefaultNamespaceUriIndex >= 0)
                context.owner.knownUri2prefixIndexMap[oldDefaultNamespaceUriIndex] = defaultPrefixIndex;
            context.size = baseIndex;
            context.current = prev;
            outerPeer = innerPeer = null;
            return prev;
        }

        private void onPushed()
        {
            oldDefaultNamespaceUriIndex = defaultPrefixIndex = -1;
            baseIndex = context.size;
            context.current = this;
        }

        public void setTagName(int prefix, String localName, Object outerPeer)
        {
            if(!$assertionsDisabled && localName == null)
            {
                throw new AssertionError();
            } else
            {
                elementNamePrefix = prefix;
                elementLocalName = localName;
                elementName = null;
                this.outerPeer = outerPeer;
                return;
            }
        }

        public void setTagName(Name tagName, Object outerPeer)
        {
            if(!$assertionsDisabled && tagName == null)
            {
                throw new AssertionError();
            } else
            {
                elementName = tagName;
                this.outerPeer = outerPeer;
                return;
            }
        }

        public void startElement(XmlOutput out, Object innerPeer)
            throws IOException, XMLStreamException
        {
            this.innerPeer = innerPeer;
            if(elementName != null)
                out.beginStartTag(elementName);
            else
                out.beginStartTag(elementNamePrefix, elementLocalName);
        }

        public void endElement(XmlOutput out)
            throws IOException, SAXException, XMLStreamException
        {
            if(elementName != null)
            {
                out.endTag(elementName);
                elementName = null;
            } else
            {
                out.endTag(elementNamePrefix, elementLocalName);
            }
        }

        public final int count()
        {
            return context.size - baseIndex;
        }

        public final String getPrefix(int idx)
        {
            return context.prefixes[baseIndex + idx];
        }

        public final String getNsUri(int idx)
        {
            return context.nsUris[baseIndex + idx];
        }

        public int getBase()
        {
            return baseIndex;
        }

        public Object getOuterPeer()
        {
            return outerPeer;
        }

        public Object getInnerPeer()
        {
            return innerPeer;
        }

        public Element getParent()
        {
            return prev;
        }

        public final NamespaceContextImpl context;
        private final Element prev;
        private Element next;
        private int oldDefaultNamespaceUriIndex;
        private int defaultPrefixIndex;
        private int baseIndex;
        private final int depth;
        private int elementNamePrefix;
        private String elementLocalName;
        private Name elementName;
        private Object outerPeer;
        private Object innerPeer;
        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/output/NamespaceContextImpl.desiredAssertionStatus();
        final NamespaceContextImpl this$0;








        private Element(NamespaceContextImpl context, Element prev)
        {
            this.this$0 = NamespaceContextImpl.this;
            super();
            this.context = context;
            this.prev = prev;
            depth = prev != null ? prev.depth + 1 : 0;
        }

    }


    public NamespaceContextImpl(XMLSerializer owner)
    {
        prefixes = new String[4];
        nsUris = new String[4];
        prefixMapper = defaultNamespacePrefixMapper;
        this.owner = owner;
        current = top = new Element(this, null);
        put("http://www.w3.org/XML/1998/namespace", "xml");
    }

    public void setPrefixMapper(NamespacePrefixMapper mapper)
    {
        if(mapper == null)
            mapper = defaultNamespacePrefixMapper;
        prefixMapper = mapper;
    }

    public NamespacePrefixMapper getPrefixMapper()
    {
        return prefixMapper;
    }

    public void reset()
    {
        current = top;
        size = 1;
        collectionMode = false;
    }

    public int declareNsUri(String uri, String preferedPrefix, boolean requirePrefix)
    {
        preferedPrefix = prefixMapper.getPreferredPrefix(uri, preferedPrefix, requirePrefix);
        if(uri.length() == 0)
        {
            for(int i = size - 1; i >= 0; i--)
            {
                if(nsUris[i].length() == 0)
                    return i;
                if(prefixes[i].length() == 0)
                {
                    if(!$assertionsDisabled && (current.defaultPrefixIndex != -1 || current.oldDefaultNamespaceUriIndex != -1))
                        throw new AssertionError();
                    String oldUri = nsUris[i];
                    String knownURIs[] = owner.nameList.namespaceURIs;
                    if(current.baseIndex <= i)
                    {
                        nsUris[i] = "";
                        int subst = put(oldUri, null);
                        int j = knownURIs.length - 1;
                        do
                        {
                            if(j < 0)
                                break;
                            if(knownURIs[j].equals(oldUri))
                            {
                                owner.knownUri2prefixIndexMap[j] = subst;
                                break;
                            }
                            j--;
                        } while(true);
                        if(current.elementLocalName != null)
                            current.setTagName(subst, current.elementLocalName, current.getOuterPeer());
                        return i;
                    }
                    int j = knownURIs.length - 1;
                    do
                    {
                        if(j < 0)
                            break;
                        if(knownURIs[j].equals(oldUri))
                        {
                            current.defaultPrefixIndex = i;
                            current.oldDefaultNamespaceUriIndex = j;
                            owner.knownUri2prefixIndexMap[j] = size;
                            break;
                        }
                        j--;
                    } while(true);
                    if(current.elementLocalName != null)
                        current.setTagName(size, current.elementLocalName, current.getOuterPeer());
                    put(nsUris[i], null);
                    return put("", "");
                }
            }

            return put("", "");
        }
        for(int i = size - 1; i >= 0; i--)
        {
            String p = prefixes[i];
            if(nsUris[i].equals(uri) && (!requirePrefix || p.length() > 0))
                return i;
            if(p.equals(preferedPrefix))
                preferedPrefix = null;
        }

        if(preferedPrefix == null && requirePrefix)
            preferedPrefix = makeUniquePrefix();
        return put(uri, preferedPrefix);
    }

    public int force(String uri, String prefix)
    {
        int i = size - 1;
        do
        {
            if(i < 0)
                break;
            if(prefixes[i].equals(prefix))
            {
                if(nsUris[i].equals(uri))
                    return i;
                break;
            }
            i--;
        } while(true);
        return put(uri, prefix);
    }

    public int put(String uri, String prefix)
    {
        if(size == nsUris.length)
        {
            String u[] = new String[nsUris.length * 2];
            String p[] = new String[prefixes.length * 2];
            System.arraycopy(nsUris, 0, u, 0, nsUris.length);
            System.arraycopy(prefixes, 0, p, 0, prefixes.length);
            nsUris = u;
            prefixes = p;
        }
        if(prefix == null)
            if(size == 1)
                prefix = "";
            else
                prefix = makeUniquePrefix();
        nsUris[size] = uri;
        prefixes[size] = prefix;
        return size++;
    }

    private String makeUniquePrefix()
    {
        String prefix;
        for(prefix = (new StringBuilder(5)).append("ns").append(size).toString(); getNamespaceURI(prefix) != null; prefix = (new StringBuilder()).append(prefix).append('_').toString());
        return prefix;
    }

    public Element getCurrent()
    {
        return current;
    }

    public int getPrefixIndex(String uri)
    {
        for(int i = size - 1; i >= 0; i--)
            if(nsUris[i].equals(uri))
                return i;

        throw new IllegalStateException();
    }

    public String getPrefix(int prefixIndex)
    {
        return prefixes[prefixIndex];
    }

    public String getNamespaceURI(int prefixIndex)
    {
        return nsUris[prefixIndex];
    }

    public String getNamespaceURI(String prefix)
    {
        for(int i = size - 1; i >= 0; i--)
            if(prefixes[i].equals(prefix))
                return nsUris[i];

        return null;
    }

    public String getPrefix(String uri)
    {
        if(collectionMode)
            return declareNamespace(uri, null, false);
        for(int i = size - 1; i >= 0; i--)
            if(nsUris[i].equals(uri))
                return prefixes[i];

        return null;
    }

    public Iterator getPrefixes(String uri)
    {
        String prefix = getPrefix(uri);
        if(prefix == null)
            return Collections.emptySet().iterator();
        else
            return Collections.singleton(uri).iterator();
    }

    public String declareNamespace(String namespaceUri, String preferedPrefix, boolean requirePrefix)
    {
        int idx = declareNsUri(namespaceUri, preferedPrefix, requirePrefix);
        return getPrefix(idx);
    }

    public int count()
    {
        return size;
    }

    private final XMLSerializer owner;
    private String prefixes[];
    private String nsUris[];
    private int size;
    private Element current;
    private final Element top;
    private NamespacePrefixMapper prefixMapper;
    public boolean collectionMode;
    private static final NamespacePrefixMapper defaultNamespacePrefixMapper = new NamespacePrefixMapper() {

        public String getPreferredPrefix(String namespaceUri, String suggestion, boolean requirePrefix)
        {
            if(namespaceUri.equals("http://www.w3.org/2001/XMLSchema-instance"))
                return "xsi";
            if(namespaceUri.equals("http://www.w3.org/2001/XMLSchema"))
                return "xs";
            if(namespaceUri.equals("http://www.w3.org/2005/05/xmlmime"))
                return "xmime";
            else
                return suggestion;
        }

    }
;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/output/NamespaceContextImpl.desiredAssertionStatus();







}

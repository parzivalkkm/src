// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContainerElement.java

package com.sun.xml.txw2;

import com.sun.xml.txw2.annotation.XmlAttribute;
import com.sun.xml.txw2.annotation.XmlCDATA;
import com.sun.xml.txw2.annotation.XmlElement;
import com.sun.xml.txw2.annotation.XmlNamespace;
import com.sun.xml.txw2.annotation.XmlValue;
import java.lang.reflect.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.txw2:
//            EndTag, StartTag, TypedXmlWriter, IllegalAnnotationException, 
//            Cdata, Pcdata, IllegalSignatureException, EndDocument, 
//            Comment, Document, Text, Content, 
//            TXW

final class ContainerElement
    implements InvocationHandler, TypedXmlWriter
{

    public ContainerElement(Document document, ContainerElement parent, String nsUri, String localName)
    {
        this.parent = parent;
        this.document = document;
        this.nsUri = nsUri;
        startTag = new StartTag(this, nsUri, localName);
        tail = startTag;
        if(isRoot())
            document.setFirstContent(startTag);
    }

    private boolean isRoot()
    {
        return parent == null;
    }

    private boolean isCommitted()
    {
        return tail == null;
    }

    public Document getDocument()
    {
        return document;
    }

    boolean isBlocked()
    {
        return blocked && !isCommitted();
    }

    public void block()
    {
        blocked = true;
    }

    public Object invoke(Object proxy, Method method, Object args[])
        throws Throwable
    {
        if(method.getDeclaringClass() == com/sun/xml/txw2/TypedXmlWriter || method.getDeclaringClass() == java/lang/Object)
            try
            {
                return method.invoke(this, args);
            }
            catch(InvocationTargetException e)
            {
                throw e.getTargetException();
            }
        XmlAttribute xa = (XmlAttribute)method.getAnnotation(com/sun/xml/txw2/annotation/XmlAttribute);
        XmlValue xv = (XmlValue)method.getAnnotation(com/sun/xml/txw2/annotation/XmlValue);
        XmlElement xe = (XmlElement)method.getAnnotation(com/sun/xml/txw2/annotation/XmlElement);
        if(xa != null)
            if(xv != null || xe != null)
            {
                throw new IllegalAnnotationException(method.toString());
            } else
            {
                addAttribute(xa, method, args);
                return proxy;
            }
        if(xv != null)
        {
            if(xe != null)
            {
                throw new IllegalAnnotationException(method.toString());
            } else
            {
                _pcdata(((Object) (args)));
                return proxy;
            }
        } else
        {
            return addElement(xe, method, args);
        }
    }

    private void addAttribute(XmlAttribute xa, Method method, Object args[])
    {
        if(!$assertionsDisabled && xa == null)
            throw new AssertionError();
        checkStartTag();
        String localName = xa.value();
        if(xa.value().length() == 0)
            localName = method.getName();
        _attribute(xa.ns(), localName, ((Object) (args)));
    }

    private void checkStartTag()
    {
        if(startTag == null)
            throw new IllegalStateException("start tag has already been written");
        else
            return;
    }

    private Object addElement(XmlElement e, Method method, Object args[])
    {
        Class rt = method.getReturnType();
        String nsUri = "##default";
        String localName = method.getName();
        if(e != null)
        {
            if(e.value().length() != 0)
                localName = e.value();
            nsUri = e.ns();
        }
        if(nsUri.equals("##default"))
        {
            Class c = method.getDeclaringClass();
            XmlElement ce = (XmlElement)c.getAnnotation(com/sun/xml/txw2/annotation/XmlElement);
            if(ce != null)
                nsUri = ce.ns();
            if(nsUri.equals("##default"))
                nsUri = getNamespace(c.getPackage());
        }
        if(rt == Void.TYPE)
        {
            boolean isCDATA = method.getAnnotation(com/sun/xml/txw2/annotation/XmlCDATA) != null;
            StartTag st = new StartTag(document, nsUri, localName);
            addChild(st);
            Object aobj[] = args;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object arg = aobj[j];
                Text text;
                if(isCDATA)
                    text = new Cdata(document, st, arg);
                else
                    text = new Pcdata(document, st, arg);
                addChild(text);
            }

            addChild(new EndTag());
            return null;
        }
        if(com/sun/xml/txw2/TypedXmlWriter.isAssignableFrom(rt))
            return _element(nsUri, localName, rt);
        else
            throw new IllegalSignatureException((new StringBuilder()).append("Illegal return type: ").append(rt).toString());
    }

    private String getNamespace(Package pkg)
    {
        if(pkg == null)
            return "";
        XmlNamespace ns = (XmlNamespace)pkg.getAnnotation(com/sun/xml/txw2/annotation/XmlNamespace);
        String nsUri;
        if(ns != null)
            nsUri = ns.value();
        else
            nsUri = "";
        return nsUri;
    }

    private void addChild(Content child)
    {
        tail.setNext(document, child);
        tail = child;
    }

    public void commit()
    {
        commit(true);
    }

    public void commit(boolean includingAllPredecessors)
    {
        _commit(includingAllPredecessors);
        document.flush();
    }

    private void _commit(boolean includingAllPredecessors)
    {
        if(isCommitted())
            return;
        addChild(endTag);
        if(isRoot())
            addChild(new EndDocument());
        tail = null;
        if(includingAllPredecessors)
        {
            for(ContainerElement e = this; e != null; e = e.parent)
                while(e.prevOpen != null) 
                    e.prevOpen._commit(false);

        }
        while(lastOpenChild != null) 
            lastOpenChild._commit(false);
        if(parent != null)
        {
            if(parent.lastOpenChild == this)
            {
                if(!$assertionsDisabled && nextOpen != null)
                    throw new AssertionError("this must be the last one");
                parent.lastOpenChild = prevOpen;
            } else
            {
                if(!$assertionsDisabled && nextOpen.prevOpen != this)
                    throw new AssertionError();
                nextOpen.prevOpen = prevOpen;
            }
            if(prevOpen != null)
            {
                if(!$assertionsDisabled && prevOpen.nextOpen != this)
                    throw new AssertionError();
                prevOpen.nextOpen = nextOpen;
            }
        }
        nextOpen = null;
        prevOpen = null;
    }

    public void _attribute(String localName, Object value)
    {
        _attribute("", localName, value);
    }

    public void _attribute(String nsUri, String localName, Object value)
    {
        checkStartTag();
        startTag.addAttribute(nsUri, localName, value);
    }

    public void _attribute(QName attributeName, Object value)
    {
        _attribute(attributeName.getNamespaceURI(), attributeName.getLocalPart(), value);
    }

    public void _namespace(String uri)
    {
        _namespace(uri, false);
    }

    public void _namespace(String uri, String prefix)
    {
        if(prefix == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            checkStartTag();
            startTag.addNamespaceDecl(uri, prefix, false);
            return;
        }
    }

    public void _namespace(String uri, boolean requirePrefix)
    {
        checkStartTag();
        startTag.addNamespaceDecl(uri, null, requirePrefix);
    }

    public void _pcdata(Object value)
    {
        addChild(new Pcdata(document, startTag, value));
    }

    public void _cdata(Object value)
    {
        addChild(new Cdata(document, startTag, value));
    }

    public void _comment(Object value)
        throws UnsupportedOperationException
    {
        addChild(new Comment(document, startTag, value));
    }

    public TypedXmlWriter _element(String localName, Class contentModel)
    {
        return _element(nsUri, localName, contentModel);
    }

    public TypedXmlWriter _element(QName tagName, Class contentModel)
    {
        return _element(tagName.getNamespaceURI(), tagName.getLocalPart(), contentModel);
    }

    public TypedXmlWriter _element(Class contentModel)
    {
        return _element(TXW.getTagName(contentModel), contentModel);
    }

    public TypedXmlWriter _cast(Class facadeType)
    {
        return (TypedXmlWriter)facadeType.cast(Proxy.newProxyInstance(facadeType.getClassLoader(), new Class[] {
            facadeType
        }, this));
    }

    public TypedXmlWriter _element(String nsUri, String localName, Class contentModel)
    {
        ContainerElement child = new ContainerElement(document, this, nsUri, localName);
        addChild(child.startTag);
        tail = child.endTag;
        if(lastOpenChild != null)
        {
            if(!$assertionsDisabled && lastOpenChild.parent != this)
                throw new AssertionError();
            if(!$assertionsDisabled && child.prevOpen != null)
                throw new AssertionError();
            if(!$assertionsDisabled && child.nextOpen != null)
                throw new AssertionError();
            child.prevOpen = lastOpenChild;
            if(!$assertionsDisabled && lastOpenChild.nextOpen != null)
                throw new AssertionError();
            lastOpenChild.nextOpen = child;
        }
        lastOpenChild = child;
        return child._cast(contentModel);
    }

    final Document document;
    StartTag startTag;
    final EndTag endTag = new EndTag();
    private final String nsUri;
    private Content tail;
    private ContainerElement prevOpen;
    private ContainerElement nextOpen;
    private final ContainerElement parent;
    private ContainerElement lastOpenChild;
    private boolean blocked;
    static final boolean $assertionsDisabled = !com/sun/xml/txw2/ContainerElement.desiredAssertionStatus();

}

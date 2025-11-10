// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QualifiedName.java

package com.sun.xml.fastinfoset;

import javax.xml.namespace.QName;

public class QualifiedName
{

    public QualifiedName()
    {
    }

    public QualifiedName(String prefix, String namespaceName, String localName, String qName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
    }

    public void set(String prefix, String namespaceName, String localName, String qName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
        qNameObject = null;
    }

    public QualifiedName(String prefix, String namespaceName, String localName, String qName, int index)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        this.index = index;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName, String qName, int index)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        this.index = index;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName, String localName, String qName, int index, int prefixIndex, int namespaceNameIndex, 
            int localNameIndex)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        this.index = index;
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName, String qName, int index, int prefixIndex, int namespaceNameIndex, 
            int localNameIndex)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        this.qName = qName;
        this.index = index;
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName, String localName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName, String localName, int prefixIndex, int namespaceNameIndex, int localNameIndex, char charBuffer[])
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        if(charBuffer != null)
        {
            int l1 = prefix.length();
            int l2 = localName.length();
            int total = l1 + l2 + 1;
            if(total < charBuffer.length)
            {
                prefix.getChars(0, l1, charBuffer, 0);
                charBuffer[l1] = ':';
                localName.getChars(0, l2, charBuffer, l1 + 1);
                qName = new String(charBuffer, 0, total);
            } else
            {
                qName = createQNameString(prefix, localName);
            }
        } else
        {
            qName = this.localName;
        }
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
        index = -1;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName, int prefixIndex, int namespaceNameIndex, int localNameIndex, char charBuffer[])
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        if(charBuffer != null)
        {
            int l1 = prefix.length();
            int l2 = localName.length();
            int total = l1 + l2 + 1;
            if(total < charBuffer.length)
            {
                prefix.getChars(0, l1, charBuffer, 0);
                charBuffer[l1] = ':';
                localName.getChars(0, l2, charBuffer, l1 + 1);
                qName = new String(charBuffer, 0, total);
            } else
            {
                qName = createQNameString(prefix, localName);
            }
        } else
        {
            qName = this.localName;
        }
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
        index = -1;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName, String localName, int index)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        this.index = index;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName, int index)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        this.index = index;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName, String localName, int index, int prefixIndex, int namespaceNameIndex, int localNameIndex)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        this.index = index;
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
    }

    public final QualifiedName set(String prefix, String namespaceName, String localName, int index, int prefixIndex, int namespaceNameIndex, int localNameIndex)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        this.localName = localName;
        qName = createQNameString(prefix, localName);
        this.index = index;
        this.prefixIndex = prefixIndex + 1;
        this.namespaceNameIndex = namespaceNameIndex + 1;
        this.localNameIndex = localNameIndex;
        qNameObject = null;
        return this;
    }

    public QualifiedName(String prefix, String namespaceName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        localName = "";
        qName = "";
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
    }

    public final QualifiedName set(String prefix, String namespaceName)
    {
        this.prefix = prefix;
        this.namespaceName = namespaceName;
        localName = "";
        qName = "";
        index = -1;
        prefixIndex = 0;
        namespaceNameIndex = 0;
        localNameIndex = -1;
        qNameObject = null;
        return this;
    }

    public final QName getQName()
    {
        if(qNameObject == null)
            qNameObject = new QName(namespaceName, localName, prefix);
        return qNameObject;
    }

    public final String getQNameString()
    {
        if(qName != "")
            return qName;
        else
            return qName = createQNameString(prefix, localName);
    }

    public final void createAttributeValues(int size)
    {
        attributeId = localNameIndex | namespaceNameIndex << 20;
        attributeHash = localNameIndex % size;
    }

    private final String createQNameString(String p, String l)
    {
        if(p != null && p.length() > 0)
        {
            StringBuffer b = new StringBuffer(p);
            b.append(':');
            b.append(l);
            return b.toString();
        } else
        {
            return l;
        }
    }

    public String prefix;
    public String namespaceName;
    public String localName;
    public String qName;
    public int index;
    public int prefixIndex;
    public int namespaceNameIndex;
    public int localNameIndex;
    public int attributeId;
    public int attributeHash;
    private QName qNameObject;
}

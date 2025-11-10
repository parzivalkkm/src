// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerializerVocabulary.java

package com.sun.xml.fastinfoset.vocab;

import com.sun.xml.fastinfoset.EncodingConstants;
import com.sun.xml.fastinfoset.QualifiedName;
import com.sun.xml.fastinfoset.util.*;
import java.util.Iterator;
import java.util.Set;
import javax.xml.namespace.QName;
import org.jvnet.fastinfoset.Vocabulary;

// Referenced classes of package com.sun.xml.fastinfoset.vocab:
//            Vocabulary

public class SerializerVocabulary extends com.sun.xml.fastinfoset.vocab.Vocabulary
{

    public SerializerVocabulary()
    {
        tables = new KeyIntMap[12];
        tables[0] = restrictedAlphabet = new StringIntMap(4);
        tables[1] = encodingAlgorithm = new StringIntMap(4);
        tables[2] = prefix = new FixedEntryStringIntMap("xml", 8);
        tables[3] = namespaceName = new FixedEntryStringIntMap("http://www.w3.org/XML/1998/namespace", 8);
        tables[4] = localName = new StringIntMap();
        tables[5] = otherNCName = new StringIntMap(4);
        tables[6] = otherURI = new StringIntMap(4);
        tables[7] = attributeValue = new StringIntMap();
        tables[8] = otherString = new CharArrayIntMap(4);
        tables[9] = characterContentChunk = new CharArrayIntMap();
        tables[10] = elementName = new LocalNameQualifiedNamesMap();
        tables[11] = attributeName = new LocalNameQualifiedNamesMap();
    }

    public SerializerVocabulary(Vocabulary v, boolean useLocalNameAsKey)
    {
        this();
        _useLocalNameAsKey = useLocalNameAsKey;
        convertVocabulary(v);
    }

    public SerializerVocabulary getReadOnlyVocabulary()
    {
        return _readOnlyVocabulary;
    }

    protected void setReadOnlyVocabulary(SerializerVocabulary readOnlyVocabulary, boolean clear)
    {
        for(int i = 0; i < tables.length; i++)
            tables[i].setReadOnlyMap(readOnlyVocabulary.tables[i], clear);

    }

    public void setInitialVocabulary(SerializerVocabulary initialVocabulary, boolean clear)
    {
        setExternalVocabularyURI(null);
        setInitialReadOnlyVocabulary(true);
        setReadOnlyVocabulary(initialVocabulary, clear);
    }

    public void setExternalVocabulary(String externalVocabularyURI, SerializerVocabulary externalVocabulary, boolean clear)
    {
        setInitialReadOnlyVocabulary(false);
        setExternalVocabularyURI(externalVocabularyURI);
        setReadOnlyVocabulary(externalVocabulary, clear);
    }

    public void clear()
    {
        for(int i = 0; i < tables.length; i++)
            tables[i].clear();

    }

    private void convertVocabulary(Vocabulary v)
    {
        addToTable(v.restrictedAlphabets.iterator(), restrictedAlphabet);
        addToTable(v.encodingAlgorithms.iterator(), encodingAlgorithm);
        addToTable(v.prefixes.iterator(), prefix);
        addToTable(v.namespaceNames.iterator(), namespaceName);
        addToTable(v.localNames.iterator(), localName);
        addToTable(v.otherNCNames.iterator(), otherNCName);
        addToTable(v.otherURIs.iterator(), otherURI);
        addToTable(v.attributeValues.iterator(), attributeValue);
        addToTable(v.otherStrings.iterator(), otherString);
        addToTable(v.characterContentChunks.iterator(), characterContentChunk);
        addToTable(v.elements.iterator(), elementName);
        addToTable(v.attributes.iterator(), attributeName);
    }

    private void addToTable(Iterator i, StringIntMap m)
    {
        for(; i.hasNext(); addToTable((String)i.next(), m));
    }

    private void addToTable(String s, StringIntMap m)
    {
        if(s.length() == 0)
        {
            return;
        } else
        {
            m.obtainIndex(s);
            return;
        }
    }

    private void addToTable(Iterator i, CharArrayIntMap m)
    {
        for(; i.hasNext(); addToTable((String)i.next(), m));
    }

    private void addToTable(String s, CharArrayIntMap m)
    {
        if(s.length() == 0)
        {
            return;
        } else
        {
            char c[] = s.toCharArray();
            m.obtainIndex(c, 0, c.length, false);
            return;
        }
    }

    private void addToTable(Iterator i, LocalNameQualifiedNamesMap m)
    {
        for(; i.hasNext(); addToNameTable((QName)i.next(), m));
    }

    private void addToNameTable(QName n, LocalNameQualifiedNamesMap m)
    {
        int namespaceURIIndex = -1;
        int prefixIndex = -1;
        if(n.getNamespaceURI().length() > 0)
        {
            namespaceURIIndex = namespaceName.obtainIndex(n.getNamespaceURI());
            if(namespaceURIIndex == -1)
                namespaceURIIndex = namespaceName.get(n.getNamespaceURI());
            if(n.getPrefix().length() > 0)
            {
                prefixIndex = prefix.obtainIndex(n.getPrefix());
                if(prefixIndex == -1)
                    prefixIndex = prefix.get(n.getPrefix());
            }
        }
        int localNameIndex = localName.obtainIndex(n.getLocalPart());
        if(localNameIndex == -1)
            localNameIndex = localName.get(n.getLocalPart());
        QualifiedName name = new QualifiedName(n.getPrefix(), n.getNamespaceURI(), n.getLocalPart(), m.getNextIndex(), prefixIndex, namespaceURIIndex, localNameIndex);
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = null;
        if(_useLocalNameAsKey)
        {
            entry = m.obtainEntry(n.getLocalPart());
        } else
        {
            String qName = prefixIndex != -1 ? (new StringBuilder()).append(n.getPrefix()).append(":").append(n.getLocalPart()).toString() : n.getLocalPart();
            entry = m.obtainEntry(qName);
        }
        entry.addQualifiedName(name);
    }

    public final StringIntMap restrictedAlphabet;
    public final StringIntMap encodingAlgorithm;
    public final StringIntMap namespaceName;
    public final StringIntMap prefix;
    public final StringIntMap localName;
    public final StringIntMap otherNCName;
    public final StringIntMap otherURI;
    public final StringIntMap attributeValue;
    public final CharArrayIntMap otherString;
    public final CharArrayIntMap characterContentChunk;
    public final LocalNameQualifiedNamesMap elementName;
    public final LocalNameQualifiedNamesMap attributeName;
    public final KeyIntMap tables[];
    protected boolean _useLocalNameAsKey;
    protected SerializerVocabulary _readOnlyVocabulary;
}

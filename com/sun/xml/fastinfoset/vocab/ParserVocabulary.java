// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserVocabulary.java

package com.sun.xml.fastinfoset.vocab;

import com.sun.xml.fastinfoset.EncodingConstants;
import com.sun.xml.fastinfoset.QualifiedName;
import com.sun.xml.fastinfoset.util.*;
import java.util.Iterator;
import java.util.Set;
import javax.xml.namespace.QName;
import org.jvnet.fastinfoset.Vocabulary;

// Referenced classes of package com.sun.xml.fastinfoset.vocab:
//            Vocabulary, SerializerVocabulary

public class ParserVocabulary extends com.sun.xml.fastinfoset.vocab.Vocabulary
{

    private static int getIntegerValueFromProperty(String property)
    {
        String value = System.getProperty(property);
        if(value == null)
            return 0x7fffffff;
        try
        {
            return Math.max(Integer.parseInt(value), 10);
        }
        catch(NumberFormatException e)
        {
            return 0x7fffffff;
        }
    }

    public ParserVocabulary()
    {
        restrictedAlphabet = new CharArrayArray(10, 256);
        encodingAlgorithm = new StringArray(10, 256, true);
        tables = new ValueArray[12];
        namespaceName = new StringArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, false);
        prefix = new PrefixArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS);
        localName = new StringArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, false);
        otherNCName = new StringArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, false);
        otherURI = new StringArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, true);
        attributeValue = new StringArray(10, NON_IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, true);
        otherString = new CharArrayArray(10, NON_IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS);
        characterContentChunk = new ContiguousCharArrayArray(10, NON_IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS, 512, NON_IDENTIFYING_STRING_TABLE_MAXIMUM_CHARACTERS);
        elementName = new QualifiedNameArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS);
        attributeName = new QualifiedNameArray(10, IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS);
        tables[0] = restrictedAlphabet;
        tables[1] = encodingAlgorithm;
        tables[2] = prefix;
        tables[3] = namespaceName;
        tables[4] = localName;
        tables[5] = otherNCName;
        tables[6] = otherURI;
        tables[7] = attributeValue;
        tables[8] = otherString;
        tables[9] = characterContentChunk;
        tables[10] = elementName;
        tables[11] = attributeName;
    }

    public ParserVocabulary(Vocabulary v)
    {
        this();
        convertVocabulary(v);
    }

    void setReadOnlyVocabulary(ParserVocabulary readOnlyVocabulary, boolean clear)
    {
        for(int i = 0; i < tables.length; i++)
            tables[i].setReadOnlyArray(readOnlyVocabulary.tables[i], clear);

    }

    public void setInitialVocabulary(ParserVocabulary initialVocabulary, boolean clear)
    {
        setExternalVocabularyURI(null);
        setInitialReadOnlyVocabulary(true);
        setReadOnlyVocabulary(initialVocabulary, clear);
    }

    public void setReferencedVocabulary(String referencedVocabularyURI, ParserVocabulary referencedVocabulary, boolean clear)
    {
        if(!referencedVocabularyURI.equals(getExternalVocabularyURI()))
        {
            setInitialReadOnlyVocabulary(false);
            setExternalVocabularyURI(referencedVocabularyURI);
            setReadOnlyVocabulary(referencedVocabulary, clear);
        }
    }

    public void clear()
    {
        for(int i = 0; i < tables.length; i++)
            tables[i].clear();

    }

    private void convertVocabulary(Vocabulary v)
    {
        StringIntMap prefixMap = new FixedEntryStringIntMap("xml", 8);
        StringIntMap namespaceNameMap = new FixedEntryStringIntMap("http://www.w3.org/XML/1998/namespace", 8);
        StringIntMap localNameMap = new StringIntMap();
        addToTable(v.restrictedAlphabets.iterator(), restrictedAlphabet);
        addToTable(v.encodingAlgorithms.iterator(), encodingAlgorithm);
        addToTable(v.prefixes.iterator(), prefix, prefixMap);
        addToTable(v.namespaceNames.iterator(), namespaceName, namespaceNameMap);
        addToTable(v.localNames.iterator(), localName, localNameMap);
        addToTable(v.otherNCNames.iterator(), otherNCName);
        addToTable(v.otherURIs.iterator(), otherURI);
        addToTable(v.attributeValues.iterator(), attributeValue);
        addToTable(v.otherStrings.iterator(), otherString);
        addToTable(v.characterContentChunks.iterator(), characterContentChunk);
        addToTable(v.elements.iterator(), elementName, false, prefixMap, namespaceNameMap, localNameMap);
        addToTable(v.attributes.iterator(), attributeName, true, prefixMap, namespaceNameMap, localNameMap);
    }

    private void addToTable(Iterator i, StringArray a)
    {
        for(; i.hasNext(); addToTable((String)i.next(), a, null));
    }

    private void addToTable(Iterator i, StringArray a, StringIntMap m)
    {
        for(; i.hasNext(); addToTable((String)i.next(), a, m));
    }

    private void addToTable(String s, StringArray a, StringIntMap m)
    {
        if(s.length() == 0)
            return;
        if(m != null)
            m.obtainIndex(s);
        a.add(s);
    }

    private void addToTable(Iterator i, PrefixArray a, StringIntMap m)
    {
        for(; i.hasNext(); addToTable((String)i.next(), a, m));
    }

    private void addToTable(String s, PrefixArray a, StringIntMap m)
    {
        if(s.length() == 0)
            return;
        if(m != null)
            m.obtainIndex(s);
        a.add(s);
    }

    private void addToTable(Iterator i, ContiguousCharArrayArray a)
    {
        for(; i.hasNext(); addToTable((String)i.next(), a));
    }

    private void addToTable(String s, ContiguousCharArrayArray a)
    {
        if(s.length() == 0)
        {
            return;
        } else
        {
            char c[] = s.toCharArray();
            a.add(c, c.length);
            return;
        }
    }

    private void addToTable(Iterator i, CharArrayArray a)
    {
        for(; i.hasNext(); addToTable((String)i.next(), a));
    }

    private void addToTable(String s, CharArrayArray a)
    {
        if(s.length() == 0)
        {
            return;
        } else
        {
            char c[] = s.toCharArray();
            a.add(new CharArray(c, 0, c.length, false));
            return;
        }
    }

    private void addToTable(Iterator i, QualifiedNameArray a, boolean isAttribute, StringIntMap prefixMap, StringIntMap namespaceNameMap, StringIntMap localNameMap)
    {
        for(; i.hasNext(); addToNameTable((QName)i.next(), a, isAttribute, prefixMap, namespaceNameMap, localNameMap));
    }

    private void addToNameTable(QName n, QualifiedNameArray a, boolean isAttribute, StringIntMap prefixMap, StringIntMap namespaceNameMap, StringIntMap localNameMap)
    {
        int namespaceURIIndex = -1;
        int prefixIndex = -1;
        if(n.getNamespaceURI().length() > 0)
        {
            namespaceURIIndex = namespaceNameMap.obtainIndex(n.getNamespaceURI());
            if(namespaceURIIndex == -1)
            {
                namespaceURIIndex = namespaceName.getSize();
                namespaceName.add(n.getNamespaceURI());
            }
            if(n.getPrefix().length() > 0)
            {
                prefixIndex = prefixMap.obtainIndex(n.getPrefix());
                if(prefixIndex == -1)
                {
                    prefixIndex = prefix.getSize();
                    prefix.add(n.getPrefix());
                }
            }
        }
        int localNameIndex = localNameMap.obtainIndex(n.getLocalPart());
        if(localNameIndex == -1)
        {
            localNameIndex = localName.getSize();
            localName.add(n.getLocalPart());
        }
        QualifiedName name = new QualifiedName(n.getPrefix(), n.getNamespaceURI(), n.getLocalPart(), a.getSize(), prefixIndex, namespaceURIIndex, localNameIndex);
        if(isAttribute)
            name.createAttributeValues(256);
        a.add(name);
    }

    public static final String IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS_PEOPERTY = "com.sun.xml.fastinfoset.vocab.ParserVocabulary.IdentifyingStringTable.maximumItems";
    public static final String NON_IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS_PEOPERTY = "com.sun.xml.fastinfoset.vocab.ParserVocabulary.NonIdentifyingStringTable.maximumItems";
    public static final String NON_IDENTIFYING_STRING_TABLE_MAXIMUM_CHARACTERS_PEOPERTY = "com.sun.xml.fastinfoset.vocab.ParserVocabulary.NonIdentifyingStringTable.maximumCharacters";
    protected static final int IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS = getIntegerValueFromProperty("com.sun.xml.fastinfoset.vocab.ParserVocabulary.IdentifyingStringTable.maximumItems");
    protected static final int NON_IDENTIFYING_STRING_TABLE_MAXIMUM_ITEMS = getIntegerValueFromProperty("com.sun.xml.fastinfoset.vocab.ParserVocabulary.NonIdentifyingStringTable.maximumItems");
    protected static final int NON_IDENTIFYING_STRING_TABLE_MAXIMUM_CHARACTERS = getIntegerValueFromProperty("com.sun.xml.fastinfoset.vocab.ParserVocabulary.NonIdentifyingStringTable.maximumCharacters");
    public final CharArrayArray restrictedAlphabet;
    public final StringArray encodingAlgorithm;
    public final StringArray namespaceName;
    public final PrefixArray prefix;
    public final StringArray localName;
    public final StringArray otherNCName;
    public final StringArray otherURI;
    public final StringArray attributeValue;
    public final CharArrayArray otherString;
    public final ContiguousCharArrayArray characterContentChunk;
    public final QualifiedNameArray elementName;
    public final QualifiedNameArray attributeName;
    public final ValueArray tables[];
    protected SerializerVocabulary _readOnlyVocabulary;

}

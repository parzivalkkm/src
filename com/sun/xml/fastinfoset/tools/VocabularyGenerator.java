// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VocabularyGenerator.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.QualifiedName;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import com.sun.xml.fastinfoset.vocab.SerializerVocabulary;
import java.util.Set;
import org.jvnet.fastinfoset.FastInfosetSerializer;
import org.jvnet.fastinfoset.Vocabulary;
import org.xml.sax.*;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

public class VocabularyGenerator extends DefaultHandler
    implements LexicalHandler
{

    public VocabularyGenerator()
    {
        attributeValueSizeConstraint = 32;
        characterContentChunkSizeContraint = 32;
        _serializerVocabulary = new SerializerVocabulary();
        _parserVocabulary = new ParserVocabulary();
        _v = new Vocabulary();
    }

    public VocabularyGenerator(SerializerVocabulary serializerVocabulary)
    {
        attributeValueSizeConstraint = 32;
        characterContentChunkSizeContraint = 32;
        _serializerVocabulary = serializerVocabulary;
        _parserVocabulary = new ParserVocabulary();
        _v = new Vocabulary();
    }

    public VocabularyGenerator(ParserVocabulary parserVocabulary)
    {
        attributeValueSizeConstraint = 32;
        characterContentChunkSizeContraint = 32;
        _serializerVocabulary = new SerializerVocabulary();
        _parserVocabulary = parserVocabulary;
        _v = new Vocabulary();
    }

    public VocabularyGenerator(SerializerVocabulary serializerVocabulary, ParserVocabulary parserVocabulary)
    {
        attributeValueSizeConstraint = 32;
        characterContentChunkSizeContraint = 32;
        _serializerVocabulary = serializerVocabulary;
        _parserVocabulary = parserVocabulary;
        _v = new Vocabulary();
    }

    public Vocabulary getVocabulary()
    {
        return _v;
    }

    public void setCharacterContentChunkSizeLimit(int size)
    {
        if(size < 0)
            size = 0;
        characterContentChunkSizeContraint = size;
    }

    public int getCharacterContentChunkSizeLimit()
    {
        return characterContentChunkSizeContraint;
    }

    public void setAttributeValueSizeLimit(int size)
    {
        if(size < 0)
            size = 0;
        attributeValueSizeConstraint = size;
    }

    public int getAttributeValueSizeLimit()
    {
        return attributeValueSizeConstraint;
    }

    public void startDocument()
        throws SAXException
    {
    }

    public void endDocument()
        throws SAXException
    {
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        addToTable(prefix, _v.prefixes, _serializerVocabulary.prefix, _parserVocabulary.prefix);
        addToTable(uri, _v.namespaceNames, _serializerVocabulary.namespaceName, _parserVocabulary.namespaceName);
    }

    public void endPrefixMapping(String s)
        throws SAXException
    {
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        addToNameTable(namespaceURI, qName, localName, _v.elements, _serializerVocabulary.elementName, _parserVocabulary.elementName, false);
        for(int a = 0; a < atts.getLength(); a++)
        {
            addToNameTable(atts.getURI(a), atts.getQName(a), atts.getLocalName(a), _v.attributes, _serializerVocabulary.attributeName, _parserVocabulary.attributeName, true);
            String value = atts.getValue(a);
            if(value.length() < attributeValueSizeConstraint)
                addToTable(value, _v.attributeValues, _serializerVocabulary.attributeValue, _parserVocabulary.attributeValue);
        }

    }

    public void endElement(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void characters(char ch[], int start, int length)
        throws SAXException
    {
        if(length < characterContentChunkSizeContraint)
            addToCharArrayTable(new CharArray(ch, start, length, true));
    }

    public void ignorableWhitespace(char ac[], int i, int j)
        throws SAXException
    {
    }

    public void processingInstruction(String s, String s1)
        throws SAXException
    {
    }

    public void setDocumentLocator(Locator locator1)
    {
    }

    public void skippedEntity(String s)
        throws SAXException
    {
    }

    public void comment(char ac[], int i, int j)
        throws SAXException
    {
    }

    public void startCDATA()
        throws SAXException
    {
    }

    public void endCDATA()
        throws SAXException
    {
    }

    public void startDTD(String s, String s1, String s2)
        throws SAXException
    {
    }

    public void endDTD()
        throws SAXException
    {
    }

    public void startEntity(String s)
        throws SAXException
    {
    }

    public void endEntity(String s)
        throws SAXException
    {
    }

    public void addToTable(String s, Set v, StringIntMap m, StringArray a)
    {
        if(s.length() == 0)
            return;
        if(m.obtainIndex(s) == -1)
            a.add(s);
        v.add(s);
    }

    public void addToTable(String s, Set v, StringIntMap m, PrefixArray a)
    {
        if(s.length() == 0)
            return;
        if(m.obtainIndex(s) == -1)
            a.add(s);
        v.add(s);
    }

    public void addToCharArrayTable(CharArray c)
    {
        if(_serializerVocabulary.characterContentChunk.obtainIndex(c.ch, c.start, c.length, false) == -1)
            _parserVocabulary.characterContentChunk.add(c.ch, c.length);
        _v.characterContentChunks.add(c.toString());
    }

    public void addToNameTable(String namespaceURI, String qName, String localName, Set v, LocalNameQualifiedNamesMap m, QualifiedNameArray a, boolean isAttribute)
        throws SAXException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = m.obtainEntry(qName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
                    return;

        }
        String prefix = getPrefixFromQualifiedName(qName);
        int namespaceURIIndex = -1;
        int prefixIndex = -1;
        int localNameIndex = -1;
        if(namespaceURI.length() > 0)
        {
            namespaceURIIndex = _serializerVocabulary.namespaceName.get(namespaceURI);
            if(namespaceURIIndex == -1)
                throw new SAXException(CommonResourceBundle.getInstance().getString("message.namespaceURINotIndexed", new Object[] {
                    Integer.valueOf(namespaceURIIndex)
                }));
            if(prefix.length() > 0)
            {
                prefixIndex = _serializerVocabulary.prefix.get(prefix);
                if(prefixIndex == -1)
                    throw new SAXException(CommonResourceBundle.getInstance().getString("message.prefixNotIndexed", new Object[] {
                        Integer.valueOf(prefixIndex)
                    }));
            }
        }
        localNameIndex = _serializerVocabulary.localName.obtainIndex(localName);
        if(localNameIndex == -1)
        {
            _parserVocabulary.localName.add(localName);
            localNameIndex = _parserVocabulary.localName.getSize() - 1;
        }
        QualifiedName name = new QualifiedName(prefix, namespaceURI, localName, m.getNextIndex(), prefixIndex, namespaceURIIndex, localNameIndex);
        if(isAttribute)
            name.createAttributeValues(256);
        entry.addQualifiedName(name);
        a.add(name);
        v.add(name.getQName());
    }

    public static String getPrefixFromQualifiedName(String qName)
    {
        int i = qName.indexOf(':');
        String prefix = "";
        if(i != -1)
            prefix = qName.substring(0, i);
        return prefix;
    }

    protected SerializerVocabulary _serializerVocabulary;
    protected ParserVocabulary _parserVocabulary;
    protected Vocabulary _v;
    protected int attributeValueSizeConstraint;
    protected int characterContentChunkSizeContraint;
}

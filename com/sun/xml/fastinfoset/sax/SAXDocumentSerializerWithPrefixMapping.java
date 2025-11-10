// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXDocumentSerializerWithPrefixMapping.java

package com.sun.xml.fastinfoset.sax;

import com.sun.xml.fastinfoset.EncodingConstants;
import com.sun.xml.fastinfoset.QualifiedName;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.SerializerVocabulary;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.jvnet.fastinfoset.FastInfosetException;
import org.jvnet.fastinfoset.RestrictedAlphabet;
import org.jvnet.fastinfoset.sax.EncodingAlgorithmAttributes;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.fastinfoset.sax:
//            SAXDocumentSerializer

public class SAXDocumentSerializerWithPrefixMapping extends SAXDocumentSerializer
{

    public SAXDocumentSerializerWithPrefixMapping(Map namespaceToPrefixMapping)
    {
        super(true);
        _namespaceToPrefixMapping = new HashMap(namespaceToPrefixMapping);
        _prefixToPrefixMapping = new HashMap();
        _namespaceToPrefixMapping.put("", "");
        _namespaceToPrefixMapping.put("http://www.w3.org/XML/1998/namespace", "xml");
        _declaredNamespaces = new StringIntMap(4);
    }

    public final void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        String p;
        try
        {
            if(!_elementHasNamespaces)
            {
                encodeTermination();
                mark();
                _elementHasNamespaces = true;
                write(56);
                _declaredNamespaces.clear();
                _declaredNamespaces.obtainIndex(uri);
            } else
            if(_declaredNamespaces.obtainIndex(uri) != -1)
            {
                p = getPrefix(uri);
                if(p != null)
                    _prefixToPrefixMapping.put(prefix, p);
                return;
            }
        }
        catch(IOException e)
        {
            throw new SAXException("startElement", e);
        }
        p = getPrefix(uri);
        if(p != null)
        {
            encodeNamespaceAttribute(p, uri);
            _prefixToPrefixMapping.put(prefix, p);
        } else
        {
            putPrefix(uri, prefix);
            encodeNamespaceAttribute(prefix, uri);
        }
    }

    protected final void encodeElement(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.elementName.obtainEntry(localName);
        if(entry._valueIndex > 0)
        {
            if(encodeElementMapEntry(entry, namespaceURI))
                return;
            if(_v.elementName.isQNameFromReadOnlyMap(entry._value[0]))
            {
                entry = _v.elementName.obtainDynamicEntry(localName);
                if(entry._valueIndex > 0 && encodeElementMapEntry(entry, namespaceURI))
                    return;
            }
        }
        encodeLiteralElementQualifiedNameOnThirdBit(namespaceURI, getPrefix(namespaceURI), localName, entry);
    }

    protected boolean encodeElementMapEntry(com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry, String namespaceURI)
        throws IOException
    {
        QualifiedName names[] = entry._value;
        for(int i = 0; i < entry._valueIndex; i++)
            if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
            {
                encodeNonZeroIntegerOnThirdBit(names[i].index);
                return true;
            }

        return false;
    }

    protected final void encodeAttributes(Attributes atts)
        throws IOException, FastInfosetException
    {
        if(atts instanceof EncodingAlgorithmAttributes)
        {
            EncodingAlgorithmAttributes eAtts = (EncodingAlgorithmAttributes)atts;
            for(int i = 0; i < eAtts.getLength(); i++)
            {
                String uri = atts.getURI(i);
                if(encodeAttribute(uri, atts.getQName(i), atts.getLocalName(i)))
                {
                    Object data = eAtts.getAlgorithmData(i);
                    if(data == null)
                    {
                        String value = eAtts.getValue(i);
                        boolean addToTable = isAttributeValueLengthMatchesLimit(value.length());
                        boolean mustToBeAddedToTable = eAtts.getToIndex(i);
                        String alphabet = eAtts.getAlpababet(i);
                        if(alphabet == null)
                        {
                            if(uri == "http://www.w3.org/2001/XMLSchema-instance" || uri.equals("http://www.w3.org/2001/XMLSchema-instance"))
                                value = convertQName(value);
                            encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, mustToBeAddedToTable);
                        } else
                        if(alphabet == "0123456789-:TZ ")
                            encodeDateTimeNonIdentifyingStringOnFirstBit(value, addToTable, mustToBeAddedToTable);
                        else
                        if(alphabet == "0123456789-+.E ")
                            encodeNumericNonIdentifyingStringOnFirstBit(value, addToTable, mustToBeAddedToTable);
                        else
                            encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, mustToBeAddedToTable);
                    } else
                    {
                        encodeNonIdentifyingStringOnFirstBit(eAtts.getAlgorithmURI(i), eAtts.getAlgorithmIndex(i), data);
                    }
                }
            }

        } else
        {
            for(int i = 0; i < atts.getLength(); i++)
            {
                String uri = atts.getURI(i);
                if(!encodeAttribute(atts.getURI(i), atts.getQName(i), atts.getLocalName(i)))
                    continue;
                String value = atts.getValue(i);
                boolean addToTable = isAttributeValueLengthMatchesLimit(value.length());
                if(uri == "http://www.w3.org/2001/XMLSchema-instance" || uri.equals("http://www.w3.org/2001/XMLSchema-instance"))
                    value = convertQName(value);
                encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, false);
            }

        }
        _b = 240;
        _terminate = true;
    }

    private String convertQName(String qName)
    {
        int i = qName.indexOf(':');
        String prefix = "";
        String localName = qName;
        if(i != -1)
        {
            prefix = qName.substring(0, i);
            localName = qName.substring(i + 1);
        }
        String p = (String)_prefixToPrefixMapping.get(prefix);
        if(p != null)
        {
            if(p.length() == 0)
                return localName;
            else
                return (new StringBuilder()).append(p).append(":").append(localName).toString();
        } else
        {
            return qName;
        }
    }

    protected final boolean encodeAttribute(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.attributeName.obtainEntry(localName);
        if(entry._valueIndex > 0)
        {
            if(encodeAttributeMapEntry(entry, namespaceURI))
                return true;
            if(_v.attributeName.isQNameFromReadOnlyMap(entry._value[0]))
            {
                entry = _v.attributeName.obtainDynamicEntry(localName);
                if(entry._valueIndex > 0 && encodeAttributeMapEntry(entry, namespaceURI))
                    return true;
            }
        }
        return encodeLiteralAttributeQualifiedNameOnSecondBit(namespaceURI, getPrefix(namespaceURI), localName, entry);
    }

    protected boolean encodeAttributeMapEntry(com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry, String namespaceURI)
        throws IOException
    {
        QualifiedName names[] = entry._value;
        for(int i = 0; i < entry._valueIndex; i++)
            if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
            {
                encodeNonZeroIntegerOnSecondBitFirstBitZero(names[i].index);
                return true;
            }

        return false;
    }

    protected final String getPrefix(String namespaceURI)
    {
        if(_lastCheckedNamespace == namespaceURI)
        {
            return _lastCheckedPrefix;
        } else
        {
            _lastCheckedNamespace = namespaceURI;
            return _lastCheckedPrefix = (String)_namespaceToPrefixMapping.get(namespaceURI);
        }
    }

    protected final void putPrefix(String namespaceURI, String prefix)
    {
        _namespaceToPrefixMapping.put(namespaceURI, prefix);
        _lastCheckedNamespace = namespaceURI;
        _lastCheckedPrefix = prefix;
    }

    protected Map _namespaceToPrefixMapping;
    protected Map _prefixToPrefixMapping;
    protected String _lastCheckedNamespace;
    protected String _lastCheckedPrefix;
    protected StringIntMap _declaredNamespaces;
}

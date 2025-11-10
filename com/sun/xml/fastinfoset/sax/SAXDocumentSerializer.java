// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXDocumentSerializer.java

package com.sun.xml.fastinfoset.sax;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap;
import com.sun.xml.fastinfoset.vocab.SerializerVocabulary;
import java.io.IOException;
import org.jvnet.fastinfoset.*;
import org.jvnet.fastinfoset.sax.EncodingAlgorithmAttributes;
import org.jvnet.fastinfoset.sax.FastInfosetWriter;
import org.xml.sax.*;

public class SAXDocumentSerializer extends Encoder
    implements FastInfosetWriter
{

    protected SAXDocumentSerializer(boolean v)
    {
        super(v);
        _elementHasNamespaces = false;
        _charactersAsCDATA = false;
    }

    public SAXDocumentSerializer()
    {
        _elementHasNamespaces = false;
        _charactersAsCDATA = false;
    }

    public void reset()
    {
        super.reset();
        _elementHasNamespaces = false;
        _charactersAsCDATA = false;
    }

    public final void startDocument()
        throws SAXException
    {
        try
        {
            reset();
            encodeHeader(false);
            encodeInitialVocabulary();
        }
        catch(IOException e)
        {
            throw new SAXException("startDocument", e);
        }
    }

    public final void endDocument()
        throws SAXException
    {
        try
        {
            encodeDocumentTermination();
        }
        catch(IOException e)
        {
            throw new SAXException("endDocument", e);
        }
    }

    public void startPrefixMapping(String prefix, String uri)
        throws SAXException
    {
        try
        {
            if(!_elementHasNamespaces)
            {
                encodeTermination();
                mark();
                _elementHasNamespaces = true;
                write(56);
            }
            encodeNamespaceAttribute(prefix, uri);
        }
        catch(IOException e)
        {
            throw new SAXException("startElement", e);
        }
    }

    public final void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        int attributeCount = atts == null || atts.getLength() <= 0 ? 0 : countAttributes(atts);
        try
        {
            if(_elementHasNamespaces)
            {
                _elementHasNamespaces = false;
                if(attributeCount > 0)
                    _octetBuffer[_markIndex] |= 0x40;
                resetMark();
                write(240);
                _b = 0;
            } else
            {
                encodeTermination();
                _b = 0;
                if(attributeCount > 0)
                    _b |= 0x40;
            }
            encodeElement(namespaceURI, qName, localName);
            if(attributeCount > 0)
                encodeAttributes(atts);
        }
        catch(IOException e)
        {
            throw new SAXException("startElement", e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException("startElement", e);
        }
    }

    public final void endElement(String namespaceURI, String localName, String qName)
        throws SAXException
    {
        try
        {
            encodeElementTermination();
        }
        catch(IOException e)
        {
            throw new SAXException("endElement", e);
        }
    }

    public final void characters(char ch[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        if(getIgnoreWhiteSpaceTextContent() && isWhiteSpace(ch, start, length))
            return;
        try
        {
            encodeTermination();
            if(!_charactersAsCDATA)
                encodeCharacters(ch, start, length);
            else
                encodeCIIBuiltInAlgorithmDataAsCDATA(ch, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void ignorableWhitespace(char ch[], int start, int length)
        throws SAXException
    {
        if(getIgnoreWhiteSpaceTextContent())
        {
            return;
        } else
        {
            characters(ch, start, length);
            return;
        }
    }

    public final void processingInstruction(String target, String data)
        throws SAXException
    {
        try
        {
            if(getIgnoreProcesingInstructions())
                return;
        }
        catch(IOException e)
        {
            throw new SAXException("processingInstruction", e);
        }
        if(target.length() == 0)
            throw new SAXException(CommonResourceBundle.getInstance().getString("message.processingInstructionTargetIsEmpty"));
        encodeTermination();
        encodeProcessingInstruction(target, data);
    }

    public final void setDocumentLocator(Locator locator1)
    {
    }

    public final void skippedEntity(String s)
        throws SAXException
    {
    }

    public final void comment(char ch[], int start, int length)
        throws SAXException
    {
        try
        {
            if(getIgnoreComments())
                return;
        }
        catch(IOException e)
        {
            throw new SAXException("startElement", e);
        }
        encodeTermination();
        encodeComment(ch, start, length);
    }

    public final void startCDATA()
        throws SAXException
    {
        _charactersAsCDATA = true;
    }

    public final void endCDATA()
        throws SAXException
    {
        _charactersAsCDATA = false;
    }

    public final void startDTD(String name, String publicId, String systemId)
        throws SAXException
    {
        if(getIgnoreDTD())
            return;
        try
        {
            encodeTermination();
            encodeDocumentTypeDeclaration(publicId, systemId);
            encodeElementTermination();
        }
        catch(IOException e)
        {
            throw new SAXException("startDTD", e);
        }
    }

    public final void endDTD()
        throws SAXException
    {
    }

    public final void startEntity(String s)
        throws SAXException
    {
    }

    public final void endEntity(String s)
        throws SAXException
    {
    }

    public final void octets(String URI, int id, byte b[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeNonIdentifyingStringOnThirdBit(URI, id, b, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void object(String URI, int id, Object data)
        throws SAXException
    {
        try
        {
            encodeTermination();
            encodeNonIdentifyingStringOnThirdBit(URI, id, data);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void bytes(byte b[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIOctetAlgorithmData(1, b, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
    }

    public final void shorts(short s[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(2, s, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void ints(int i[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(3, i, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void longs(long l[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(4, l, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void booleans(boolean b[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(5, b, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void floats(float f[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(6, f, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public final void doubles(double d[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(7, d, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public void uuids(long msblsb[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            encodeCIIBuiltInAlgorithmData(8, msblsb, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public void numericCharacters(char ch[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
            encodeNumericFourBitCharacters(ch, start, length, addToTable);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public void dateTimeCharacters(char ch[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
            encodeDateTimeFourBitCharacters(ch, start, length, addToTable);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public void alphabetCharacters(String alphabet, char ch[], int start, int length)
        throws SAXException
    {
        if(length <= 0)
            return;
        try
        {
            encodeTermination();
            boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
            encodeAlphabetCharacters(alphabet, ch, start, length, addToTable);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    public void characters(char ch[], int start, int length, boolean index)
        throws SAXException
    {
        if(length <= 0)
            return;
        if(getIgnoreWhiteSpaceTextContent() && isWhiteSpace(ch, start, length))
            return;
        try
        {
            encodeTermination();
            if(!_charactersAsCDATA)
                encodeNonIdentifyingStringOnThirdBit(ch, start, length, _v.characterContentChunk, index, true);
            else
                encodeCIIBuiltInAlgorithmDataAsCDATA(ch, start, length);
        }
        catch(IOException e)
        {
            throw new SAXException(e);
        }
        catch(FastInfosetException e)
        {
            throw new SAXException(e);
        }
    }

    protected final int countAttributes(Attributes atts)
    {
        int count = 0;
        for(int i = 0; i < atts.getLength(); i++)
        {
            String uri = atts.getURI(i);
            if(uri != "http://www.w3.org/2000/xmlns/" && !uri.equals("http://www.w3.org/2000/xmlns/"))
                count++;
        }

        return count;
    }

    protected void encodeAttributes(Attributes atts)
        throws IOException, FastInfosetException
    {
        if(atts instanceof EncodingAlgorithmAttributes)
        {
            EncodingAlgorithmAttributes eAtts = (EncodingAlgorithmAttributes)atts;
            for(int i = 0; i < eAtts.getLength(); i++)
                if(encodeAttribute(atts.getURI(i), atts.getQName(i), atts.getLocalName(i)))
                {
                    Object data = eAtts.getAlgorithmData(i);
                    if(data == null)
                    {
                        String value = eAtts.getValue(i);
                        boolean addToTable = isAttributeValueLengthMatchesLimit(value.length());
                        boolean mustBeAddedToTable = eAtts.getToIndex(i);
                        String alphabet = eAtts.getAlpababet(i);
                        if(alphabet == null)
                            encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, mustBeAddedToTable);
                        else
                        if(alphabet == "0123456789-:TZ ")
                            encodeDateTimeNonIdentifyingStringOnFirstBit(value, addToTable, mustBeAddedToTable);
                        else
                        if(alphabet == "0123456789-+.E ")
                            encodeNumericNonIdentifyingStringOnFirstBit(value, addToTable, mustBeAddedToTable);
                        else
                            encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, mustBeAddedToTable);
                    } else
                    {
                        encodeNonIdentifyingStringOnFirstBit(eAtts.getAlgorithmURI(i), eAtts.getAlgorithmIndex(i), data);
                    }
                }

        } else
        {
            for(int i = 0; i < atts.getLength(); i++)
                if(encodeAttribute(atts.getURI(i), atts.getQName(i), atts.getLocalName(i)))
                {
                    String value = atts.getValue(i);
                    boolean addToTable = isAttributeValueLengthMatchesLimit(value.length());
                    encodeNonIdentifyingStringOnFirstBit(value, _v.attributeValue, addToTable, false);
                }

        }
        _b = 240;
        _terminate = true;
    }

    protected void encodeElement(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.elementName.obtainEntry(qName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
            {
                QualifiedName n = names[i];
                if(namespaceURI == n.namespaceName || namespaceURI.equals(n.namespaceName))
                {
                    encodeNonZeroIntegerOnThirdBit(names[i].index);
                    return;
                }
            }

        }
        encodeLiteralElementQualifiedNameOnThirdBit(namespaceURI, getPrefixFromQualifiedName(qName), localName, entry);
    }

    protected boolean encodeAttribute(String namespaceURI, String qName, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.attributeName.obtainEntry(qName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if(namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName))
                {
                    encodeNonZeroIntegerOnSecondBitFirstBitZero(names[i].index);
                    return true;
                }

        }
        return encodeLiteralAttributeQualifiedNameOnSecondBit(namespaceURI, getPrefixFromQualifiedName(qName), localName, entry);
    }

    protected boolean _elementHasNamespaces;
    protected boolean _charactersAsCDATA;
}

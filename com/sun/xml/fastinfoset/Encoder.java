// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Encoder.java

package com.sun.xml.fastinfoset;

import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithm;
import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithmFactory;
import com.sun.xml.fastinfoset.org.apache.xerces.util.XMLChar;
import com.sun.xml.fastinfoset.util.CharArrayIntMap;
import com.sun.xml.fastinfoset.util.KeyIntMap;
import com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap;
import com.sun.xml.fastinfoset.util.StringIntMap;
import com.sun.xml.fastinfoset.vocab.SerializerVocabulary;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import org.jvnet.fastinfoset.*;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package com.sun.xml.fastinfoset:
//            EncodingConstants, QualifiedName, CommonResourceBundle

public abstract class Encoder extends DefaultHandler
    implements FastInfosetSerializer
{
    private class EncodingBufferOutputStream extends OutputStream
    {

        public void write(int b)
            throws IOException
        {
            if(_encodingBufferIndex < _encodingBuffer.length)
            {
                _encodingBuffer[_encodingBufferIndex++] = (byte)b;
            } else
            {
                byte newbuf[] = new byte[Math.max(_encodingBuffer.length << 1, _encodingBufferIndex)];
                System.arraycopy(_encodingBuffer, 0, newbuf, 0, _encodingBufferIndex);
                _encodingBuffer = newbuf;
                _encodingBuffer[_encodingBufferIndex++] = (byte)b;
            }
        }

        public void write(byte b[], int off, int len)
            throws IOException
        {
            if(off < 0 || off > b.length || len < 0 || off + len > b.length || off + len < 0)
                throw new IndexOutOfBoundsException();
            if(len == 0)
                return;
            int newoffset = _encodingBufferIndex + len;
            if(newoffset > _encodingBuffer.length)
            {
                byte newbuf[] = new byte[Math.max(_encodingBuffer.length << 1, newoffset)];
                System.arraycopy(_encodingBuffer, 0, newbuf, 0, _encodingBufferIndex);
                _encodingBuffer = newbuf;
            }
            System.arraycopy(b, off, _encodingBuffer, _encodingBufferIndex, len);
            _encodingBufferIndex = newoffset;
        }

        public int getLength()
        {
            return _encodingBufferIndex;
        }

        public void reset()
        {
            _encodingBufferIndex = 0;
        }

        final Encoder this$0;

        private EncodingBufferOutputStream()
        {
            this$0 = Encoder.this;
            super();
        }

    }


    private static String getDefaultEncodingScheme()
    {
        String p = System.getProperty("com.sun.xml.fastinfoset.serializer.character-encoding-scheme", "UTF-8");
        if(p.equals("UTF-16BE"))
            return "UTF-16BE";
        else
            return "UTF-8";
    }

    private static int maxCharacter(String alphabet)
    {
        int c = 0;
        for(int i = 0; i < alphabet.length(); i++)
            if(c < alphabet.charAt(i))
                c = alphabet.charAt(i);

        return c;
    }

    protected Encoder()
    {
        _encodingStringsAsUtf8 = true;
        _registeredEncodingAlgorithms = new HashMap();
        _terminate = false;
        _charBuffer = new char[512];
        _octetBuffer = new byte[1024];
        _markIndex = -1;
        minAttributeValueSize = 0;
        maxAttributeValueSize = 32;
        attributeValueMapTotalCharactersConstraint = 0x3fffffff;
        minCharacterContentChunkSize = 0;
        maxCharacterContentChunkSize = 32;
        characterContentChunkMapTotalCharactersConstraint = 0x3fffffff;
        _encodingBufferOutputStream = new EncodingBufferOutputStream();
        _encodingBuffer = new byte[512];
        setCharacterEncodingScheme(_characterEncodingSchemeSystemDefault);
    }

    protected Encoder(boolean useLocalNameAsKeyForQualifiedNameLookup)
    {
        _encodingStringsAsUtf8 = true;
        _registeredEncodingAlgorithms = new HashMap();
        _terminate = false;
        _charBuffer = new char[512];
        _octetBuffer = new byte[1024];
        _markIndex = -1;
        minAttributeValueSize = 0;
        maxAttributeValueSize = 32;
        attributeValueMapTotalCharactersConstraint = 0x3fffffff;
        minCharacterContentChunkSize = 0;
        maxCharacterContentChunkSize = 32;
        characterContentChunkMapTotalCharactersConstraint = 0x3fffffff;
        _encodingBufferOutputStream = new EncodingBufferOutputStream();
        _encodingBuffer = new byte[512];
        setCharacterEncodingScheme(_characterEncodingSchemeSystemDefault);
        _useLocalNameAsKeyForQualifiedNameLookup = useLocalNameAsKeyForQualifiedNameLookup;
    }

    public final void setIgnoreDTD(boolean ignoreDTD)
    {
        _ignoreDTD = ignoreDTD;
    }

    public final boolean getIgnoreDTD()
    {
        return _ignoreDTD;
    }

    public final void setIgnoreComments(boolean ignoreComments)
    {
        _ignoreComments = ignoreComments;
    }

    public final boolean getIgnoreComments()
    {
        return _ignoreComments;
    }

    public final void setIgnoreProcesingInstructions(boolean ignoreProcesingInstructions)
    {
        _ignoreProcessingInstructions = ignoreProcesingInstructions;
    }

    public final boolean getIgnoreProcesingInstructions()
    {
        return _ignoreProcessingInstructions;
    }

    public final void setIgnoreWhiteSpaceTextContent(boolean ignoreWhiteSpaceTextContent)
    {
        _ignoreWhiteSpaceTextContent = ignoreWhiteSpaceTextContent;
    }

    public final boolean getIgnoreWhiteSpaceTextContent()
    {
        return _ignoreWhiteSpaceTextContent;
    }

    public void setCharacterEncodingScheme(String characterEncodingScheme)
    {
        if(characterEncodingScheme.equals("UTF-16BE"))
        {
            _encodingStringsAsUtf8 = false;
            _nonIdentifyingStringOnThirdBitCES = 132;
            _nonIdentifyingStringOnFirstBitCES = 16;
        } else
        {
            _encodingStringsAsUtf8 = true;
            _nonIdentifyingStringOnThirdBitCES = 128;
            _nonIdentifyingStringOnFirstBitCES = 0;
        }
    }

    public String getCharacterEncodingScheme()
    {
        return _encodingStringsAsUtf8 ? "UTF-8" : "UTF-16BE";
    }

    public void setRegisteredEncodingAlgorithms(Map algorithms)
    {
        _registeredEncodingAlgorithms = algorithms;
        if(_registeredEncodingAlgorithms == null)
            _registeredEncodingAlgorithms = new HashMap();
    }

    public Map getRegisteredEncodingAlgorithms()
    {
        return _registeredEncodingAlgorithms;
    }

    public int getMinCharacterContentChunkSize()
    {
        return minCharacterContentChunkSize;
    }

    public void setMinCharacterContentChunkSize(int size)
    {
        if(size < 0)
            size = 0;
        minCharacterContentChunkSize = size;
    }

    public int getMaxCharacterContentChunkSize()
    {
        return maxCharacterContentChunkSize;
    }

    public void setMaxCharacterContentChunkSize(int size)
    {
        if(size < 0)
            size = 0;
        maxCharacterContentChunkSize = size;
    }

    public int getCharacterContentChunkMapMemoryLimit()
    {
        return characterContentChunkMapTotalCharactersConstraint * 2;
    }

    public void setCharacterContentChunkMapMemoryLimit(int size)
    {
        if(size < 0)
            size = 0;
        characterContentChunkMapTotalCharactersConstraint = size / 2;
    }

    public boolean isCharacterContentChunkLengthMatchesLimit(int length)
    {
        return length >= minCharacterContentChunkSize && length < maxCharacterContentChunkSize;
    }

    public boolean canAddCharacterContentToTable(int length, CharArrayIntMap map)
    {
        return map.getTotalCharacterCount() + length < characterContentChunkMapTotalCharactersConstraint;
    }

    public int getMinAttributeValueSize()
    {
        return minAttributeValueSize;
    }

    public void setMinAttributeValueSize(int size)
    {
        if(size < 0)
            size = 0;
        minAttributeValueSize = size;
    }

    public int getMaxAttributeValueSize()
    {
        return maxAttributeValueSize;
    }

    public void setMaxAttributeValueSize(int size)
    {
        if(size < 0)
            size = 0;
        maxAttributeValueSize = size;
    }

    public void setAttributeValueMapMemoryLimit(int size)
    {
        if(size < 0)
            size = 0;
        attributeValueMapTotalCharactersConstraint = size / 2;
    }

    public int getAttributeValueMapMemoryLimit()
    {
        return attributeValueMapTotalCharactersConstraint * 2;
    }

    public boolean isAttributeValueLengthMatchesLimit(int length)
    {
        return length >= minAttributeValueSize && length < maxAttributeValueSize;
    }

    public boolean canAddAttributeToTable(int length)
    {
        return _v.attributeValue.getTotalCharacterCount() + length < attributeValueMapTotalCharactersConstraint;
    }

    public void setExternalVocabulary(ExternalVocabulary v)
    {
        _v = new SerializerVocabulary();
        SerializerVocabulary ev = new SerializerVocabulary(v.vocabulary, _useLocalNameAsKeyForQualifiedNameLookup);
        _v.setExternalVocabulary(v.URI, ev, false);
        _vIsInternal = true;
    }

    public void setVocabularyApplicationData(VocabularyApplicationData data)
    {
        _vData = data;
    }

    public VocabularyApplicationData getVocabularyApplicationData()
    {
        return _vData;
    }

    public void reset()
    {
        _terminate = false;
    }

    public void setOutputStream(OutputStream s)
    {
        _octetBufferIndex = 0;
        _markIndex = -1;
        _s = s;
    }

    public void setVocabulary(SerializerVocabulary vocabulary)
    {
        _v = vocabulary;
        _vIsInternal = false;
    }

    protected final void encodeHeader(boolean encodeXmlDecl)
        throws IOException
    {
        if(encodeXmlDecl)
            _s.write(EncodingConstants.XML_DECLARATION_VALUES[0]);
        _s.write(EncodingConstants.BINARY_HEADER);
    }

    protected final void encodeInitialVocabulary()
        throws IOException
    {
        if(_v == null)
        {
            _v = new SerializerVocabulary();
            _vIsInternal = true;
        } else
        if(_vIsInternal)
        {
            _v.clear();
            if(_vData != null)
                _vData.clear();
        }
        if(!_v.hasInitialVocabulary() && !_v.hasExternalVocabulary())
            write(0);
        else
        if(_v.hasInitialVocabulary())
        {
            _b = 32;
            write(_b);
            SerializerVocabulary initialVocabulary = _v.getReadOnlyVocabulary();
            if(initialVocabulary.hasExternalVocabulary())
            {
                _b = 16;
                write(_b);
                write(0);
            }
            if(initialVocabulary.hasExternalVocabulary())
                encodeNonEmptyOctetStringOnSecondBit(_v.getExternalVocabularyURI());
        } else
        if(_v.hasExternalVocabulary())
        {
            _b = 32;
            write(_b);
            _b = 16;
            write(_b);
            write(0);
            encodeNonEmptyOctetStringOnSecondBit(_v.getExternalVocabularyURI());
        }
    }

    protected final void encodeDocumentTermination()
        throws IOException
    {
        encodeElementTermination();
        encodeTermination();
        _flush();
        _s.flush();
    }

    protected final void encodeElementTermination()
        throws IOException
    {
        _terminate = true;
        switch(_b)
        {
        case 240: 
            _b = 255;
            break;

        case 255: 
            write(255);
            // fall through

        default:
            _b = 240;
            break;
        }
    }

    protected final void encodeTermination()
        throws IOException
    {
        if(_terminate)
        {
            write(_b);
            _b = 0;
            _terminate = false;
        }
    }

    protected final void encodeNamespaceAttribute(String prefix, String uri)
        throws IOException
    {
        _b = 204;
        if(prefix.length() > 0)
            _b |= 2;
        if(uri.length() > 0)
            _b |= 1;
        write(_b);
        if(prefix.length() > 0)
            encodeIdentifyingNonEmptyStringOnFirstBit(prefix, _v.prefix);
        if(uri.length() > 0)
            encodeIdentifyingNonEmptyStringOnFirstBit(uri, _v.namespaceName);
    }

    protected final void encodeCharacters(char ch[], int offset, int length)
        throws IOException
    {
        boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
        encodeNonIdentifyingStringOnThirdBit(ch, offset, length, _v.characterContentChunk, addToTable, true);
    }

    protected final void encodeCharactersNoClone(char ch[], int offset, int length)
        throws IOException
    {
        boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
        encodeNonIdentifyingStringOnThirdBit(ch, offset, length, _v.characterContentChunk, addToTable, false);
    }

    protected final void encodeNumericFourBitCharacters(char ch[], int offset, int length, boolean addToTable)
        throws FastInfosetException, IOException
    {
        encodeFourBitCharacters(0, NUMERIC_CHARACTERS_TABLE, ch, offset, length, addToTable);
    }

    protected final void encodeDateTimeFourBitCharacters(char ch[], int offset, int length, boolean addToTable)
        throws FastInfosetException, IOException
    {
        encodeFourBitCharacters(1, DATE_TIME_CHARACTERS_TABLE, ch, offset, length, addToTable);
    }

    protected final void encodeFourBitCharacters(int id, int table[], char ch[], int offset, int length, boolean addToTable)
        throws FastInfosetException, IOException
    {
        if(addToTable)
        {
            boolean canAddCharacterContentToTable = canAddCharacterContentToTable(length, _v.characterContentChunk);
            int index = canAddCharacterContentToTable ? _v.characterContentChunk.obtainIndex(ch, offset, length, true) : _v.characterContentChunk.get(ch, offset, length);
            if(index != -1)
            {
                _b = 160;
                encodeNonZeroIntegerOnFourthBit(index);
                return;
            }
            if(canAddCharacterContentToTable)
                _b = 152;
            else
                _b = 136;
        } else
        {
            _b = 136;
        }
        write(_b);
        _b = id << 2;
        encodeNonEmptyFourBitCharacterStringOnSeventhBit(table, ch, offset, length);
    }

    protected final void encodeAlphabetCharacters(String alphabet, char ch[], int offset, int length, boolean addToTable)
        throws FastInfosetException, IOException
    {
        if(addToTable)
        {
            boolean canAddCharacterContentToTable = canAddCharacterContentToTable(length, _v.characterContentChunk);
            int index = canAddCharacterContentToTable ? _v.characterContentChunk.obtainIndex(ch, offset, length, true) : _v.characterContentChunk.get(ch, offset, length);
            if(index != -1)
            {
                _b = 160;
                encodeNonZeroIntegerOnFourthBit(index);
                return;
            }
            if(canAddCharacterContentToTable)
                _b = 152;
            else
                _b = 136;
        } else
        {
            _b = 136;
        }
        int id = _v.restrictedAlphabet.get(alphabet);
        if(id == -1)
        {
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.restrictedAlphabetNotPresent"));
        } else
        {
            id += 32;
            _b |= (id & 0xc0) >> 6;
            write(_b);
            _b = (id & 0x3f) << 2;
            encodeNonEmptyNBitCharacterStringOnSeventhBit(alphabet, ch, offset, length);
            return;
        }
    }

    protected final void encodeProcessingInstruction(String target, String data)
        throws IOException
    {
        write(225);
        encodeIdentifyingNonEmptyStringOnFirstBit(target, _v.otherNCName);
        boolean addToTable = isCharacterContentChunkLengthMatchesLimit(data.length());
        encodeNonIdentifyingStringOnFirstBit(data, _v.otherString, addToTable);
    }

    protected final void encodeDocumentTypeDeclaration(String systemId, String publicId)
        throws IOException
    {
        _b = 196;
        if(systemId != null && systemId.length() > 0)
            _b |= 2;
        if(publicId != null && publicId.length() > 0)
            _b |= 1;
        write(_b);
        if(systemId != null && systemId.length() > 0)
            encodeIdentifyingNonEmptyStringOnFirstBit(systemId, _v.otherURI);
        if(publicId != null && publicId.length() > 0)
            encodeIdentifyingNonEmptyStringOnFirstBit(publicId, _v.otherURI);
    }

    protected final void encodeComment(char ch[], int offset, int length)
        throws IOException
    {
        write(226);
        boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
        encodeNonIdentifyingStringOnFirstBit(ch, offset, length, _v.otherString, addToTable, true);
    }

    protected final void encodeCommentNoClone(char ch[], int offset, int length)
        throws IOException
    {
        write(226);
        boolean addToTable = isCharacterContentChunkLengthMatchesLimit(length);
        encodeNonIdentifyingStringOnFirstBit(ch, offset, length, _v.otherString, addToTable, false);
    }

    protected final void encodeElementQualifiedNameOnThirdBit(String namespaceURI, String prefix, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.elementName.obtainEntry(localName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if((prefix == names[i].prefix || prefix.equals(names[i].prefix)) && (namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName)))
                {
                    encodeNonZeroIntegerOnThirdBit(names[i].index);
                    return;
                }

        }
        encodeLiteralElementQualifiedNameOnThirdBit(namespaceURI, prefix, localName, entry);
    }

    protected final void encodeLiteralElementQualifiedNameOnThirdBit(String namespaceURI, String prefix, String localName, com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry)
        throws IOException
    {
        QualifiedName name = new QualifiedName(prefix, namespaceURI, localName, "", _v.elementName.getNextIndex());
        entry.addQualifiedName(name);
        int namespaceURIIndex = -1;
        int prefixIndex = -1;
        if(namespaceURI.length() > 0)
        {
            namespaceURIIndex = _v.namespaceName.get(namespaceURI);
            if(namespaceURIIndex == -1)
                throw new IOException(CommonResourceBundle.getInstance().getString("message.namespaceURINotIndexed", new Object[] {
                    namespaceURI
                }));
            if(prefix.length() > 0)
            {
                prefixIndex = _v.prefix.get(prefix);
                if(prefixIndex == -1)
                    throw new IOException(CommonResourceBundle.getInstance().getString("message.prefixNotIndexed", new Object[] {
                        prefix
                    }));
            }
        }
        int localNameIndex = _v.localName.obtainIndex(localName);
        _b |= 0x3c;
        if(namespaceURIIndex >= 0)
        {
            _b |= 1;
            if(prefixIndex >= 0)
                _b |= 2;
        }
        write(_b);
        if(namespaceURIIndex >= 0)
        {
            if(prefixIndex >= 0)
                encodeNonZeroIntegerOnSecondBitFirstBitOne(prefixIndex);
            encodeNonZeroIntegerOnSecondBitFirstBitOne(namespaceURIIndex);
        }
        if(localNameIndex >= 0)
            encodeNonZeroIntegerOnSecondBitFirstBitOne(localNameIndex);
        else
            encodeNonEmptyOctetStringOnSecondBit(localName);
    }

    protected final void encodeAttributeQualifiedNameOnSecondBit(String namespaceURI, String prefix, String localName)
        throws IOException
    {
        com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry = _v.attributeName.obtainEntry(localName);
        if(entry._valueIndex > 0)
        {
            QualifiedName names[] = entry._value;
            for(int i = 0; i < entry._valueIndex; i++)
                if((prefix == names[i].prefix || prefix.equals(names[i].prefix)) && (namespaceURI == names[i].namespaceName || namespaceURI.equals(names[i].namespaceName)))
                {
                    encodeNonZeroIntegerOnSecondBitFirstBitZero(names[i].index);
                    return;
                }

        }
        encodeLiteralAttributeQualifiedNameOnSecondBit(namespaceURI, prefix, localName, entry);
    }

    protected final boolean encodeLiteralAttributeQualifiedNameOnSecondBit(String namespaceURI, String prefix, String localName, com.sun.xml.fastinfoset.util.LocalNameQualifiedNamesMap.Entry entry)
        throws IOException
    {
        int namespaceURIIndex = -1;
        int prefixIndex = -1;
        if(namespaceURI.length() > 0)
        {
            namespaceURIIndex = _v.namespaceName.get(namespaceURI);
            if(namespaceURIIndex == -1)
                if(namespaceURI == "http://www.w3.org/2000/xmlns/" || namespaceURI.equals("http://www.w3.org/2000/xmlns/"))
                    return false;
                else
                    throw new IOException(CommonResourceBundle.getInstance().getString("message.namespaceURINotIndexed", new Object[] {
                        namespaceURI
                    }));
            if(prefix.length() > 0)
            {
                prefixIndex = _v.prefix.get(prefix);
                if(prefixIndex == -1)
                    throw new IOException(CommonResourceBundle.getInstance().getString("message.prefixNotIndexed", new Object[] {
                        prefix
                    }));
            }
        }
        int localNameIndex = _v.localName.obtainIndex(localName);
        QualifiedName name = new QualifiedName(prefix, namespaceURI, localName, "", _v.attributeName.getNextIndex());
        entry.addQualifiedName(name);
        _b = 120;
        if(namespaceURI.length() > 0)
        {
            _b |= 1;
            if(prefix.length() > 0)
                _b |= 2;
        }
        write(_b);
        if(namespaceURIIndex >= 0)
        {
            if(prefixIndex >= 0)
                encodeNonZeroIntegerOnSecondBitFirstBitOne(prefixIndex);
            encodeNonZeroIntegerOnSecondBitFirstBitOne(namespaceURIIndex);
        } else
        if(namespaceURI != "")
        {
            encodeNonEmptyOctetStringOnSecondBit("xml");
            encodeNonEmptyOctetStringOnSecondBit("http://www.w3.org/XML/1998/namespace");
        }
        if(localNameIndex >= 0)
            encodeNonZeroIntegerOnSecondBitFirstBitOne(localNameIndex);
        else
            encodeNonEmptyOctetStringOnSecondBit(localName);
        return true;
    }

    protected final void encodeNonIdentifyingStringOnFirstBit(String s, StringIntMap map, boolean addToTable, boolean mustBeAddedToTable)
        throws IOException
    {
        if(s == null || s.length() == 0)
            write(255);
        else
        if(addToTable || mustBeAddedToTable)
        {
            boolean canAddAttributeToTable = mustBeAddedToTable || canAddAttributeToTable(s.length());
            int index = canAddAttributeToTable ? map.obtainIndex(s) : map.get(s);
            if(index != -1)
                encodeNonZeroIntegerOnSecondBitFirstBitOne(index);
            else
            if(canAddAttributeToTable)
            {
                _b = 0x40 | _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(s);
            } else
            {
                _b = _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(s);
            }
        } else
        {
            _b = _nonIdentifyingStringOnFirstBitCES;
            encodeNonEmptyCharacterStringOnFifthBit(s);
        }
    }

    protected final void encodeNonIdentifyingStringOnFirstBit(String s, CharArrayIntMap map, boolean addToTable)
        throws IOException
    {
        if(s == null || s.length() == 0)
            write(255);
        else
        if(addToTable)
        {
            char ch[] = s.toCharArray();
            int length = s.length();
            boolean canAddCharacterContentToTable = canAddCharacterContentToTable(length, map);
            int index = canAddCharacterContentToTable ? map.obtainIndex(ch, 0, length, false) : map.get(ch, 0, length);
            if(index != -1)
                encodeNonZeroIntegerOnSecondBitFirstBitOne(index);
            else
            if(canAddCharacterContentToTable)
            {
                _b = 0x40 | _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(ch, 0, length);
            } else
            {
                _b = _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(s);
            }
        } else
        {
            _b = _nonIdentifyingStringOnFirstBitCES;
            encodeNonEmptyCharacterStringOnFifthBit(s);
        }
    }

    protected final void encodeNonIdentifyingStringOnFirstBit(char ch[], int offset, int length, CharArrayIntMap map, boolean addToTable, boolean clone)
        throws IOException
    {
        if(length == 0)
            write(255);
        else
        if(addToTable)
        {
            boolean canAddCharacterContentToTable = canAddCharacterContentToTable(length, map);
            int index = canAddCharacterContentToTable ? map.obtainIndex(ch, offset, length, clone) : map.get(ch, offset, length);
            if(index != -1)
                encodeNonZeroIntegerOnSecondBitFirstBitOne(index);
            else
            if(canAddCharacterContentToTable)
            {
                _b = 0x40 | _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(ch, offset, length);
            } else
            {
                _b = _nonIdentifyingStringOnFirstBitCES;
                encodeNonEmptyCharacterStringOnFifthBit(ch, offset, length);
            }
        } else
        {
            _b = _nonIdentifyingStringOnFirstBitCES;
            encodeNonEmptyCharacterStringOnFifthBit(ch, offset, length);
        }
    }

    protected final void encodeNumericNonIdentifyingStringOnFirstBit(String s, boolean addToTable, boolean mustBeAddedToTable)
        throws IOException, FastInfosetException
    {
        encodeNonIdentifyingStringOnFirstBit(0, NUMERIC_CHARACTERS_TABLE, s, addToTable, mustBeAddedToTable);
    }

    protected final void encodeDateTimeNonIdentifyingStringOnFirstBit(String s, boolean addToTable, boolean mustBeAddedToTable)
        throws IOException, FastInfosetException
    {
        encodeNonIdentifyingStringOnFirstBit(1, DATE_TIME_CHARACTERS_TABLE, s, addToTable, mustBeAddedToTable);
    }

    protected final void encodeNonIdentifyingStringOnFirstBit(int id, int table[], String s, boolean addToTable, boolean mustBeAddedToTable)
        throws IOException, FastInfosetException
    {
        if(s == null || s.length() == 0)
        {
            write(255);
            return;
        }
        if(addToTable || mustBeAddedToTable)
        {
            boolean canAddAttributeToTable = mustBeAddedToTable || canAddAttributeToTable(s.length());
            int index = canAddAttributeToTable ? _v.attributeValue.obtainIndex(s) : _v.attributeValue.get(s);
            if(index != -1)
            {
                encodeNonZeroIntegerOnSecondBitFirstBitOne(index);
                return;
            }
            if(canAddAttributeToTable)
                _b = 96;
            else
                _b = 32;
        } else
        {
            _b = 32;
        }
        write(_b | (id & 0xf0) >> 4);
        _b = (id & 0xf) << 4;
        int length = s.length();
        int octetPairLength = length / 2;
        int octetSingleLength = length % 2;
        encodeNonZeroOctetStringLengthOnFifthBit(octetPairLength + octetSingleLength);
        encodeNonEmptyFourBitCharacterString(table, s.toCharArray(), 0, octetPairLength, octetSingleLength);
    }

    protected final void encodeNonIdentifyingStringOnFirstBit(String URI, int id, Object data)
        throws FastInfosetException, IOException
    {
        if(URI != null)
        {
            id = _v.encodingAlgorithm.get(URI);
            if(id == -1)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.EncodingAlgorithmURI", new Object[] {
                    URI
                }));
            id += 32;
            EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
            if(ea != null)
                encodeAIIObjectAlgorithmData(id, data, ea);
            else
            if(data instanceof byte[])
            {
                byte d[] = (byte[])data;
                encodeAIIOctetAlgorithmData(id, d, 0, d.length);
            } else
            {
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.nullEncodingAlgorithmURI"));
            }
        } else
        if(id <= 9)
        {
            int length = 0;
            switch(id)
            {
            case 0: // '\0'
            case 1: // '\001'
                length = ((byte[])data).length;
                break;

            case 2: // '\002'
                length = ((short[])data).length;
                break;

            case 3: // '\003'
                length = ((int[])data).length;
                break;

            case 4: // '\004'
            case 8: // '\b'
                length = ((long[])data).length;
                break;

            case 5: // '\005'
                length = ((boolean[])data).length;
                break;

            case 6: // '\006'
                length = ((float[])data).length;
                break;

            case 7: // '\007'
                length = ((double[])data).length;
                break;

            case 9: // '\t'
                throw new UnsupportedOperationException(CommonResourceBundle.getInstance().getString("message.CDATA"));

            default:
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.UnsupportedBuiltInAlgorithm", new Object[] {
                    Integer.valueOf(id)
                }));
            }
            encodeAIIBuiltInAlgorithmData(id, data, 0, length);
        } else
        if(id >= 32)
        {
            if(data instanceof byte[])
            {
                byte d[] = (byte[])data;
                encodeAIIOctetAlgorithmData(id, d, 0, d.length);
            } else
            {
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.nullEncodingAlgorithmURI"));
            }
        } else
        {
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
        }
    }

    protected final void encodeAIIOctetAlgorithmData(int id, byte d[], int offset, int length)
        throws IOException
    {
        write(0x30 | (id & 0xf0) >> 4);
        _b = (id & 0xf) << 4;
        encodeNonZeroOctetStringLengthOnFifthBit(length);
        write(d, offset, length);
    }

    protected final void encodeAIIObjectAlgorithmData(int id, Object data, EncodingAlgorithm ea)
        throws FastInfosetException, IOException
    {
        write(0x30 | (id & 0xf0) >> 4);
        _b = (id & 0xf) << 4;
        _encodingBufferOutputStream.reset();
        ea.encodeToOutputStream(data, _encodingBufferOutputStream);
        encodeNonZeroOctetStringLengthOnFifthBit(_encodingBufferIndex);
        write(_encodingBuffer, _encodingBufferIndex);
    }

    protected final void encodeAIIBuiltInAlgorithmData(int id, Object data, int offset, int length)
        throws IOException
    {
        write(0x30 | (id & 0xf0) >> 4);
        _b = (id & 0xf) << 4;
        int octetLength = BuiltInEncodingAlgorithmFactory.getAlgorithm(id).getOctetLengthFromPrimitiveLength(length);
        encodeNonZeroOctetStringLengthOnFifthBit(octetLength);
        ensureSize(octetLength);
        BuiltInEncodingAlgorithmFactory.getAlgorithm(id).encodeToBytes(data, offset, length, _octetBuffer, _octetBufferIndex);
        _octetBufferIndex += octetLength;
    }

    protected final void encodeNonIdentifyingStringOnThirdBit(char ch[], int offset, int length, CharArrayIntMap map, boolean addToTable, boolean clone)
        throws IOException
    {
        if(addToTable)
        {
            boolean canAddCharacterContentToTable = canAddCharacterContentToTable(length, map);
            int index = canAddCharacterContentToTable ? map.obtainIndex(ch, offset, length, clone) : map.get(ch, offset, length);
            if(index != -1)
            {
                _b = 160;
                encodeNonZeroIntegerOnFourthBit(index);
            } else
            if(canAddCharacterContentToTable)
            {
                _b = 0x10 | _nonIdentifyingStringOnThirdBitCES;
                encodeNonEmptyCharacterStringOnSeventhBit(ch, offset, length);
            } else
            {
                _b = _nonIdentifyingStringOnThirdBitCES;
                encodeNonEmptyCharacterStringOnSeventhBit(ch, offset, length);
            }
        } else
        {
            _b = _nonIdentifyingStringOnThirdBitCES;
            encodeNonEmptyCharacterStringOnSeventhBit(ch, offset, length);
        }
    }

    protected final void encodeNonIdentifyingStringOnThirdBit(String URI, int id, Object data)
        throws FastInfosetException, IOException
    {
        if(URI != null)
        {
            id = _v.encodingAlgorithm.get(URI);
            if(id == -1)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.EncodingAlgorithmURI", new Object[] {
                    URI
                }));
            id += 32;
            EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
            if(ea != null)
                encodeCIIObjectAlgorithmData(id, data, ea);
            else
            if(data instanceof byte[])
            {
                byte d[] = (byte[])data;
                encodeCIIOctetAlgorithmData(id, d, 0, d.length);
            } else
            {
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.nullEncodingAlgorithmURI"));
            }
        } else
        if(id <= 9)
        {
            int length = 0;
            switch(id)
            {
            case 0: // '\0'
            case 1: // '\001'
                length = ((byte[])data).length;
                break;

            case 2: // '\002'
                length = ((short[])data).length;
                break;

            case 3: // '\003'
                length = ((int[])data).length;
                break;

            case 4: // '\004'
            case 8: // '\b'
                length = ((long[])data).length;
                break;

            case 5: // '\005'
                length = ((boolean[])data).length;
                break;

            case 6: // '\006'
                length = ((float[])data).length;
                break;

            case 7: // '\007'
                length = ((double[])data).length;
                break;

            case 9: // '\t'
                throw new UnsupportedOperationException(CommonResourceBundle.getInstance().getString("message.CDATA"));

            default:
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.UnsupportedBuiltInAlgorithm", new Object[] {
                    Integer.valueOf(id)
                }));
            }
            encodeCIIBuiltInAlgorithmData(id, data, 0, length);
        } else
        if(id >= 32)
        {
            if(data instanceof byte[])
            {
                byte d[] = (byte[])data;
                encodeCIIOctetAlgorithmData(id, d, 0, d.length);
            } else
            {
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.nullEncodingAlgorithmURI"));
            }
        } else
        {
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
        }
    }

    protected final void encodeNonIdentifyingStringOnThirdBit(String URI, int id, byte d[], int offset, int length)
        throws FastInfosetException, IOException
    {
        if(URI != null)
        {
            id = _v.encodingAlgorithm.get(URI);
            if(id == -1)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.EncodingAlgorithmURI", new Object[] {
                    URI
                }));
            id += 32;
        }
        encodeCIIOctetAlgorithmData(id, d, offset, length);
    }

    protected final void encodeCIIOctetAlgorithmData(int id, byte d[], int offset, int length)
        throws IOException
    {
        write(0x8c | (id & 0xc0) >> 6);
        _b = (id & 0x3f) << 2;
        encodeNonZeroOctetStringLengthOnSenventhBit(length);
        write(d, offset, length);
    }

    protected final void encodeCIIObjectAlgorithmData(int id, Object data, EncodingAlgorithm ea)
        throws FastInfosetException, IOException
    {
        write(0x8c | (id & 0xc0) >> 6);
        _b = (id & 0x3f) << 2;
        _encodingBufferOutputStream.reset();
        ea.encodeToOutputStream(data, _encodingBufferOutputStream);
        encodeNonZeroOctetStringLengthOnSenventhBit(_encodingBufferIndex);
        write(_encodingBuffer, _encodingBufferIndex);
    }

    protected final void encodeCIIBuiltInAlgorithmData(int id, Object data, int offset, int length)
        throws FastInfosetException, IOException
    {
        write(0x8c | (id & 0xc0) >> 6);
        _b = (id & 0x3f) << 2;
        int octetLength = BuiltInEncodingAlgorithmFactory.getAlgorithm(id).getOctetLengthFromPrimitiveLength(length);
        encodeNonZeroOctetStringLengthOnSenventhBit(octetLength);
        ensureSize(octetLength);
        BuiltInEncodingAlgorithmFactory.getAlgorithm(id).encodeToBytes(data, offset, length, _octetBuffer, _octetBufferIndex);
        _octetBufferIndex += octetLength;
    }

    protected final void encodeCIIBuiltInAlgorithmDataAsCDATA(char ch[], int offset, int length)
        throws FastInfosetException, IOException
    {
        write(140);
        _b = 36;
        length = encodeUTF8String(ch, offset, length);
        encodeNonZeroOctetStringLengthOnSenventhBit(length);
        write(_encodingBuffer, length);
    }

    protected final void encodeIdentifyingNonEmptyStringOnFirstBit(String s, StringIntMap map)
        throws IOException
    {
        int index = map.obtainIndex(s);
        if(index == -1)
            encodeNonEmptyOctetStringOnSecondBit(s);
        else
            encodeNonZeroIntegerOnSecondBitFirstBitOne(index);
    }

    protected final void encodeNonEmptyOctetStringOnSecondBit(String s)
        throws IOException
    {
        int length = encodeUTF8String(s);
        encodeNonZeroOctetStringLengthOnSecondBit(length);
        write(_encodingBuffer, length);
    }

    protected final void encodeNonZeroOctetStringLengthOnSecondBit(int length)
        throws IOException
    {
        if(length < 65)
            write(length - 1);
        else
        if(length < 321)
        {
            write(64);
            write(length - 65);
        } else
        {
            write(96);
            length -= 321;
            write(length >>> 24);
            write(length >> 16 & 0xff);
            write(length >> 8 & 0xff);
            write(length & 0xff);
        }
    }

    protected final void encodeNonEmptyCharacterStringOnFifthBit(String s)
        throws IOException
    {
        int length = _encodingStringsAsUtf8 ? encodeUTF8String(s) : encodeUtf16String(s);
        encodeNonZeroOctetStringLengthOnFifthBit(length);
        write(_encodingBuffer, length);
    }

    protected final void encodeNonEmptyCharacterStringOnFifthBit(char ch[], int offset, int length)
        throws IOException
    {
        length = _encodingStringsAsUtf8 ? encodeUTF8String(ch, offset, length) : encodeUtf16String(ch, offset, length);
        encodeNonZeroOctetStringLengthOnFifthBit(length);
        write(_encodingBuffer, length);
    }

    protected final void encodeNonZeroOctetStringLengthOnFifthBit(int length)
        throws IOException
    {
        if(length < 9)
            write(_b | length - 1);
        else
        if(length < 265)
        {
            write(_b | 8);
            write(length - 9);
        } else
        {
            write(_b | 0xc);
            length -= 265;
            write(length >>> 24);
            write(length >> 16 & 0xff);
            write(length >> 8 & 0xff);
            write(length & 0xff);
        }
    }

    protected final void encodeNonEmptyCharacterStringOnSeventhBit(char ch[], int offset, int length)
        throws IOException
    {
        length = _encodingStringsAsUtf8 ? encodeUTF8String(ch, offset, length) : encodeUtf16String(ch, offset, length);
        encodeNonZeroOctetStringLengthOnSenventhBit(length);
        write(_encodingBuffer, length);
    }

    protected final void encodeNonEmptyFourBitCharacterStringOnSeventhBit(int table[], char ch[], int offset, int length)
        throws FastInfosetException, IOException
    {
        int octetPairLength = length / 2;
        int octetSingleLength = length % 2;
        encodeNonZeroOctetStringLengthOnSenventhBit(octetPairLength + octetSingleLength);
        encodeNonEmptyFourBitCharacterString(table, ch, offset, octetPairLength, octetSingleLength);
    }

    protected final void encodeNonEmptyFourBitCharacterString(int table[], char ch[], int offset, int octetPairLength, int octetSingleLength)
        throws FastInfosetException, IOException
    {
        ensureSize(octetPairLength + octetSingleLength);
        int v = 0;
        for(int i = 0; i < octetPairLength; i++)
        {
            v = table[ch[offset++]] << 4 | table[ch[offset++]];
            if(v < 0)
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.characterOutofAlphabetRange"));
            _octetBuffer[_octetBufferIndex++] = (byte)v;
        }

        if(octetSingleLength == 1)
        {
            v = table[ch[offset]] << 4 | 0xf;
            if(v < 0)
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.characterOutofAlphabetRange"));
            _octetBuffer[_octetBufferIndex++] = (byte)v;
        }
    }

    protected final void encodeNonEmptyNBitCharacterStringOnSeventhBit(String alphabet, char ch[], int offset, int length)
        throws FastInfosetException, IOException
    {
        int bitsPerCharacter;
        for(bitsPerCharacter = 1; 1 << bitsPerCharacter <= alphabet.length(); bitsPerCharacter++);
        int bits = length * bitsPerCharacter;
        int octets = bits / 8;
        int bitsOfLastOctet = bits % 8;
        int totalOctets = octets + (bitsOfLastOctet <= 0 ? 0 : 1);
        encodeNonZeroOctetStringLengthOnSenventhBit(totalOctets);
        resetBits();
        ensureSize(totalOctets);
        int v = 0;
        for(int i = 0; i < length; i++)
        {
            char c = ch[offset + i];
            for(v = 0; v < alphabet.length() && c != alphabet.charAt(v); v++);
            if(v == alphabet.length())
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.characterOutofAlphabetRange"));
            writeBits(bitsPerCharacter, v);
        }

        if(bitsOfLastOctet > 0)
        {
            _b |= (1 << 8 - bitsOfLastOctet) - 1;
            write(_b);
        }
    }

    private final void resetBits()
    {
        _bitsLeftInOctet = 8;
        _b = 0;
    }

    private final void writeBits(int bits, int v)
        throws IOException
    {
        do
        {
            if(bits <= 0)
                break;
            int bit = (v & 1 << --bits) <= 0 ? 0 : 1;
            _b |= bit << --_bitsLeftInOctet;
            if(_bitsLeftInOctet == 0)
            {
                write(_b);
                _bitsLeftInOctet = 8;
                _b = 0;
            }
        } while(true);
    }

    protected final void encodeNonZeroOctetStringLengthOnSenventhBit(int length)
        throws IOException
    {
        if(length < 3)
            write(_b | length - 1);
        else
        if(length < 259)
        {
            write(_b | 2);
            write(length - 3);
        } else
        {
            write(_b | 3);
            length -= 259;
            write(length >>> 24);
            write(length >> 16 & 0xff);
            write(length >> 8 & 0xff);
            write(length & 0xff);
        }
    }

    protected final void encodeNonZeroIntegerOnSecondBitFirstBitOne(int i)
        throws IOException
    {
        if(i < 64)
            write(0x80 | i);
        else
        if(i < 8256)
        {
            i -= 64;
            _b = 0xc0 | i >> 8;
            write(_b);
            write(i & 0xff);
        } else
        if(i < 0x100000)
        {
            i -= 8256;
            _b = 0xe0 | i >> 16;
            write(_b);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        } else
        {
            throw new IOException(CommonResourceBundle.getInstance().getString("message.integerMaxSize", new Object[] {
                Integer.valueOf(0x100000)
            }));
        }
    }

    protected final void encodeNonZeroIntegerOnSecondBitFirstBitZero(int i)
        throws IOException
    {
        if(i < 64)
            write(i);
        else
        if(i < 8256)
        {
            i -= 64;
            _b = 0x40 | i >> 8;
            write(_b);
            write(i & 0xff);
        } else
        {
            i -= 8256;
            _b = 0x60 | i >> 16;
            write(_b);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        }
    }

    protected final void encodeNonZeroIntegerOnThirdBit(int i)
        throws IOException
    {
        if(i < 32)
            write(_b | i);
        else
        if(i < 2080)
        {
            i -= 32;
            _b |= 0x20 | i >> 8;
            write(_b);
            write(i & 0xff);
        } else
        if(i < 0x80820)
        {
            i -= 2080;
            _b |= 0x28 | i >> 16;
            write(_b);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        } else
        {
            i -= 0x80820;
            _b |= 0x30;
            write(_b);
            write(i >> 16);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        }
    }

    protected final void encodeNonZeroIntegerOnFourthBit(int i)
        throws IOException
    {
        if(i < 16)
            write(_b | i);
        else
        if(i < 1040)
        {
            i -= 16;
            _b |= 0x10 | i >> 8;
            write(_b);
            write(i & 0xff);
        } else
        if(i < 0x40410)
        {
            i -= 1040;
            _b |= 0x14 | i >> 16;
            write(_b);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        } else
        {
            i -= 0x40410;
            _b |= 0x18;
            write(_b);
            write(i >> 16);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        }
    }

    protected final void encodeNonEmptyUTF8StringAsOctetString(int b, String s, int constants[])
        throws IOException
    {
        char ch[] = s.toCharArray();
        encodeNonEmptyUTF8StringAsOctetString(b, ch, 0, ch.length, constants);
    }

    protected final void encodeNonEmptyUTF8StringAsOctetString(int b, char ch[], int offset, int length, int constants[])
        throws IOException
    {
        length = encodeUTF8String(ch, offset, length);
        encodeNonZeroOctetStringLength(b, length, constants);
        write(_encodingBuffer, length);
    }

    protected final void encodeNonZeroOctetStringLength(int b, int length, int constants[])
        throws IOException
    {
        if(length < constants[0])
            write(b | length - 1);
        else
        if(length < constants[1])
        {
            write(b | constants[2]);
            write(length - constants[0]);
        } else
        {
            write(b | constants[3]);
            length -= constants[1];
            write(length >>> 24);
            write(length >> 16 & 0xff);
            write(length >> 8 & 0xff);
            write(length & 0xff);
        }
    }

    protected final void encodeNonZeroInteger(int b, int i, int constants[])
        throws IOException
    {
        if(i < constants[0])
            write(b | i);
        else
        if(i < constants[1])
        {
            i -= constants[0];
            write(b | constants[3] | i >> 8);
            write(i & 0xff);
        } else
        if(i < constants[2])
        {
            i -= constants[1];
            write(b | constants[4] | i >> 16);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        } else
        if(i < 0x100000)
        {
            i -= constants[2];
            write(b | constants[5]);
            write(i >> 16);
            write(i >> 8 & 0xff);
            write(i & 0xff);
        } else
        {
            throw new IOException(CommonResourceBundle.getInstance().getString("message.integerMaxSize", new Object[] {
                Integer.valueOf(0x100000)
            }));
        }
    }

    protected final void mark()
    {
        _markIndex = _octetBufferIndex;
    }

    protected final void resetMark()
    {
        _markIndex = -1;
    }

    protected final boolean hasMark()
    {
        return _markIndex != -1;
    }

    protected final void write(int i)
        throws IOException
    {
        if(_octetBufferIndex < _octetBuffer.length)
            _octetBuffer[_octetBufferIndex++] = (byte)i;
        else
        if(_markIndex == -1)
        {
            _s.write(_octetBuffer);
            _octetBufferIndex = 1;
            _octetBuffer[0] = (byte)i;
        } else
        {
            resize((_octetBuffer.length * 3) / 2);
            _octetBuffer[_octetBufferIndex++] = (byte)i;
        }
    }

    protected final void write(byte b[], int length)
        throws IOException
    {
        write(b, 0, length);
    }

    protected final void write(byte b[], int offset, int length)
        throws IOException
    {
        if(_octetBufferIndex + length < _octetBuffer.length)
        {
            System.arraycopy(b, offset, _octetBuffer, _octetBufferIndex, length);
            _octetBufferIndex += length;
        } else
        if(_markIndex == -1)
        {
            _s.write(_octetBuffer, 0, _octetBufferIndex);
            _s.write(b, offset, length);
            _octetBufferIndex = 0;
        } else
        {
            resize(((_octetBuffer.length + length) * 3) / 2 + 1);
            System.arraycopy(b, offset, _octetBuffer, _octetBufferIndex, length);
            _octetBufferIndex += length;
        }
    }

    private void ensureSize(int length)
    {
        if(_octetBufferIndex + length > _octetBuffer.length)
            resize(((_octetBufferIndex + length) * 3) / 2 + 1);
    }

    private void resize(int length)
    {
        byte b[] = new byte[length];
        System.arraycopy(_octetBuffer, 0, b, 0, _octetBufferIndex);
        _octetBuffer = b;
    }

    private void _flush()
        throws IOException
    {
        if(_octetBufferIndex > 0)
        {
            _s.write(_octetBuffer, 0, _octetBufferIndex);
            _octetBufferIndex = 0;
        }
    }

    protected final int encodeUTF8String(String s)
        throws IOException
    {
        int length = s.length();
        if(length < _charBuffer.length)
        {
            s.getChars(0, length, _charBuffer, 0);
            return encodeUTF8String(_charBuffer, 0, length);
        } else
        {
            char ch[] = s.toCharArray();
            return encodeUTF8String(ch, 0, length);
        }
    }

    private void ensureEncodingBufferSizeForUtf8String(int length)
    {
        int newLength = 4 * length;
        if(_encodingBuffer.length < newLength)
            _encodingBuffer = new byte[newLength];
    }

    protected final int encodeUTF8String(char ch[], int offset, int length)
        throws IOException
    {
        int bpos = 0;
        ensureEncodingBufferSizeForUtf8String(length);
        int end = offset + length;
        do
        {
            if(end == offset)
                break;
            int c = ch[offset++];
            if(c < 128)
                _encodingBuffer[bpos++] = (byte)c;
            else
            if(c < 2048)
            {
                _encodingBuffer[bpos++] = (byte)(0xc0 | c >> 6);
                _encodingBuffer[bpos++] = (byte)(0x80 | c & 0x3f);
            } else
            if(c <= 65535)
                if(!XMLChar.isHighSurrogate(c) && !XMLChar.isLowSurrogate(c))
                {
                    _encodingBuffer[bpos++] = (byte)(0xe0 | c >> 12);
                    _encodingBuffer[bpos++] = (byte)(0x80 | c >> 6 & 0x3f);
                    _encodingBuffer[bpos++] = (byte)(0x80 | c & 0x3f);
                } else
                {
                    encodeCharacterAsUtf8FourByte(c, ch, offset, end, bpos);
                    bpos += 4;
                    offset++;
                }
        } while(true);
        return bpos;
    }

    private void encodeCharacterAsUtf8FourByte(int c, char ch[], int chpos, int chend, int bpos)
        throws IOException
    {
        if(chpos == chend)
            throw new IOException("");
        char d = ch[chpos];
        if(!XMLChar.isLowSurrogate(d))
            throw new IOException("");
        int uc = ((c & 0x3ff) << 10 | d & 0x3ff) + 0x10000;
        if(uc < 0 || uc >= 0x200000)
        {
            throw new IOException("");
        } else
        {
            _encodingBuffer[bpos++] = (byte)(0xf0 | uc >> 18);
            _encodingBuffer[bpos++] = (byte)(0x80 | uc >> 12 & 0x3f);
            _encodingBuffer[bpos++] = (byte)(0x80 | uc >> 6 & 0x3f);
            _encodingBuffer[bpos++] = (byte)(0x80 | uc & 0x3f);
            return;
        }
    }

    protected final int encodeUtf16String(String s)
        throws IOException
    {
        int length = s.length();
        if(length < _charBuffer.length)
        {
            s.getChars(0, length, _charBuffer, 0);
            return encodeUtf16String(_charBuffer, 0, length);
        } else
        {
            char ch[] = s.toCharArray();
            return encodeUtf16String(ch, 0, length);
        }
    }

    private void ensureEncodingBufferSizeForUtf16String(int length)
    {
        int newLength = 2 * length;
        if(_encodingBuffer.length < newLength)
            _encodingBuffer = new byte[newLength];
    }

    protected final int encodeUtf16String(char ch[], int offset, int length)
        throws IOException
    {
        int byteLength = 0;
        ensureEncodingBufferSizeForUtf16String(length);
        int n = offset + length;
        for(int i = offset; i < n; i++)
        {
            int c = ch[i];
            _encodingBuffer[byteLength++] = (byte)(c >> 8);
            _encodingBuffer[byteLength++] = (byte)(c & 0xff);
        }

        return byteLength;
    }

    public static String getPrefixFromQualifiedName(String qName)
    {
        int i = qName.indexOf(':');
        String prefix = "";
        if(i != -1)
            prefix = qName.substring(0, i);
        return prefix;
    }

    public static boolean isWhiteSpace(char ch[], int start, int length)
    {
        if(!XMLChar.isSpace(ch[start]))
            return false;
        int end;
        for(end = start + length; ++start < end && XMLChar.isSpace(ch[start]););
        return start == end;
    }

    public static boolean isWhiteSpace(String s)
    {
        if(!XMLChar.isSpace(s.charAt(0)))
            return false;
        int end = s.length();
        int start;
        for(start = 1; start < end && XMLChar.isSpace(s.charAt(start++)););
        return start == end;
    }

    public static final String CHARACTER_ENCODING_SCHEME_SYSTEM_PROPERTY = "com.sun.xml.fastinfoset.serializer.character-encoding-scheme";
    protected static final String _characterEncodingSchemeSystemDefault = getDefaultEncodingScheme();
    private static int NUMERIC_CHARACTERS_TABLE[];
    private static int DATE_TIME_CHARACTERS_TABLE[];
    private boolean _ignoreDTD;
    private boolean _ignoreComments;
    private boolean _ignoreProcessingInstructions;
    private boolean _ignoreWhiteSpaceTextContent;
    private boolean _useLocalNameAsKeyForQualifiedNameLookup;
    private boolean _encodingStringsAsUtf8;
    private int _nonIdentifyingStringOnThirdBitCES;
    private int _nonIdentifyingStringOnFirstBitCES;
    private Map _registeredEncodingAlgorithms;
    protected SerializerVocabulary _v;
    protected VocabularyApplicationData _vData;
    private boolean _vIsInternal;
    protected boolean _terminate;
    protected int _b;
    protected OutputStream _s;
    protected char _charBuffer[];
    protected byte _octetBuffer[];
    protected int _octetBufferIndex;
    protected int _markIndex;
    protected int minAttributeValueSize;
    protected int maxAttributeValueSize;
    protected int attributeValueMapTotalCharactersConstraint;
    protected int minCharacterContentChunkSize;
    protected int maxCharacterContentChunkSize;
    protected int characterContentChunkMapTotalCharactersConstraint;
    private int _bitsLeftInOctet;
    private EncodingBufferOutputStream _encodingBufferOutputStream;
    private byte _encodingBuffer[];
    private int _encodingBufferIndex;

    static 
    {
        NUMERIC_CHARACTERS_TABLE = new int[maxCharacter("0123456789-+.E ") + 1];
        DATE_TIME_CHARACTERS_TABLE = new int[maxCharacter("0123456789-:TZ ") + 1];
        for(int i = 0; i < NUMERIC_CHARACTERS_TABLE.length; i++)
            NUMERIC_CHARACTERS_TABLE[i] = -1;

        for(int i = 0; i < DATE_TIME_CHARACTERS_TABLE.length; i++)
            DATE_TIME_CHARACTERS_TABLE[i] = -1;

        for(int i = 0; i < "0123456789-+.E ".length(); i++)
            NUMERIC_CHARACTERS_TABLE["0123456789-+.E ".charAt(i)] = i;

        for(int i = 0; i < "0123456789-:TZ ".length(); i++)
            DATE_TIME_CHARACTERS_TABLE["0123456789-:TZ ".charAt(i)] = i;

    }





}

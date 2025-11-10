// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decoder.java

package com.sun.xml.fastinfoset;

import com.sun.xml.fastinfoset.alphabet.BuiltInRestrictedAlphabets;
import com.sun.xml.fastinfoset.org.apache.xerces.util.XMLChar;
import com.sun.xml.fastinfoset.util.CharArray;
import com.sun.xml.fastinfoset.util.CharArrayArray;
import com.sun.xml.fastinfoset.util.CharArrayString;
import com.sun.xml.fastinfoset.util.ContiguousCharArrayArray;
import com.sun.xml.fastinfoset.util.DuplicateAttributeVerifier;
import com.sun.xml.fastinfoset.util.PrefixArray;
import com.sun.xml.fastinfoset.util.QualifiedNameArray;
import com.sun.xml.fastinfoset.util.StringArray;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import java.io.*;
import java.util.*;
import org.jvnet.fastinfoset.*;

// Referenced classes of package com.sun.xml.fastinfoset:
//            EncodingConstants, QualifiedName, Notation, UnparsedEntity, 
//            DecoderStateTables, CommonResourceBundle, OctetBufferListener

public abstract class Decoder
    implements FastInfosetParser
{
    protected class EncodingAlgorithmInputStream extends InputStream
    {

        public int read()
            throws IOException
        {
            if(_octetBufferStart < _octetBufferOffset)
                return _octetBuffer[_octetBufferStart++] & 0xff;
            else
                return -1;
        }

        public int read(byte b[])
            throws IOException
        {
            return read(b, 0, b.length);
        }

        public int read(byte b[], int off, int len)
            throws IOException
        {
            if(b == null)
                throw new NullPointerException();
            if(off < 0 || off > b.length || len < 0 || off + len > b.length || off + len < 0)
                throw new IndexOutOfBoundsException();
            if(len == 0)
                return 0;
            int newOctetBufferStart = _octetBufferStart + len;
            if(newOctetBufferStart < _octetBufferOffset)
            {
                System.arraycopy(_octetBuffer, _octetBufferStart, b, off, len);
                _octetBufferStart = newOctetBufferStart;
                return len;
            }
            if(_octetBufferStart < _octetBufferOffset)
            {
                int bytesToRead = _octetBufferOffset - _octetBufferStart;
                System.arraycopy(_octetBuffer, _octetBufferStart, b, off, bytesToRead);
                _octetBufferStart += bytesToRead;
                return bytesToRead;
            } else
            {
                return -1;
            }
        }

        final Decoder this$0;

        protected EncodingAlgorithmInputStream()
        {
            this.this$0 = Decoder.this;
            super();
        }
    }


    protected Decoder()
    {
        _stringInterning = _stringInterningSystemDefault;
        _registeredEncodingAlgorithms = new HashMap();
        _bufferSize = _bufferSizeSystemDefault;
        _octetBuffer = new byte[_bufferSizeSystemDefault];
        _charBuffer = new char[512];
        _duplicateAttributeVerifier = new DuplicateAttributeVerifier();
        _v = new ParserVocabulary();
        _prefixTable = _v.prefix;
        _elementNameTable = _v.elementName;
        _attributeNameTable = _v.attributeName;
        _characterContentChunkTable = _v.characterContentChunk;
        _attributeValueTable = _v.attributeValue;
        _vIsInternal = true;
    }

    public void setStringInterning(boolean stringInterning)
    {
        _stringInterning = stringInterning;
    }

    public boolean getStringInterning()
    {
        return _stringInterning;
    }

    public void setBufferSize(int bufferSize)
    {
        if(_bufferSize > _octetBuffer.length)
            _bufferSize = bufferSize;
    }

    public int getBufferSize()
    {
        return _bufferSize;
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

    public void setExternalVocabularies(Map referencedVocabualries)
    {
        if(referencedVocabualries != null)
        {
            _externalVocabularies = new HashMap();
            _externalVocabularies.putAll(referencedVocabualries);
        } else
        {
            _externalVocabularies = null;
        }
    }

    public Map getExternalVocabularies()
    {
        return _externalVocabularies;
    }

    public void setParseFragments(boolean parseFragments)
    {
        _parseFragments = parseFragments;
    }

    public boolean getParseFragments()
    {
        return _parseFragments;
    }

    public void setForceStreamClose(boolean needForceStreamClose)
    {
        _needForceStreamClose = needForceStreamClose;
    }

    public boolean getForceStreamClose()
    {
        return _needForceStreamClose;
    }

    public void reset()
    {
        _terminate = _doubleTerminate = false;
    }

    public void setVocabulary(ParserVocabulary v)
    {
        _v = v;
        _prefixTable = _v.prefix;
        _elementNameTable = _v.elementName;
        _attributeNameTable = _v.attributeName;
        _characterContentChunkTable = _v.characterContentChunk;
        _attributeValueTable = _v.attributeValue;
        _vIsInternal = false;
    }

    public void setInputStream(InputStream s)
    {
        _s = s;
        _octetBufferOffset = 0;
        _octetBufferEnd = 0;
        if(_vIsInternal)
            _v.clear();
    }

    protected final void decodeDII()
        throws FastInfosetException, IOException
    {
        int b = read();
        if(b == 32)
            decodeInitialVocabulary();
        else
        if(b != 0)
            throw new IOException(CommonResourceBundle.getInstance().getString("message.optinalValues"));
    }

    protected final void decodeAdditionalData()
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
        {
            decodeNonEmptyOctetStringOnSecondBitAsUtf8String();
            decodeNonEmptyOctetStringLengthOnSecondBit();
            ensureOctetBufferSize();
            _octetBufferStart = _octetBufferOffset;
            _octetBufferOffset += _octetBufferLength;
        }

    }

    protected final void decodeInitialVocabulary()
        throws FastInfosetException, IOException
    {
        int b = read();
        int b2 = read();
        if(b == 16 && b2 == 0)
        {
            decodeExternalVocabularyURI();
            return;
        }
        if((b & 0x10) > 0)
            decodeExternalVocabularyURI();
        if((b & 8) > 0)
            decodeTableItems(_v.restrictedAlphabet);
        if((b & 4) > 0)
            decodeTableItems(_v.encodingAlgorithm);
        if((b & 2) > 0)
            decodeTableItems(_v.prefix);
        if((b & 1) > 0)
            decodeTableItems(_v.namespaceName);
        if((b2 & 0x80) > 0)
            decodeTableItems(_v.localName);
        if((b2 & 0x40) > 0)
            decodeTableItems(_v.otherNCName);
        if((b2 & 0x20) > 0)
            decodeTableItems(_v.otherURI);
        if((b2 & 0x10) > 0)
            decodeTableItems(_v.attributeValue);
        if((b2 & 8) > 0)
            decodeTableItems(_v.characterContentChunk);
        if((b2 & 4) > 0)
            decodeTableItems(_v.otherString);
        if((b2 & 2) > 0)
            decodeTableItems(_v.elementName, false);
        if((b2 & 1) > 0)
            decodeTableItems(_v.attributeName, true);
    }

    private void decodeExternalVocabularyURI()
        throws FastInfosetException, IOException
    {
        if(_externalVocabularies == null)
            throw new IOException(CommonResourceBundle.getInstance().getString("message.noExternalVocabularies"));
        String externalVocabularyURI = decodeNonEmptyOctetStringOnSecondBitAsUtf8String();
        Object o = _externalVocabularies.get(externalVocabularyURI);
        if(o instanceof ParserVocabulary)
            _v.setReferencedVocabulary(externalVocabularyURI, (ParserVocabulary)o, false);
        else
        if(o instanceof ExternalVocabulary)
        {
            ExternalVocabulary v = (ExternalVocabulary)o;
            ParserVocabulary pv = new ParserVocabulary(v.vocabulary);
            _externalVocabularies.put(externalVocabularyURI, pv);
            _v.setReferencedVocabulary(externalVocabularyURI, pv, false);
        } else
        {
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.externalVocabularyNotRegistered", new Object[] {
                externalVocabularyURI
            }));
        }
    }

    private void decodeTableItems(StringArray array)
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
            array.add(decodeNonEmptyOctetStringOnSecondBitAsUtf8String());

    }

    private void decodeTableItems(PrefixArray array)
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
            array.add(decodeNonEmptyOctetStringOnSecondBitAsUtf8String());

    }

    private void decodeTableItems(ContiguousCharArrayArray array)
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
            switch(decodeNonIdentifyingStringOnFirstBit())
            {
            case 0: // '\0'
                array.add(_charBuffer, _charBufferLength);
                break;

            default:
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.illegalState"));
            }

    }

    private void decodeTableItems(CharArrayArray array)
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
            switch(decodeNonIdentifyingStringOnFirstBit())
            {
            case 0: // '\0'
                array.add(new CharArray(_charBuffer, 0, _charBufferLength, true));
                break;

            default:
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.illegalState"));
            }

    }

    private void decodeTableItems(QualifiedNameArray array, boolean isAttribute)
        throws FastInfosetException, IOException
    {
        int noOfItems = decodeNumberOfItemsOfSequence();
        for(int i = 0; i < noOfItems; i++)
        {
            int b = read();
            String prefix = "";
            int prefixIndex = -1;
            if((b & 2) > 0)
            {
                prefixIndex = decodeIntegerIndexOnSecondBit();
                prefix = _v.prefix.get(prefixIndex);
            }
            String namespaceName = "";
            int namespaceNameIndex = -1;
            if((b & 1) > 0)
            {
                namespaceNameIndex = decodeIntegerIndexOnSecondBit();
                namespaceName = _v.namespaceName.get(namespaceNameIndex);
            }
            if(namespaceName == "" && prefix != "")
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.missingNamespace"));
            int localNameIndex = decodeIntegerIndexOnSecondBit();
            String localName = _v.localName.get(localNameIndex);
            QualifiedName qualifiedName = new QualifiedName(prefix, namespaceName, localName, prefixIndex, namespaceNameIndex, localNameIndex, _charBuffer);
            if(isAttribute)
                qualifiedName.createAttributeValues(256);
            array.add(qualifiedName);
        }

    }

    private int decodeNumberOfItemsOfSequence()
        throws IOException
    {
        int b = read();
        if(b < 128)
            return b + 1;
        else
            return ((b & 0xf) << 16 | read() << 8 | read()) + 129;
    }

    protected final void decodeNotations()
        throws FastInfosetException, IOException
    {
        if(_notations == null)
            _notations = new ArrayList();
        else
            _notations.clear();
        int b;
        for(b = read(); (b & 0xfc) == 192; b = read())
        {
            String name = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
            String system_identifier = (_b & 2) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
            String public_identifier = (_b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
            Notation notation = new Notation(name, system_identifier, public_identifier);
            _notations.add(notation);
        }

        if(b != 240)
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IIsNotTerminatedCorrectly"));
        else
            return;
    }

    protected final void decodeUnparsedEntities()
        throws FastInfosetException, IOException
    {
        if(_unparsedEntities == null)
            _unparsedEntities = new ArrayList();
        else
            _unparsedEntities.clear();
        int b;
        for(b = read(); (b & 0xfe) == 208; b = read())
        {
            String name = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
            String system_identifier = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
            String public_identifier = (_b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
            String notation_name = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
            UnparsedEntity unparsedEntity = new UnparsedEntity(name, system_identifier, public_identifier, notation_name);
            _unparsedEntities.add(unparsedEntity);
        }

        if(b != 240)
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.unparsedEntities"));
        else
            return;
    }

    protected final String decodeCharacterEncodingScheme()
        throws FastInfosetException, IOException
    {
        return decodeNonEmptyOctetStringOnSecondBitAsUtf8String();
    }

    protected final String decodeVersion()
        throws FastInfosetException, IOException
    {
        switch(decodeNonIdentifyingStringOnFirstBit())
        {
        case 0: // '\0'
            String data = new String(_charBuffer, 0, _charBufferLength);
            if(_addToTable)
                _v.otherString.add(new CharArrayString(data));
            return data;

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingNotSupported"));

        case 1: // '\001'
            return _v.otherString.get(_integer).toString();

        case 3: // '\003'
        default:
            return "";
        }
    }

    protected final QualifiedName decodeEIIIndexMedium()
        throws FastInfosetException, IOException
    {
        int i = ((_b & 7) << 8 | read()) + 32;
        return _v.elementName._array[i];
    }

    protected final QualifiedName decodeEIIIndexLarge()
        throws FastInfosetException, IOException
    {
        int i;
        if((_b & 0x30) == 32)
            i = ((_b & 7) << 16 | read() << 8 | read()) + 2080;
        else
            i = ((read() & 0xf) << 16 | read() << 8 | read()) + 0x80820;
        return _v.elementName._array[i];
    }

    protected final QualifiedName decodeLiteralQualifiedName(int state, QualifiedName q)
        throws FastInfosetException, IOException
    {
        if(q == null)
            q = new QualifiedName();
        switch(state)
        {
        case 0: // '\0'
            return q.set("", "", decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, -1, _identifier, null);

        case 1: // '\001'
            return q.set("", decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(false), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, _namespaceNameIndex, _identifier, null);

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qNameMissingNamespaceName"));

        case 3: // '\003'
            return q.set(decodeIdentifyingNonEmptyStringIndexOnFirstBitAsPrefix(true), decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(true), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), _prefixIndex, _namespaceNameIndex, _identifier, _charBuffer);
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingEII"));
    }

    protected final int decodeNonIdentifyingStringOnFirstBit()
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.NISTRING(b))
        {
        case 0: // '\0'
        {
            _addToTable = (b & 0x40) > 0;
            _octetBufferLength = (b & 7) + 1;
            decodeUtf8StringAsCharBuffer();
            return 0;
        }

        case 1: // '\001'
        {
            _addToTable = (b & 0x40) > 0;
            _octetBufferLength = read() + 9;
            decodeUtf8StringAsCharBuffer();
            return 0;
        }

        case 2: // '\002'
        {
            _addToTable = (b & 0x40) > 0;
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 265;
            decodeUtf8StringAsCharBuffer();
            return 0;
        }

        case 3: // '\003'
        {
            _addToTable = (b & 0x40) > 0;
            _octetBufferLength = (b & 7) + 1;
            decodeUtf16StringAsCharBuffer();
            return 0;
        }

        case 4: // '\004'
        {
            _addToTable = (b & 0x40) > 0;
            _octetBufferLength = read() + 9;
            decodeUtf16StringAsCharBuffer();
            return 0;
        }

        case 5: // '\005'
        {
            _addToTable = (b & 0x40) > 0;
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 265;
            decodeUtf16StringAsCharBuffer();
            return 0;
        }

        case 6: // '\006'
        {
            _addToTable = (b & 0x40) > 0;
            _identifier = (b & 0xf) << 4;
            int b2 = read();
            _identifier |= (b2 & 0xf0) >> 4;
            decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(b2);
            decodeRestrictedAlphabetAsCharBuffer();
            return 0;
        }

        case 7: // '\007'
        {
            _addToTable = (b & 0x40) > 0;
            _identifier = (b & 0xf) << 4;
            int b2 = read();
            _identifier |= (b2 & 0xf0) >> 4;
            decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(b2);
            return 2;
        }

        case 8: // '\b'
        {
            _integer = b & 0x3f;
            return 1;
        }

        case 9: // '\t'
        {
            _integer = ((b & 0x1f) << 8 | read()) + 64;
            return 1;
        }

        case 10: // '\n'
        {
            _integer = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return 1;
        }

        case 11: // '\013'
        {
            return 3;
        }
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingNonIdentifyingString"));
    }

    protected final void decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(int b)
        throws FastInfosetException, IOException
    {
        b &= 0xf;
        switch(DecoderStateTables.NISTRING(b))
        {
        case 0: // '\0'
            _octetBufferLength = b + 1;
            break;

        case 1: // '\001'
            _octetBufferLength = read() + 9;
            break;

        case 2: // '\002'
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 265;
            break;

        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingOctets"));
        }
        ensureOctetBufferSize();
        _octetBufferStart = _octetBufferOffset;
        _octetBufferOffset += _octetBufferLength;
    }

    protected final void decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(int b)
        throws FastInfosetException, IOException
    {
        switch(b & 3)
        {
        case 0: // '\0'
            _octetBufferLength = 1;
            break;

        case 1: // '\001'
            _octetBufferLength = 2;
            break;

        case 2: // '\002'
            _octetBufferLength = read() + 3;
            break;

        case 3: // '\003'
            _octetBufferLength = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength += 259;
            break;
        }
        ensureOctetBufferSize();
        _octetBufferStart = _octetBufferOffset;
        _octetBufferOffset += _octetBufferLength;
    }

    protected final String decodeIdentifyingNonEmptyStringOnFirstBit(StringArray table)
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING(b))
        {
        case 0: // '\0'
        {
            _octetBufferLength = b + 1;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _identifier = table.add(s) - 1;
            return s;
        }

        case 1: // '\001'
        {
            _octetBufferLength = read() + 65;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _identifier = table.add(s) - 1;
            return s;
        }

        case 2: // '\002'
        {
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 321;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _identifier = table.add(s) - 1;
            return s;
        }

        case 3: // '\003'
        {
            _identifier = b & 0x3f;
            return table._array[_identifier];
        }

        case 4: // '\004'
        {
            _identifier = ((b & 0x1f) << 8 | read()) + 64;
            return table._array[_identifier];
        }

        case 5: // '\005'
        {
            _identifier = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return table._array[_identifier];
        }
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingIdentifyingString"));
    }

    protected final String decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(boolean namespaceNamePresent)
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(b))
        {
        case 6: // '\006'
        {
            _octetBufferLength = EncodingConstants.XML_NAMESPACE_PREFIX_LENGTH;
            decodeUtf8StringAsCharBuffer();
            if(_charBuffer[0] == 'x' && _charBuffer[1] == 'm' && _charBuffer[2] == 'l')
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.prefixIllegal"));
            } else
            {
                String s = _stringInterning ? (new String(_charBuffer, 0, _charBufferLength)).intern() : new String(_charBuffer, 0, _charBufferLength);
                _prefixIndex = _v.prefix.add(s);
                return s;
            }
        }

        case 7: // '\007'
        {
            _octetBufferLength = EncodingConstants.XMLNS_NAMESPACE_PREFIX_LENGTH;
            decodeUtf8StringAsCharBuffer();
            if(_charBuffer[0] == 'x' && _charBuffer[1] == 'm' && _charBuffer[2] == 'l' && _charBuffer[3] == 'n' && _charBuffer[4] == 's')
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.xmlns"));
            } else
            {
                String s = _stringInterning ? (new String(_charBuffer, 0, _charBufferLength)).intern() : new String(_charBuffer, 0, _charBufferLength);
                _prefixIndex = _v.prefix.add(s);
                return s;
            }
        }

        case 0: // '\0'
        case 8: // '\b'
        case 9: // '\t'
        {
            _octetBufferLength = b + 1;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _prefixIndex = _v.prefix.add(s);
            return s;
        }

        case 1: // '\001'
        {
            _octetBufferLength = read() + 65;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _prefixIndex = _v.prefix.add(s);
            return s;
        }

        case 2: // '\002'
        {
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 321;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _prefixIndex = _v.prefix.add(s);
            return s;
        }

        case 10: // '\n'
        {
            if(namespaceNamePresent)
            {
                _prefixIndex = 0;
                if(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(peek()) != 10)
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.wrongNamespaceName"));
                else
                    return "xml";
            } else
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.missingNamespaceName"));
            }
        }

        case 3: // '\003'
        {
            _prefixIndex = b & 0x3f;
            return _v.prefix._array[_prefixIndex - 1];
        }

        case 4: // '\004'
        {
            _prefixIndex = ((b & 0x1f) << 8 | read()) + 64;
            return _v.prefix._array[_prefixIndex - 1];
        }

        case 5: // '\005'
        {
            _prefixIndex = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return _v.prefix._array[_prefixIndex - 1];
        }
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingIdentifyingStringForPrefix"));
    }

    protected final String decodeIdentifyingNonEmptyStringIndexOnFirstBitAsPrefix(boolean namespaceNamePresent)
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(b))
        {
        case 10: // '\n'
            if(namespaceNamePresent)
            {
                _prefixIndex = 0;
                if(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(peek()) != 10)
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.wrongNamespaceName"));
                else
                    return "xml";
            } else
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.missingNamespaceName"));
            }

        case 3: // '\003'
            _prefixIndex = b & 0x3f;
            return _v.prefix._array[_prefixIndex - 1];

        case 4: // '\004'
            _prefixIndex = ((b & 0x1f) << 8 | read()) + 64;
            return _v.prefix._array[_prefixIndex - 1];

        case 5: // '\005'
            _prefixIndex = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return _v.prefix._array[_prefixIndex - 1];

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingIdentifyingStringForPrefix"));
        }
    }

    protected final String decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(boolean prefixPresent)
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(b))
        {
        case 0: // '\0'
        case 6: // '\006'
        case 7: // '\007'
        {
            _octetBufferLength = b + 1;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _namespaceNameIndex = _v.namespaceName.add(s);
            return s;
        }

        case 8: // '\b'
        {
            _octetBufferLength = EncodingConstants.XMLNS_NAMESPACE_NAME_LENGTH;
            decodeUtf8StringAsCharBuffer();
            if(compareCharsWithCharBufferFromEndToStart(XMLNS_NAMESPACE_NAME_CHARS))
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.xmlnsConnotBeBoundToPrefix"));
            } else
            {
                String s = _stringInterning ? (new String(_charBuffer, 0, _charBufferLength)).intern() : new String(_charBuffer, 0, _charBufferLength);
                _namespaceNameIndex = _v.namespaceName.add(s);
                return s;
            }
        }

        case 9: // '\t'
        {
            _octetBufferLength = EncodingConstants.XML_NAMESPACE_NAME_LENGTH;
            decodeUtf8StringAsCharBuffer();
            if(compareCharsWithCharBufferFromEndToStart(XML_NAMESPACE_NAME_CHARS))
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.illegalNamespaceName"));
            } else
            {
                String s = _stringInterning ? (new String(_charBuffer, 0, _charBufferLength)).intern() : new String(_charBuffer, 0, _charBufferLength);
                _namespaceNameIndex = _v.namespaceName.add(s);
                return s;
            }
        }

        case 1: // '\001'
        {
            _octetBufferLength = read() + 65;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _namespaceNameIndex = _v.namespaceName.add(s);
            return s;
        }

        case 2: // '\002'
        {
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 321;
            String s = _stringInterning ? decodeUtf8StringAsString().intern() : decodeUtf8StringAsString();
            _namespaceNameIndex = _v.namespaceName.add(s);
            return s;
        }

        case 10: // '\n'
        {
            if(prefixPresent)
            {
                _namespaceNameIndex = 0;
                return "http://www.w3.org/XML/1998/namespace";
            } else
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.namespaceWithoutPrefix"));
            }
        }

        case 3: // '\003'
        {
            _namespaceNameIndex = b & 0x3f;
            return _v.namespaceName._array[_namespaceNameIndex - 1];
        }

        case 4: // '\004'
        {
            _namespaceNameIndex = ((b & 0x1f) << 8 | read()) + 64;
            return _v.namespaceName._array[_namespaceNameIndex - 1];
        }

        case 5: // '\005'
        {
            _namespaceNameIndex = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return _v.namespaceName._array[_namespaceNameIndex - 1];
        }
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingForNamespaceName"));
    }

    protected final String decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(boolean prefixPresent)
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING_PREFIX_NAMESPACE(b))
        {
        case 10: // '\n'
            if(prefixPresent)
            {
                _namespaceNameIndex = 0;
                return "http://www.w3.org/XML/1998/namespace";
            } else
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.namespaceWithoutPrefix"));
            }

        case 3: // '\003'
            _namespaceNameIndex = b & 0x3f;
            return _v.namespaceName._array[_namespaceNameIndex - 1];

        case 4: // '\004'
            _namespaceNameIndex = ((b & 0x1f) << 8 | read()) + 64;
            return _v.namespaceName._array[_namespaceNameIndex - 1];

        case 5: // '\005'
            _namespaceNameIndex = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
            return _v.namespaceName._array[_namespaceNameIndex - 1];

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingForNamespaceName"));
        }
    }

    private boolean compareCharsWithCharBufferFromEndToStart(char c[])
    {
        for(int i = _charBufferLength; --i >= 0;)
            if(c[i] != _charBuffer[i])
                return false;

        return true;
    }

    protected final String decodeNonEmptyOctetStringOnSecondBitAsUtf8String()
        throws FastInfosetException, IOException
    {
        decodeNonEmptyOctetStringOnSecondBitAsUtf8CharArray();
        return new String(_charBuffer, 0, _charBufferLength);
    }

    protected final void decodeNonEmptyOctetStringOnSecondBitAsUtf8CharArray()
        throws FastInfosetException, IOException
    {
        decodeNonEmptyOctetStringLengthOnSecondBit();
        decodeUtf8StringAsCharBuffer();
    }

    protected final void decodeNonEmptyOctetStringLengthOnSecondBit()
        throws FastInfosetException, IOException
    {
        int b = read();
        switch(DecoderStateTables.ISTRING(b))
        {
        case 0: // '\0'
            _octetBufferLength = b + 1;
            break;

        case 1: // '\001'
            _octetBufferLength = read() + 65;
            break;

        case 2: // '\002'
            int length = read() << 24 | read() << 16 | read() << 8 | read();
            _octetBufferLength = length + 321;
            break;

        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingNonEmptyOctet"));
        }
    }

    protected final int decodeIntegerIndexOnSecondBit()
        throws FastInfosetException, IOException
    {
        int b = read() | 0x80;
        switch(DecoderStateTables.ISTRING(b))
        {
        case 3: // '\003'
            return b & 0x3f;

        case 4: // '\004'
            return ((b & 0x1f) << 8 | read()) + 64;

        case 5: // '\005'
            return ((b & 0xf) << 16 | read() << 8 | read()) + 8256;

        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingIndexOnSecondBit"));
        }
    }

    protected final void decodeHeader()
        throws FastInfosetException, IOException
    {
        if(!_isFastInfosetDocument())
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.notFIDocument"));
        else
            return;
    }

    protected final void decodeRestrictedAlphabetAsCharBuffer()
        throws FastInfosetException, IOException
    {
        if(_identifier <= 1)
            decodeFourBitAlphabetOctetsAsCharBuffer(BuiltInRestrictedAlphabets.table[_identifier]);
        else
        if(_identifier >= 32)
        {
            CharArray ca = _v.restrictedAlphabet.get(_identifier - 32);
            if(ca == null)
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.alphabetNotPresent", new Object[] {
                    Integer.valueOf(_identifier)
                }));
            decodeAlphabetOctetsAsCharBuffer(ca.ch);
        } else
        {
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.alphabetIdentifiersReserved"));
        }
    }

    protected final String decodeRestrictedAlphabetAsString()
        throws FastInfosetException, IOException
    {
        decodeRestrictedAlphabetAsCharBuffer();
        return new String(_charBuffer, 0, _charBufferLength);
    }

    protected final String decodeRAOctetsAsString(char restrictedAlphabet[])
        throws FastInfosetException, IOException
    {
        decodeAlphabetOctetsAsCharBuffer(restrictedAlphabet);
        return new String(_charBuffer, 0, _charBufferLength);
    }

    protected final void decodeFourBitAlphabetOctetsAsCharBuffer(char restrictedAlphabet[])
        throws FastInfosetException, IOException
    {
        _charBufferLength = 0;
        int characters = _octetBufferLength * 2;
        if(_charBuffer.length < characters)
            _charBuffer = new char[characters];
        int v = 0;
        for(int i = 0; i < _octetBufferLength - 1; i++)
        {
            v = _octetBuffer[_octetBufferStart++] & 0xff;
            _charBuffer[_charBufferLength++] = restrictedAlphabet[v >> 4];
            _charBuffer[_charBufferLength++] = restrictedAlphabet[v & 0xf];
        }

        v = _octetBuffer[_octetBufferStart++] & 0xff;
        _charBuffer[_charBufferLength++] = restrictedAlphabet[v >> 4];
        v &= 0xf;
        if(v != 15)
            _charBuffer[_charBufferLength++] = restrictedAlphabet[v & 0xf];
    }

    protected final void decodeAlphabetOctetsAsCharBuffer(char restrictedAlphabet[])
        throws FastInfosetException, IOException
    {
        if(restrictedAlphabet.length < 2)
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.alphabetMustContain2orMoreChars"));
        int bitsPerCharacter;
        for(bitsPerCharacter = 1; 1 << bitsPerCharacter <= restrictedAlphabet.length; bitsPerCharacter++);
        int terminatingValue = (1 << bitsPerCharacter) - 1;
        int characters = (_octetBufferLength << 3) / bitsPerCharacter;
        if(characters == 0)
            throw new IOException("");
        _charBufferLength = 0;
        if(_charBuffer.length < characters)
            _charBuffer = new char[characters];
        resetBits();
        int i = 0;
        do
        {
            if(i >= characters)
                break;
            int value = readBits(bitsPerCharacter);
            if(bitsPerCharacter < 8 && value == terminatingValue)
            {
                int octetPosition = i * bitsPerCharacter >>> 3;
                if(octetPosition != _octetBufferLength - 1)
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.alphabetIncorrectlyTerminated"));
                break;
            }
            _charBuffer[_charBufferLength++] = restrictedAlphabet[value];
            i++;
        } while(true);
    }

    private void resetBits()
    {
        _bitsLeftInOctet = 0;
    }

    private int readBits(int bits)
        throws IOException
    {
        int value;
        int bit;
        for(value = 0; bits > 0; value |= bit << --bits)
        {
            if(_bitsLeftInOctet == 0)
            {
                _b = _octetBuffer[_octetBufferStart++] & 0xff;
                _bitsLeftInOctet = 8;
            }
            bit = (_b & 1 << --_bitsLeftInOctet) <= 0 ? 0 : 1;
        }

        return value;
    }

    protected final void decodeUtf8StringAsCharBuffer()
        throws IOException
    {
        ensureOctetBufferSize();
        decodeUtf8StringIntoCharBuffer();
    }

    protected final void decodeUtf8StringAsCharBuffer(char ch[], int offset)
        throws IOException
    {
        ensureOctetBufferSize();
        decodeUtf8StringIntoCharBuffer(ch, offset);
    }

    protected final String decodeUtf8StringAsString()
        throws IOException
    {
        decodeUtf8StringAsCharBuffer();
        return new String(_charBuffer, 0, _charBufferLength);
    }

    protected final void decodeUtf16StringAsCharBuffer()
        throws IOException
    {
        ensureOctetBufferSize();
        decodeUtf16StringIntoCharBuffer();
    }

    protected final String decodeUtf16StringAsString()
        throws IOException
    {
        decodeUtf16StringAsCharBuffer();
        return new String(_charBuffer, 0, _charBufferLength);
    }

    private void ensureOctetBufferSize()
        throws IOException
    {
        if(_octetBufferEnd < _octetBufferOffset + _octetBufferLength)
        {
            int octetsInBuffer = _octetBufferEnd - _octetBufferOffset;
            if(_octetBuffer.length < _octetBufferLength)
            {
                byte newOctetBuffer[] = new byte[_octetBufferLength];
                System.arraycopy(_octetBuffer, _octetBufferOffset, newOctetBuffer, 0, octetsInBuffer);
                _octetBuffer = newOctetBuffer;
            } else
            {
                System.arraycopy(_octetBuffer, _octetBufferOffset, _octetBuffer, 0, octetsInBuffer);
            }
            _octetBufferOffset = 0;
            int octetsRead = _s.read(_octetBuffer, octetsInBuffer, _octetBuffer.length - octetsInBuffer);
            if(octetsRead < 0)
                throw new EOFException("Unexpeceted EOF");
            _octetBufferEnd = octetsInBuffer + octetsRead;
            if(_octetBufferEnd < _octetBufferLength)
                repeatedRead();
        }
    }

    private void repeatedRead()
        throws IOException
    {
        int octetsRead;
        for(; _octetBufferEnd < _octetBufferLength; _octetBufferEnd += octetsRead)
        {
            octetsRead = _s.read(_octetBuffer, _octetBufferEnd, _octetBuffer.length - _octetBufferEnd);
            if(octetsRead < 0)
                throw new EOFException("Unexpeceted EOF");
        }

    }

    protected final void decodeUtf8StringIntoCharBuffer()
        throws IOException
    {
        if(_charBuffer.length < _octetBufferLength)
            _charBuffer = new char[_octetBufferLength];
        _charBufferLength = 0;
        for(int end = _octetBufferLength + _octetBufferOffset; end != _octetBufferOffset;)
        {
            int b1 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if(DecoderStateTables.UTF8(b1) == 1)
                _charBuffer[_charBufferLength++] = (char)b1;
            else
                decodeTwoToFourByteUtf8Character(b1, end);
        }

    }

    protected final void decodeUtf8StringIntoCharBuffer(char ch[], int offset)
        throws IOException
    {
        _charBufferLength = offset;
        for(int end = _octetBufferLength + _octetBufferOffset; end != _octetBufferOffset;)
        {
            int b1 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if(DecoderStateTables.UTF8(b1) == 1)
                ch[_charBufferLength++] = (char)b1;
            else
                decodeTwoToFourByteUtf8Character(ch, b1, end);
        }

        _charBufferLength -= offset;
    }

    private void decodeTwoToFourByteUtf8Character(int b1, int end)
        throws IOException
    {
        switch(DecoderStateTables.UTF8(b1))
        {
        case 2: // '\002'
            if(end == _octetBufferOffset)
                decodeUtf8StringLengthTooSmall();
            int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if((b2 & 0xc0) != 128)
                decodeUtf8StringIllegalState();
            _charBuffer[_charBufferLength++] = (char)((b1 & 0x1f) << 6 | b2 & 0x3f);
            break;

        case 3: // '\003'
            char c = decodeUtf8ThreeByteChar(end, b1);
            if(XMLChar.isContent(c))
                _charBuffer[_charBufferLength++] = c;
            else
                decodeUtf8StringIllegalState();
            break;

        case 4: // '\004'
            int supplemental = decodeUtf8FourByteChar(end, b1);
            if(XMLChar.isContent(supplemental))
            {
                _charBuffer[_charBufferLength++] = _utf8_highSurrogate;
                _charBuffer[_charBufferLength++] = _utf8_lowSurrogate;
            } else
            {
                decodeUtf8StringIllegalState();
            }
            break;

        default:
            decodeUtf8StringIllegalState();
            break;
        }
    }

    private void decodeTwoToFourByteUtf8Character(char ch[], int b1, int end)
        throws IOException
    {
        switch(DecoderStateTables.UTF8(b1))
        {
        case 2: // '\002'
            if(end == _octetBufferOffset)
                decodeUtf8StringLengthTooSmall();
            int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if((b2 & 0xc0) != 128)
                decodeUtf8StringIllegalState();
            ch[_charBufferLength++] = (char)((b1 & 0x1f) << 6 | b2 & 0x3f);
            break;

        case 3: // '\003'
            char c = decodeUtf8ThreeByteChar(end, b1);
            if(XMLChar.isContent(c))
                ch[_charBufferLength++] = c;
            else
                decodeUtf8StringIllegalState();
            break;

        case 4: // '\004'
            int supplemental = decodeUtf8FourByteChar(end, b1);
            if(XMLChar.isContent(supplemental))
            {
                ch[_charBufferLength++] = _utf8_highSurrogate;
                ch[_charBufferLength++] = _utf8_lowSurrogate;
            } else
            {
                decodeUtf8StringIllegalState();
            }
            break;

        default:
            decodeUtf8StringIllegalState();
            break;
        }
    }

    protected final void decodeUtf8NCNameIntoCharBuffer()
        throws IOException
    {
        _charBufferLength = 0;
        if(_charBuffer.length < _octetBufferLength)
            _charBuffer = new char[_octetBufferLength];
        int end = _octetBufferLength + _octetBufferOffset;
        int b1 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if(DecoderStateTables.UTF8_NCNAME(b1) == 0)
            _charBuffer[_charBufferLength++] = (char)b1;
        else
            decodeUtf8NCNameStartTwoToFourByteCharacters(b1, end);
        while(end != _octetBufferOffset) 
        {
            b1 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if(DecoderStateTables.UTF8_NCNAME(b1) < 2)
                _charBuffer[_charBufferLength++] = (char)b1;
            else
                decodeUtf8NCNameTwoToFourByteCharacters(b1, end);
        }
    }

    private void decodeUtf8NCNameStartTwoToFourByteCharacters(int b1, int end)
        throws IOException
    {
        switch(DecoderStateTables.UTF8_NCNAME(b1))
        {
        case 2: // '\002'
        {
            if(end == _octetBufferOffset)
                decodeUtf8StringLengthTooSmall();
            int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if((b2 & 0xc0) != 128)
                decodeUtf8StringIllegalState();
            char c = (char)((b1 & 0x1f) << 6 | b2 & 0x3f);
            if(XMLChar.isNCNameStart(c))
                _charBuffer[_charBufferLength++] = c;
            else
                decodeUtf8NCNameIllegalState();
            break;
        }

        case 3: // '\003'
        {
            char c = decodeUtf8ThreeByteChar(end, b1);
            if(XMLChar.isNCNameStart(c))
                _charBuffer[_charBufferLength++] = c;
            else
                decodeUtf8NCNameIllegalState();
            break;
        }

        case 4: // '\004'
        {
            int supplemental = decodeUtf8FourByteChar(end, b1);
            if(XMLChar.isNCNameStart(supplemental))
            {
                _charBuffer[_charBufferLength++] = _utf8_highSurrogate;
                _charBuffer[_charBufferLength++] = _utf8_lowSurrogate;
            } else
            {
                decodeUtf8NCNameIllegalState();
            }
            break;
        }

        case 1: // '\001'
        default:
        {
            decodeUtf8NCNameIllegalState();
            break;
        }
        }
    }

    private void decodeUtf8NCNameTwoToFourByteCharacters(int b1, int end)
        throws IOException
    {
        switch(DecoderStateTables.UTF8_NCNAME(b1))
        {
        case 2: // '\002'
        {
            if(end == _octetBufferOffset)
                decodeUtf8StringLengthTooSmall();
            int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
            if((b2 & 0xc0) != 128)
                decodeUtf8StringIllegalState();
            char c = (char)((b1 & 0x1f) << 6 | b2 & 0x3f);
            if(XMLChar.isNCName(c))
                _charBuffer[_charBufferLength++] = c;
            else
                decodeUtf8NCNameIllegalState();
            break;
        }

        case 3: // '\003'
        {
            char c = decodeUtf8ThreeByteChar(end, b1);
            if(XMLChar.isNCName(c))
                _charBuffer[_charBufferLength++] = c;
            else
                decodeUtf8NCNameIllegalState();
            break;
        }

        case 4: // '\004'
        {
            int supplemental = decodeUtf8FourByteChar(end, b1);
            if(XMLChar.isNCName(supplemental))
            {
                _charBuffer[_charBufferLength++] = _utf8_highSurrogate;
                _charBuffer[_charBufferLength++] = _utf8_lowSurrogate;
            } else
            {
                decodeUtf8NCNameIllegalState();
            }
            break;
        }

        default:
        {
            decodeUtf8NCNameIllegalState();
            break;
        }
        }
    }

    private char decodeUtf8ThreeByteChar(int end, int b1)
        throws IOException
    {
        if(end == _octetBufferOffset)
            decodeUtf8StringLengthTooSmall();
        int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if((b2 & 0xc0) != 128 || b1 == 237 && b2 >= 160 || (b1 & 0xf) == 0 && (b2 & 0x20) == 0)
            decodeUtf8StringIllegalState();
        if(end == _octetBufferOffset)
            decodeUtf8StringLengthTooSmall();
        int b3 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if((b3 & 0xc0) != 128)
            decodeUtf8StringIllegalState();
        return (char)((b1 & 0xf) << 12 | (b2 & 0x3f) << 6 | b3 & 0x3f);
    }

    private int decodeUtf8FourByteChar(int end, int b1)
        throws IOException
    {
        if(end == _octetBufferOffset)
            decodeUtf8StringLengthTooSmall();
        int b2 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if((b2 & 0xc0) != 128 || (b2 & 0x30) == 0 && (b1 & 7) == 0)
            decodeUtf8StringIllegalState();
        if(end == _octetBufferOffset)
            decodeUtf8StringLengthTooSmall();
        int b3 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if((b3 & 0xc0) != 128)
            decodeUtf8StringIllegalState();
        if(end == _octetBufferOffset)
            decodeUtf8StringLengthTooSmall();
        int b4 = _octetBuffer[_octetBufferOffset++] & 0xff;
        if((b4 & 0xc0) != 128)
            decodeUtf8StringIllegalState();
        int uuuuu = b1 << 2 & 0x1c | b2 >> 4 & 3;
        if(uuuuu > 16)
            decodeUtf8StringIllegalState();
        int wwww = uuuuu - 1;
        _utf8_highSurrogate = (char)(0xd800 | wwww << 6 & 0x3c0 | b2 << 2 & 0x3c | b3 >> 4 & 3);
        _utf8_lowSurrogate = (char)(0xdc00 | b3 << 6 & 0x3c0 | b4 & 0x3f);
        return XMLChar.supplemental(_utf8_highSurrogate, _utf8_lowSurrogate);
    }

    private void decodeUtf8StringLengthTooSmall()
        throws IOException
    {
        throw new IOException(CommonResourceBundle.getInstance().getString("message.deliminatorTooSmall"));
    }

    private void decodeUtf8StringIllegalState()
        throws IOException
    {
        throw new IOException(CommonResourceBundle.getInstance().getString("message.UTF8Encoded"));
    }

    private void decodeUtf8NCNameIllegalState()
        throws IOException
    {
        throw new IOException(CommonResourceBundle.getInstance().getString("message.UTF8EncodedNCName"));
    }

    private void decodeUtf16StringIntoCharBuffer()
        throws IOException
    {
        _charBufferLength = _octetBufferLength / 2;
        if(_charBuffer.length < _charBufferLength)
            _charBuffer = new char[_charBufferLength];
        for(int i = 0; i < _charBufferLength; i++)
        {
            char c = (char)(read() << 8 | read());
            _charBuffer[i] = c;
        }

    }

    protected String createQualifiedNameString(String second)
    {
        return createQualifiedNameString(XMLNS_NAMESPACE_PREFIX_CHARS, second);
    }

    protected String createQualifiedNameString(char first[], String second)
    {
        int l1 = first.length;
        int l2 = second.length();
        int total = l1 + l2 + 1;
        if(total < _charBuffer.length)
        {
            System.arraycopy(first, 0, _charBuffer, 0, l1);
            _charBuffer[l1] = ':';
            second.getChars(0, l2, _charBuffer, l1 + 1);
            return new String(_charBuffer, 0, total);
        } else
        {
            StringBuilder b = new StringBuilder(new String(first));
            b.append(':');
            b.append(second);
            return b.toString();
        }
    }

    protected final int read()
        throws IOException
    {
        if(_octetBufferOffset < _octetBufferEnd)
            return _octetBuffer[_octetBufferOffset++] & 0xff;
        _octetBufferEnd = _s.read(_octetBuffer);
        if(_octetBufferEnd < 0)
        {
            throw new EOFException(CommonResourceBundle.getInstance().getString("message.EOF"));
        } else
        {
            _octetBufferOffset = 1;
            return _octetBuffer[0] & 0xff;
        }
    }

    protected final void closeIfRequired()
        throws IOException
    {
        if(_s != null && _needForceStreamClose)
            _s.close();
    }

    protected final int peek()
        throws IOException
    {
        return peek(null);
    }

    protected final int peek(OctetBufferListener octetBufferListener)
        throws IOException
    {
        if(_octetBufferOffset < _octetBufferEnd)
            return _octetBuffer[_octetBufferOffset] & 0xff;
        if(octetBufferListener != null)
            octetBufferListener.onBeforeOctetBufferOverwrite();
        _octetBufferEnd = _s.read(_octetBuffer);
        if(_octetBufferEnd < 0)
        {
            throw new EOFException(CommonResourceBundle.getInstance().getString("message.EOF"));
        } else
        {
            _octetBufferOffset = 0;
            return _octetBuffer[0] & 0xff;
        }
    }

    protected final int peek2(OctetBufferListener octetBufferListener)
        throws IOException
    {
        if(_octetBufferOffset + 1 < _octetBufferEnd)
            return _octetBuffer[_octetBufferOffset + 1] & 0xff;
        if(octetBufferListener != null)
            octetBufferListener.onBeforeOctetBufferOverwrite();
        int offset = 0;
        if(_octetBufferOffset < _octetBufferEnd)
        {
            _octetBuffer[0] = _octetBuffer[_octetBufferOffset];
            offset = 1;
        }
        _octetBufferEnd = _s.read(_octetBuffer, offset, _octetBuffer.length - offset);
        if(_octetBufferEnd < 0)
        {
            throw new EOFException(CommonResourceBundle.getInstance().getString("message.EOF"));
        } else
        {
            _octetBufferOffset = 0;
            return _octetBuffer[1] & 0xff;
        }
    }

    protected final boolean _isFastInfosetDocument()
        throws IOException
    {
        peek();
        _octetBufferLength = EncodingConstants.BINARY_HEADER.length;
        ensureOctetBufferSize();
        _octetBufferOffset += _octetBufferLength;
        if(_octetBuffer[0] != EncodingConstants.BINARY_HEADER[0] || _octetBuffer[1] != EncodingConstants.BINARY_HEADER[1] || _octetBuffer[2] != EncodingConstants.BINARY_HEADER[2] || _octetBuffer[3] != EncodingConstants.BINARY_HEADER[3])
        {
            for(int i = 0; i < EncodingConstants.XML_DECLARATION_VALUES.length; i++)
            {
                _octetBufferLength = EncodingConstants.XML_DECLARATION_VALUES[i].length - _octetBufferOffset;
                ensureOctetBufferSize();
                _octetBufferOffset += _octetBufferLength;
                if(arrayEquals(_octetBuffer, 0, EncodingConstants.XML_DECLARATION_VALUES[i], EncodingConstants.XML_DECLARATION_VALUES[i].length))
                {
                    _octetBufferLength = EncodingConstants.BINARY_HEADER.length;
                    ensureOctetBufferSize();
                    return _octetBuffer[_octetBufferOffset++] == EncodingConstants.BINARY_HEADER[0] && _octetBuffer[_octetBufferOffset++] == EncodingConstants.BINARY_HEADER[1] && _octetBuffer[_octetBufferOffset++] == EncodingConstants.BINARY_HEADER[2] && _octetBuffer[_octetBufferOffset++] == EncodingConstants.BINARY_HEADER[3];
                }
            }

            return false;
        } else
        {
            return true;
        }
    }

    private boolean arrayEquals(byte b1[], int offset, byte b2[], int length)
    {
        for(int i = 0; i < length; i++)
            if(b1[offset + i] != b2[i])
                return false;

        return true;
    }

    public static boolean isFastInfosetDocument(InputStream s)
        throws IOException
    {
        int headerSize = 4;
        byte header[] = new byte[4];
        int readBytesCount = s.read(header);
        return readBytesCount >= 4 && header[0] == EncodingConstants.BINARY_HEADER[0] && header[1] == EncodingConstants.BINARY_HEADER[1] && header[2] == EncodingConstants.BINARY_HEADER[2] && header[3] == EncodingConstants.BINARY_HEADER[3];
    }

    private static final char XML_NAMESPACE_NAME_CHARS[] = "http://www.w3.org/XML/1998/namespace".toCharArray();
    private static final char XMLNS_NAMESPACE_PREFIX_CHARS[] = "xmlns".toCharArray();
    private static final char XMLNS_NAMESPACE_NAME_CHARS[] = "http://www.w3.org/2000/xmlns/".toCharArray();
    public static final String STRING_INTERNING_SYSTEM_PROPERTY = "com.sun.xml.fastinfoset.parser.string-interning";
    public static final String BUFFER_SIZE_SYSTEM_PROPERTY = "com.sun.xml.fastinfoset.parser.buffer-size";
    private static boolean _stringInterningSystemDefault;
    private static int _bufferSizeSystemDefault;
    private boolean _stringInterning;
    private InputStream _s;
    private Map _externalVocabularies;
    protected boolean _parseFragments;
    protected boolean _needForceStreamClose;
    private boolean _vIsInternal;
    protected List _notations;
    protected List _unparsedEntities;
    protected Map _registeredEncodingAlgorithms;
    protected ParserVocabulary _v;
    protected PrefixArray _prefixTable;
    protected QualifiedNameArray _elementNameTable;
    protected QualifiedNameArray _attributeNameTable;
    protected ContiguousCharArrayArray _characterContentChunkTable;
    protected StringArray _attributeValueTable;
    protected int _b;
    protected boolean _terminate;
    protected boolean _doubleTerminate;
    protected boolean _addToTable;
    protected int _integer;
    protected int _identifier;
    protected int _bufferSize;
    protected byte _octetBuffer[];
    protected int _octetBufferStart;
    protected int _octetBufferOffset;
    protected int _octetBufferEnd;
    protected int _octetBufferLength;
    protected char _charBuffer[];
    protected int _charBufferLength;
    protected DuplicateAttributeVerifier _duplicateAttributeVerifier;
    protected static final int NISTRING_STRING = 0;
    protected static final int NISTRING_INDEX = 1;
    protected static final int NISTRING_ENCODING_ALGORITHM = 2;
    protected static final int NISTRING_EMPTY_STRING = 3;
    protected int _prefixIndex;
    protected int _namespaceNameIndex;
    private int _bitsLeftInOctet;
    private char _utf8_highSurrogate;
    private char _utf8_lowSurrogate;

    static 
    {
        _stringInterningSystemDefault = false;
        _bufferSizeSystemDefault = 1024;
        String p = System.getProperty("com.sun.xml.fastinfoset.parser.string-interning", Boolean.toString(_stringInterningSystemDefault));
        _stringInterningSystemDefault = Boolean.valueOf(p).booleanValue();
        p = System.getProperty("com.sun.xml.fastinfoset.parser.buffer-size", Integer.toString(_bufferSizeSystemDefault));
        try
        {
            int i = Integer.valueOf(p).intValue();
            if(i > 0)
                _bufferSizeSystemDefault = i;
        }
        catch(NumberFormatException numberformatexception) { }
    }
}

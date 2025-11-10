// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DOMDocumentParser.java

package com.sun.xml.fastinfoset.dom;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithm;
import com.sun.xml.fastinfoset.algorithm.BuiltInEncodingAlgorithmFactory;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.jvnet.fastinfoset.*;
import org.w3c.dom.*;

public class DOMDocumentParser extends Decoder
{

    public DOMDocumentParser()
    {
        _namespaceAttributes = new Attr[16];
        _namespacePrefixes = new int[16];
    }

    public void parse(Document d, InputStream s)
        throws FastInfosetException, IOException
    {
        _currentNode = _document = d;
        _namespaceAttributesIndex = 0;
        parse(s);
    }

    protected final void parse(InputStream s)
        throws FastInfosetException, IOException
    {
        setInputStream(s);
        parse();
    }

    protected void resetOnError()
    {
        _namespacePrefixesIndex = 0;
        if(_v == null)
            _prefixTable.clearCompletely();
        _duplicateAttributeVerifier.clear();
    }

    protected final void parse()
        throws FastInfosetException, IOException
    {
        try
        {
            reset();
            decodeHeader();
            processDII();
        }
        catch(RuntimeException e)
        {
            resetOnError();
            throw new FastInfosetException(e);
        }
        catch(FastInfosetException e)
        {
            resetOnError();
            throw e;
        }
        catch(IOException e)
        {
            resetOnError();
            throw e;
        }
    }

    protected final void processDII()
        throws FastInfosetException, IOException
    {
        _b = read();
        if(_b > 0)
            processDIIOptionalProperties();
        boolean firstElementHasOccured = false;
        boolean documentTypeDeclarationOccured = false;
        do
        {
            if(_terminate && firstElementHasOccured)
                break;
            _b = read();
            switch(DecoderStateTables.DII(_b))
            {
            case 0: // '\0'
                processEII(_elementNameTable._array[_b], false);
                firstElementHasOccured = true;
                break;

            case 1: // '\001'
                processEII(_elementNameTable._array[_b & 0x1f], true);
                firstElementHasOccured = true;
                break;

            case 2: // '\002'
                processEII(decodeEIIIndexMedium(), (_b & 0x40) > 0);
                firstElementHasOccured = true;
                break;

            case 3: // '\003'
                processEII(decodeEIIIndexLarge(), (_b & 0x40) > 0);
                firstElementHasOccured = true;
                break;

            case 5: // '\005'
                QualifiedName qn = processLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
                _elementNameTable.add(qn);
                processEII(qn, (_b & 0x40) > 0);
                firstElementHasOccured = true;
                break;

            case 4: // '\004'
                processEIIWithNamespaces();
                firstElementHasOccured = true;
                break;

            case 20: // '\024'
                if(documentTypeDeclarationOccured)
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.secondOccurenceOfDTDII"));
                documentTypeDeclarationOccured = true;
                String system_identifier = (_b & 2) <= 0 ? null : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                String public_identifier = (_b & 1) <= 0 ? null : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                for(_b = read(); _b == 225; _b = read())
                    switch(decodeNonIdentifyingStringOnFirstBit())
                    {
                    case 1: // '\001'
                    case 3: // '\003'
                    default:
                        break;

                    case 0: // '\0'
                        if(_addToTable)
                            _v.otherString.add(new CharArray(_charBuffer, 0, _charBufferLength, true));
                        break;

                    case 2: // '\002'
                        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.processingIIWithEncodingAlgorithm"));
                    }

                if((_b & 0xf0) != 240)
                    throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.processingInstructionIIsNotTerminatedCorrectly"));
                if(_b == 255)
                    _terminate = true;
                _notations.clear();
                _unparsedEntities.clear();
                break;

            case 18: // '\022'
                processCommentII();
                break;

            case 19: // '\023'
                processProcessingII();
                break;

            case 23: // '\027'
                _doubleTerminate = true;
                // fall through

            case 22: // '\026'
                _terminate = true;
                break;

            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 16: // '\020'
            case 17: // '\021'
            case 21: // '\025'
            default:
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingDII"));
            }
        } while(true);
        do
        {
            if(_terminate)
                break;
            _b = read();
            switch(DecoderStateTables.DII(_b))
            {
            case 18: // '\022'
                processCommentII();
                break;

            case 19: // '\023'
                processProcessingII();
                break;

            case 23: // '\027'
                _doubleTerminate = true;
                // fall through

            case 22: // '\026'
                _terminate = true;
                break;

            case 20: // '\024'
            case 21: // '\025'
            default:
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingDII"));
            }
        } while(true);
    }

    protected final void processDIIOptionalProperties()
        throws FastInfosetException, IOException
    {
        if(_b == 32)
        {
            decodeInitialVocabulary();
            return;
        }
        if((_b & 0x40) > 0)
            decodeAdditionalData();
        if((_b & 0x20) > 0)
            decodeInitialVocabulary();
        if((_b & 0x10) > 0)
            decodeNotations();
        if((_b & 8) > 0)
            decodeUnparsedEntities();
        if((_b & 4) > 0)
            decodeCharacterEncodingScheme();
        if((_b & 2) > 0)
            read();
        if((_b & 1) > 0)
            decodeVersion();
    }

    protected final void processEII(QualifiedName name, boolean hasAttributes)
        throws FastInfosetException, IOException
    {
        if(_prefixTable._currentInScope[name.prefixIndex] != name.namespaceNameIndex)
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qnameOfEIINotInScope"));
        Node parentCurrentNode = _currentNode;
        _currentNode = _currentElement = createElement(name.namespaceName, name.qName, name.localName);
        if(_namespaceAttributesIndex > 0)
        {
            for(int i = 0; i < _namespaceAttributesIndex; i++)
            {
                _currentElement.setAttributeNode(_namespaceAttributes[i]);
                _namespaceAttributes[i] = null;
            }

            _namespaceAttributesIndex = 0;
        }
        if(hasAttributes)
            processAIIs();
        parentCurrentNode.appendChild(_currentElement);
        do
        {
            if(_terminate)
                break;
            _b = read();
            switch(DecoderStateTables.EII(_b))
            {
            case 0: // '\0'
            {
                processEII(_elementNameTable._array[_b], false);
                break;
            }

            case 1: // '\001'
            {
                processEII(_elementNameTable._array[_b & 0x1f], true);
                break;
            }

            case 2: // '\002'
            {
                processEII(decodeEIIIndexMedium(), (_b & 0x40) > 0);
                break;
            }

            case 3: // '\003'
            {
                processEII(decodeEIIIndexLarge(), (_b & 0x40) > 0);
                break;
            }

            case 5: // '\005'
            {
                QualifiedName qn = processLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
                _elementNameTable.add(qn);
                processEII(qn, (_b & 0x40) > 0);
                break;
            }

            case 4: // '\004'
            {
                processEIIWithNamespaces();
                break;
            }

            case 6: // '\006'
            {
                _octetBufferLength = (_b & 1) + 1;
                appendOrCreateTextData(processUtf8CharacterString());
                break;
            }

            case 7: // '\007'
            {
                _octetBufferLength = read() + 3;
                appendOrCreateTextData(processUtf8CharacterString());
                break;
            }

            case 8: // '\b'
            {
                _octetBufferLength = read() << 24 | read() << 16 | read() << 8 | read();
                _octetBufferLength += 259;
                appendOrCreateTextData(processUtf8CharacterString());
                break;
            }

            case 9: // '\t'
            {
                _octetBufferLength = (_b & 1) + 1;
                String v = decodeUtf16StringAsString();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                appendOrCreateTextData(v);
                break;
            }

            case 10: // '\n'
            {
                _octetBufferLength = read() + 3;
                String v = decodeUtf16StringAsString();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                appendOrCreateTextData(v);
                break;
            }

            case 11: // '\013'
            {
                _octetBufferLength = read() << 24 | read() << 16 | read() << 8 | read();
                _octetBufferLength += 259;
                String v = decodeUtf16StringAsString();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                appendOrCreateTextData(v);
                break;
            }

            case 12: // '\f'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                String v = decodeRestrictedAlphabetAsString();
                if(addToTable)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                appendOrCreateTextData(v);
                break;
            }

            case 13: // '\r'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                String s = convertEncodingAlgorithmDataToCharacters(false);
                if(addToTable)
                    _characterContentChunkTable.add(s.toCharArray(), s.length());
                appendOrCreateTextData(s);
                break;
            }

            case 14: // '\016'
            {
                String s = _characterContentChunkTable.getString(_b & 0xf);
                appendOrCreateTextData(s);
                break;
            }

            case 15: // '\017'
            {
                int index = ((_b & 3) << 8 | read()) + 16;
                String s = _characterContentChunkTable.getString(index);
                appendOrCreateTextData(s);
                break;
            }

            case 16: // '\020'
            {
                int index = (_b & 3) << 16 | read() << 8 | read();
                index += 1040;
                String s = _characterContentChunkTable.getString(index);
                appendOrCreateTextData(s);
                break;
            }

            case 17: // '\021'
            {
                int index = read() << 16 | read() << 8 | read();
                index += 0x40410;
                String s = _characterContentChunkTable.getString(index);
                appendOrCreateTextData(s);
                break;
            }

            case 18: // '\022'
            {
                processCommentII();
                break;
            }

            case 19: // '\023'
            {
                processProcessingII();
                break;
            }

            case 21: // '\025'
            {
                String entity_reference_name = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
                String system_identifier = (_b & 2) <= 0 ? null : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                String public_identifier = (_b & 1) <= 0 ? null : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                break;
            }

            case 23: // '\027'
            {
                _doubleTerminate = true;
                // fall through
            }

            case 22: // '\026'
            {
                _terminate = true;
                break;
            }

            case 20: // '\024'
            default:
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEII"));
            }
            }
        } while(true);
        _terminate = _doubleTerminate;
        _doubleTerminate = false;
        _currentNode = parentCurrentNode;
    }

    private void appendOrCreateTextData(String textData)
    {
        Node lastChild = _currentNode.getLastChild();
        if(lastChild instanceof Text)
            ((Text)lastChild).appendData(textData);
        else
            _currentNode.appendChild(_document.createTextNode(textData));
    }

    private final String processUtf8CharacterString()
        throws FastInfosetException, IOException
    {
        if((_b & 0x10) > 0)
        {
            _characterContentChunkTable.ensureSize(_octetBufferLength);
            int charactersOffset = _characterContentChunkTable._arrayIndex;
            decodeUtf8StringAsCharBuffer(_characterContentChunkTable._array, charactersOffset);
            _characterContentChunkTable.add(_charBufferLength);
            return _characterContentChunkTable.getString(_characterContentChunkTable._cachedIndex);
        } else
        {
            decodeUtf8StringAsCharBuffer();
            return new String(_charBuffer, 0, _charBufferLength);
        }
    }

    protected final void processEIIWithNamespaces()
        throws FastInfosetException, IOException
    {
        boolean hasAttributes = (_b & 0x40) > 0;
        if(++_prefixTable._declarationId == 0x7fffffff)
            _prefixTable.clearDeclarationIds();
        Attr a = null;
        int start = _namespacePrefixesIndex;
        int b;
        for(b = read(); (b & 0xfc) == 204; b = read())
        {
            if(_namespaceAttributesIndex == _namespaceAttributes.length)
            {
                Attr newNamespaceAttributes[] = new Attr[(_namespaceAttributesIndex * 3) / 2 + 1];
                System.arraycopy(_namespaceAttributes, 0, newNamespaceAttributes, 0, _namespaceAttributesIndex);
                _namespaceAttributes = newNamespaceAttributes;
            }
            if(_namespacePrefixesIndex == _namespacePrefixes.length)
            {
                int namespaceAIIs[] = new int[(_namespacePrefixesIndex * 3) / 2 + 1];
                System.arraycopy(_namespacePrefixes, 0, namespaceAIIs, 0, _namespacePrefixesIndex);
                _namespacePrefixes = namespaceAIIs;
            }
            switch(b & 3)
            {
            case 0: // '\0'
            {
                a = createAttribute("http://www.w3.org/2000/xmlns/", "xmlns", "xmlns");
                a.setValue("");
                _prefixIndex = _namespaceNameIndex = _namespacePrefixes[_namespacePrefixesIndex++] = -1;
                break;
            }

            case 1: // '\001'
            {
                a = createAttribute("http://www.w3.org/2000/xmlns/", "xmlns", "xmlns");
                a.setValue(decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(false));
                _prefixIndex = _namespacePrefixes[_namespacePrefixesIndex++] = -1;
                break;
            }

            case 2: // '\002'
            {
                String prefix = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(false);
                a = createAttribute("http://www.w3.org/2000/xmlns/", createQualifiedNameString(prefix), prefix);
                a.setValue("");
                _namespaceNameIndex = -1;
                _namespacePrefixes[_namespacePrefixesIndex++] = _prefixIndex;
                break;
            }

            case 3: // '\003'
            {
                String prefix = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(true);
                a = createAttribute("http://www.w3.org/2000/xmlns/", createQualifiedNameString(prefix), prefix);
                a.setValue(decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(true));
                _namespacePrefixes[_namespacePrefixesIndex++] = _prefixIndex;
                break;
            }
            }
            _prefixTable.pushScope(_prefixIndex, _namespaceNameIndex);
            _namespaceAttributes[_namespaceAttributesIndex++] = a;
        }

        if(b != 240)
            throw new IOException(CommonResourceBundle.getInstance().getString("message.EIInamespaceNameNotTerminatedCorrectly"));
        int end = _namespacePrefixesIndex;
        _b = read();
        switch(DecoderStateTables.EII(_b))
        {
        case 0: // '\0'
            processEII(_elementNameTable._array[_b], hasAttributes);
            break;

        case 2: // '\002'
            processEII(decodeEIIIndexMedium(), hasAttributes);
            break;

        case 3: // '\003'
            processEII(decodeEIIIndexLarge(), hasAttributes);
            break;

        case 5: // '\005'
            QualifiedName qn = processLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
            _elementNameTable.add(qn);
            processEII(qn, hasAttributes);
            break;

        case 1: // '\001'
        case 4: // '\004'
        default:
            throw new IOException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEIIAfterAIIs"));
        }
        for(int i = start; i < end; i++)
            _prefixTable.popScope(_namespacePrefixes[i]);

        _namespacePrefixesIndex = start;
    }

    protected final QualifiedName processLiteralQualifiedName(int state, QualifiedName q)
        throws FastInfosetException, IOException
    {
        if(q == null)
            q = new QualifiedName();
        switch(state)
        {
        case 0: // '\0'
            return q.set(null, null, decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, -1, _identifier, null);

        case 1: // '\001'
            return q.set(null, decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(false), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, _namespaceNameIndex, _identifier, null);

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qNameMissingNamespaceName"));

        case 3: // '\003'
            return q.set(decodeIdentifyingNonEmptyStringIndexOnFirstBitAsPrefix(true), decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(true), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), _prefixIndex, _namespaceNameIndex, _identifier, _charBuffer);
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingEII"));
    }

    protected final QualifiedName processLiteralQualifiedName(int state)
        throws FastInfosetException, IOException
    {
        switch(state)
        {
        case 0: // '\0'
            return new QualifiedName(null, null, decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, -1, _identifier, null);

        case 1: // '\001'
            return new QualifiedName(null, decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(false), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), -1, _namespaceNameIndex, _identifier, null);

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qNameMissingNamespaceName"));

        case 3: // '\003'
            return new QualifiedName(decodeIdentifyingNonEmptyStringIndexOnFirstBitAsPrefix(true), decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(true), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), _prefixIndex, _namespaceNameIndex, _identifier, _charBuffer);
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingEII"));
    }

    protected final void processAIIs()
        throws FastInfosetException, IOException
    {
        if(++_duplicateAttributeVerifier._currentIteration == 0x7fffffff)
            _duplicateAttributeVerifier.clear();
        do
        {
            int b = read();
            QualifiedName name;
            switch(DecoderStateTables.AII(b))
            {
            case 0: // '\0'
            {
                name = _attributeNameTable._array[b];
                break;
            }

            case 1: // '\001'
            {
                int i = ((b & 0x1f) << 8 | read()) + 64;
                name = _attributeNameTable._array[i];
                break;
            }

            case 2: // '\002'
            {
                int i = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
                name = _attributeNameTable._array[i];
                break;
            }

            case 3: // '\003'
            {
                name = processLiteralQualifiedName(b & 3, _attributeNameTable.getNext());
                name.createAttributeValues(256);
                _attributeNameTable.add(name);
                break;
            }

            case 5: // '\005'
            {
                _doubleTerminate = true;
                // fall through
            }

            case 4: // '\004'
            {
                _terminate = true;
                continue;
            }

            default:
            {
                throw new IOException(CommonResourceBundle.getInstance().getString("message.decodingAIIs"));
            }
            }
            if(name.prefixIndex > 0 && _prefixTable._currentInScope[name.prefixIndex] != name.namespaceNameIndex)
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.AIIqNameNotInScope"));
            _duplicateAttributeVerifier.checkForDuplicateAttribute(name.attributeHash, name.attributeId);
            Attr a = createAttribute(name.namespaceName, name.qName, name.localName);
            b = read();
            switch(DecoderStateTables.NISTRING(b))
            {
            case 0: // '\0'
            {
                boolean addToTable = (b & 0x40) > 0;
                _octetBufferLength = (b & 7) + 1;
                String value = decodeUtf8StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 1: // '\001'
            {
                boolean addToTable = (b & 0x40) > 0;
                _octetBufferLength = read() + 9;
                String value = decodeUtf8StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 2: // '\002'
            {
                boolean addToTable = (b & 0x40) > 0;
                int length = read() << 24 | read() << 16 | read() << 8 | read();
                _octetBufferLength = length + 265;
                String value = decodeUtf8StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 3: // '\003'
            {
                boolean addToTable = (b & 0x40) > 0;
                _octetBufferLength = (b & 7) + 1;
                String value = decodeUtf16StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 4: // '\004'
            {
                boolean addToTable = (b & 0x40) > 0;
                _octetBufferLength = read() + 9;
                String value = decodeUtf16StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 5: // '\005'
            {
                boolean addToTable = (b & 0x40) > 0;
                int length = read() << 24 | read() << 16 | read() << 8 | read();
                _octetBufferLength = length + 265;
                String value = decodeUtf16StringAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 6: // '\006'
            {
                boolean addToTable = (b & 0x40) > 0;
                _identifier = (b & 0xf) << 4;
                b = read();
                _identifier |= (b & 0xf0) >> 4;
                decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(b);
                String value = decodeRestrictedAlphabetAsString();
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 7: // '\007'
            {
                boolean addToTable = (b & 0x40) > 0;
                _identifier = (b & 0xf) << 4;
                b = read();
                _identifier |= (b & 0xf0) >> 4;
                decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(b);
                String value = convertEncodingAlgorithmDataToCharacters(true);
                if(addToTable)
                    _attributeValueTable.add(value);
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 8: // '\b'
            {
                String value = _attributeValueTable._array[b & 0x3f];
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 9: // '\t'
            {
                int index = ((b & 0x1f) << 8 | read()) + 64;
                String value = _attributeValueTable._array[index];
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 10: // '\n'
            {
                int index = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
                String value = _attributeValueTable._array[index];
                a.setValue(value);
                _currentElement.setAttributeNode(a);
                break;
            }

            case 11: // '\013'
            {
                a.setValue("");
                _currentElement.setAttributeNode(a);
                break;
            }

            default:
            {
                throw new IOException(CommonResourceBundle.getInstance().getString("message.decodingAIIValue"));
            }
            }
        } while(!_terminate);
        _duplicateAttributeVerifier._poolCurrent = _duplicateAttributeVerifier._poolHead;
        _terminate = _doubleTerminate;
        _doubleTerminate = false;
    }

    protected final void processCommentII()
        throws FastInfosetException, IOException
    {
        switch(decodeNonIdentifyingStringOnFirstBit())
        {
        default:
            break;

        case 0: // '\0'
        {
            String s = new String(_charBuffer, 0, _charBufferLength);
            if(_addToTable)
                _v.otherString.add(new CharArrayString(s, false));
            _currentNode.appendChild(_document.createComment(s));
            break;
        }

        case 2: // '\002'
        {
            throw new IOException(CommonResourceBundle.getInstance().getString("message.commentIIAlgorithmNotSupported"));
        }

        case 1: // '\001'
        {
            String s = _v.otherString.get(_integer).toString();
            _currentNode.appendChild(_document.createComment(s));
            break;
        }

        case 3: // '\003'
        {
            _currentNode.appendChild(_document.createComment(""));
            break;
        }
        }
    }

    protected final void processProcessingII()
        throws FastInfosetException, IOException
    {
        String target = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
        switch(decodeNonIdentifyingStringOnFirstBit())
        {
        default:
            break;

        case 0: // '\0'
        {
            String data = new String(_charBuffer, 0, _charBufferLength);
            if(_addToTable)
                _v.otherString.add(new CharArrayString(data, false));
            _currentNode.appendChild(_document.createProcessingInstruction(target, data));
            break;
        }

        case 2: // '\002'
        {
            throw new IOException(CommonResourceBundle.getInstance().getString("message.processingIIWithEncodingAlgorithm"));
        }

        case 1: // '\001'
        {
            String data = _v.otherString.get(_integer).toString();
            _currentNode.appendChild(_document.createProcessingInstruction(target, data));
            break;
        }

        case 3: // '\003'
        {
            _currentNode.appendChild(_document.createProcessingInstruction(target, ""));
            break;
        }
        }
    }

    protected Element createElement(String namespaceName, String qName, String localName)
    {
        return _document.createElementNS(namespaceName, qName);
    }

    protected Attr createAttribute(String namespaceName, String qName, String localName)
    {
        return _document.createAttributeNS(namespaceName, qName);
    }

    protected String convertEncodingAlgorithmDataToCharacters(boolean isAttributeValue)
        throws FastInfosetException, IOException
    {
        StringBuffer buffer = new StringBuffer();
        if(_identifier < 9)
        {
            Object array = BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier).decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
            BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier).convertToCharacters(array, buffer);
        } else
        {
            if(_identifier == 9)
                if(!isAttributeValue)
                {
                    _octetBufferOffset -= _octetBufferLength;
                    return decodeUtf8StringAsString();
                } else
                {
                    throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.CDATAAlgorithmNotSupported"));
                }
            if(_identifier >= 32)
            {
                String URI = _v.encodingAlgorithm.get(_identifier - 32);
                EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
                if(ea != null)
                {
                    Object data = ea.decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
                    ea.convertToCharacters(data, buffer);
                } else
                {
                    throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.algorithmDataCannotBeReported"));
                }
            }
        }
        return buffer.toString();
    }

    protected Document _document;
    protected Node _currentNode;
    protected Element _currentElement;
    protected Attr _namespaceAttributes[];
    protected int _namespaceAttributesIndex;
    protected int _namespacePrefixes[];
    protected int _namespacePrefixesIndex;
}

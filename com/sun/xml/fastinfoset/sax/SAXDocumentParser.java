// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SAXDocumentParser.java

package com.sun.xml.fastinfoset.sax;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.algorithm.*;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jvnet.fastinfoset.*;
import org.jvnet.fastinfoset.sax.*;
import org.xml.sax.*;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package com.sun.xml.fastinfoset.sax:
//            AttributesHolder, Features, Properties, SystemIdResolver

public class SAXDocumentParser extends Decoder
    implements FastInfosetReader
{
    private static final class DeclHandlerImpl
        implements DeclHandler
    {

        public void elementDecl(String s, String s1)
            throws SAXException
        {
        }

        public void attributeDecl(String s, String s1, String s2, String s3, String s4)
            throws SAXException
        {
        }

        public void internalEntityDecl(String s, String s1)
            throws SAXException
        {
        }

        public void externalEntityDecl(String s, String s1, String s2)
            throws SAXException
        {
        }

        private DeclHandlerImpl()
        {
        }

    }

    private static final class LexicalHandlerImpl
        implements LexicalHandler
    {

        public void comment(char ac[], int i, int j)
        {
        }

        public void startDTD(String s, String s1, String s2)
        {
        }

        public void endDTD()
        {
        }

        public void startEntity(String s)
        {
        }

        public void endEntity(String s)
        {
        }

        public void startCDATA()
        {
        }

        public void endCDATA()
        {
        }

        private LexicalHandlerImpl()
        {
        }

    }


    public SAXDocumentParser()
    {
        _namespacePrefixesFeature = false;
        builtInAlgorithmState = new BuiltInEncodingAlgorithmState();
        _namespacePrefixes = new int[16];
        _clearAttributes = false;
        DefaultHandler handler = new DefaultHandler();
        _attributes = new AttributesHolder(_registeredEncodingAlgorithms);
        _entityResolver = handler;
        _dtdHandler = handler;
        _contentHandler = handler;
        _errorHandler = handler;
        _lexicalHandler = new LexicalHandlerImpl();
        _declHandler = new DeclHandlerImpl();
    }

    protected void resetOnError()
    {
        _clearAttributes = false;
        _attributes.clear();
        _namespacePrefixesIndex = 0;
        if(_v != null)
            _v.prefix.clearCompletely();
        _duplicateAttributeVerifier.clear();
    }

    public boolean getFeature(String name)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(name.equals("http://xml.org/sax/features/namespaces"))
            return true;
        if(name.equals("http://xml.org/sax/features/namespace-prefixes"))
            return _namespacePrefixesFeature;
        if(name.equals("http://xml.org/sax/features/string-interning") || name.equals("http://jvnet.org/fastinfoset/parser/properties/string-interning"))
            return getStringInterning();
        else
            throw new SAXNotRecognizedException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.featureNotSupported")).append(name).toString());
    }

    public void setFeature(String name, boolean value)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(name.equals("http://xml.org/sax/features/namespaces"))
        {
            if(!value)
                throw new SAXNotSupportedException((new StringBuilder()).append(name).append(":").append(value).toString());
        } else
        if(name.equals("http://xml.org/sax/features/namespace-prefixes"))
            _namespacePrefixesFeature = value;
        else
        if(name.equals("http://xml.org/sax/features/string-interning") || name.equals("http://jvnet.org/fastinfoset/parser/properties/string-interning"))
            setStringInterning(value);
        else
            throw new SAXNotRecognizedException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.featureNotSupported")).append(name).toString());
    }

    public Object getProperty(String name)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(name.equals("http://xml.org/sax/properties/lexical-handler"))
            return getLexicalHandler();
        if(name.equals("http://xml.org/sax/properties/declaration-handler"))
            return getDeclHandler();
        if(name.equals("http://jvnet.org/fastinfoset/parser/properties/external-vocabularies"))
            return getExternalVocabularies();
        if(name.equals("http://jvnet.org/fastinfoset/parser/properties/registered-encoding-algorithms"))
            return getRegisteredEncodingAlgorithms();
        if(name.equals("http://jvnet.org/fastinfoset/sax/properties/encoding-algorithm-content-handler"))
            return getEncodingAlgorithmContentHandler();
        if(name.equals("http://jvnet.org/fastinfoset/sax/properties/primitive-type-content-handler"))
            return getPrimitiveTypeContentHandler();
        else
            throw new SAXNotRecognizedException(CommonResourceBundle.getInstance().getString("message.propertyNotRecognized", new Object[] {
                name
            }));
    }

    public void setProperty(String name, Object value)
        throws SAXNotRecognizedException, SAXNotSupportedException
    {
        if(name.equals("http://xml.org/sax/properties/lexical-handler"))
        {
            if(value instanceof LexicalHandler)
                setLexicalHandler((LexicalHandler)value);
            else
                throw new SAXNotSupportedException("http://xml.org/sax/properties/lexical-handler");
        } else
        if(name.equals("http://xml.org/sax/properties/declaration-handler"))
        {
            if(value instanceof DeclHandler)
                setDeclHandler((DeclHandler)value);
            else
                throw new SAXNotSupportedException("http://xml.org/sax/properties/lexical-handler");
        } else
        if(name.equals("http://jvnet.org/fastinfoset/parser/properties/external-vocabularies"))
        {
            if(value instanceof Map)
                setExternalVocabularies((Map)value);
            else
                throw new SAXNotSupportedException("http://jvnet.org/fastinfoset/parser/properties/external-vocabularies");
        } else
        if(name.equals("http://jvnet.org/fastinfoset/parser/properties/registered-encoding-algorithms"))
        {
            if(value instanceof Map)
                setRegisteredEncodingAlgorithms((Map)value);
            else
                throw new SAXNotSupportedException("http://jvnet.org/fastinfoset/parser/properties/registered-encoding-algorithms");
        } else
        if(name.equals("http://jvnet.org/fastinfoset/sax/properties/encoding-algorithm-content-handler"))
        {
            if(value instanceof EncodingAlgorithmContentHandler)
                setEncodingAlgorithmContentHandler((EncodingAlgorithmContentHandler)value);
            else
                throw new SAXNotSupportedException("http://jvnet.org/fastinfoset/sax/properties/encoding-algorithm-content-handler");
        } else
        if(name.equals("http://jvnet.org/fastinfoset/sax/properties/primitive-type-content-handler"))
        {
            if(value instanceof PrimitiveTypeContentHandler)
                setPrimitiveTypeContentHandler((PrimitiveTypeContentHandler)value);
            else
                throw new SAXNotSupportedException("http://jvnet.org/fastinfoset/sax/properties/primitive-type-content-handler");
        } else
        if(name.equals("http://jvnet.org/fastinfoset/parser/properties/buffer-size"))
        {
            if(value instanceof Integer)
                setBufferSize(((Integer)value).intValue());
            else
                throw new SAXNotSupportedException("http://jvnet.org/fastinfoset/parser/properties/buffer-size");
        } else
        {
            throw new SAXNotRecognizedException(CommonResourceBundle.getInstance().getString("message.propertyNotRecognized", new Object[] {
                name
            }));
        }
    }

    public void setEntityResolver(EntityResolver resolver)
    {
        _entityResolver = resolver;
    }

    public EntityResolver getEntityResolver()
    {
        return _entityResolver;
    }

    public void setDTDHandler(DTDHandler handler)
    {
        _dtdHandler = handler;
    }

    public DTDHandler getDTDHandler()
    {
        return _dtdHandler;
    }

    public void setContentHandler(ContentHandler handler)
    {
        _contentHandler = handler;
    }

    public ContentHandler getContentHandler()
    {
        return _contentHandler;
    }

    public void setErrorHandler(ErrorHandler handler)
    {
        _errorHandler = handler;
    }

    public ErrorHandler getErrorHandler()
    {
        return _errorHandler;
    }

    public void parse(InputSource input)
        throws IOException, SAXException
    {
        try
        {
            InputStream s = input.getByteStream();
            if(s == null)
            {
                String systemId = input.getSystemId();
                if(systemId == null)
                    throw new SAXException(CommonResourceBundle.getInstance().getString("message.inputSource"));
                parse(systemId);
            } else
            {
                parse(s);
            }
        }
        catch(FastInfosetException e)
        {
            logger.log(Level.FINE, "parsing error", e);
            throw new SAXException(e);
        }
    }

    public void parse(String systemId)
        throws IOException, SAXException
    {
        try
        {
            systemId = SystemIdResolver.getAbsoluteURI(systemId);
            parse((new URL(systemId)).openStream());
        }
        catch(FastInfosetException e)
        {
            logger.log(Level.FINE, "parsing error", e);
            throw new SAXException(e);
        }
    }

    public final void parse(InputStream s)
        throws IOException, FastInfosetException, SAXException
    {
        setInputStream(s);
        parse();
    }

    public void setLexicalHandler(LexicalHandler handler)
    {
        _lexicalHandler = handler;
    }

    public LexicalHandler getLexicalHandler()
    {
        return _lexicalHandler;
    }

    public void setDeclHandler(DeclHandler handler)
    {
        _declHandler = handler;
    }

    public DeclHandler getDeclHandler()
    {
        return _declHandler;
    }

    public void setEncodingAlgorithmContentHandler(EncodingAlgorithmContentHandler handler)
    {
        _algorithmHandler = handler;
    }

    public EncodingAlgorithmContentHandler getEncodingAlgorithmContentHandler()
    {
        return _algorithmHandler;
    }

    public void setPrimitiveTypeContentHandler(PrimitiveTypeContentHandler handler)
    {
        _primitiveHandler = handler;
    }

    public PrimitiveTypeContentHandler getPrimitiveTypeContentHandler()
    {
        return _primitiveHandler;
    }

    public final void parse()
        throws FastInfosetException, IOException
    {
        if(_octetBuffer.length < _bufferSize)
            _octetBuffer = new byte[_bufferSize];
        try
        {
            reset();
            decodeHeader();
            if(_parseFragments)
                processDIIFragment();
            else
                processDII();
        }
        catch(RuntimeException e)
        {
            try
            {
                _errorHandler.fatalError(new SAXParseException(e.getClass().getName(), null, e));
            }
            catch(Exception exception) { }
            resetOnError();
            throw new FastInfosetException(e);
        }
        catch(FastInfosetException e)
        {
            try
            {
                _errorHandler.fatalError(new SAXParseException(e.getClass().getName(), null, e));
            }
            catch(Exception exception1) { }
            resetOnError();
            throw e;
        }
        catch(IOException e)
        {
            try
            {
                _errorHandler.fatalError(new SAXParseException(e.getClass().getName(), null, e));
            }
            catch(Exception exception2) { }
            resetOnError();
            throw e;
        }
    }

    protected final void processDII()
        throws FastInfosetException, IOException
    {
        try
        {
            _contentHandler.startDocument();
        }
        catch(SAXException e)
        {
            throw new FastInfosetException("processDII", e);
        }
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
                QualifiedName qn = decodeLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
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
                String system_identifier = (_b & 2) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                String public_identifier = (_b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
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
                if(_notations != null)
                    _notations.clear();
                if(_unparsedEntities != null)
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
        try
        {
            _contentHandler.endDocument();
        }
        catch(SAXException e)
        {
            throw new FastInfosetException("processDII", e);
        }
    }

    protected final void processDIIFragment()
        throws FastInfosetException, IOException
    {
        try
        {
            _contentHandler.startDocument();
        }
        catch(SAXException e)
        {
            throw new FastInfosetException("processDII", e);
        }
        _b = read();
        if(_b > 0)
            processDIIOptionalProperties();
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
                QualifiedName qn = decodeLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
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
                processUtf8CharacterString();
                break;
            }

            case 7: // '\007'
            {
                _octetBufferLength = read() + 3;
                processUtf8CharacterString();
                break;
            }

            case 8: // '\b'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
                processUtf8CharacterString();
                break;
            }

            case 9: // '\t'
            {
                _octetBufferLength = (_b & 1) + 1;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 10: // '\n'
            {
                _octetBufferLength = read() + 3;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 11: // '\013'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 12: // '\f'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                decodeRestrictedAlphabetAsCharBuffer();
                if(addToTable)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 13: // '\r'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                processCIIEncodingAlgorithm(addToTable);
                break;
            }

            case 14: // '\016'
            {
                int index = _b & 0xf;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 15: // '\017'
            {
                int index = ((_b & 3) << 8 | read()) + 16;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 16: // '\020'
            {
                int index = ((_b & 3) << 16 | read() << 8 | read()) + 1040;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 17: // '\021'
            {
                int index = (read() << 16 | read() << 8 | read()) + 0x40410;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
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
                String system_identifier = (_b & 2) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                String public_identifier = (_b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                try
                {
                    _contentHandler.skippedEntity(entity_reference_name);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processUnexpandedEntityReferenceII", e);
                }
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
        try
        {
            _contentHandler.endDocument();
        }
        catch(SAXException e)
        {
            throw new FastInfosetException("processDII", e);
        }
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
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qNameOfEIINotInScope"));
        if(hasAttributes)
            processAIIs();
        try
        {
            _contentHandler.startElement(name.namespaceName, name.localName, name.qName, _attributes);
        }
        catch(SAXException e)
        {
            logger.log(Level.FINE, "processEII error", e);
            throw new FastInfosetException("processEII", e);
        }
        if(_clearAttributes)
        {
            _attributes.clear();
            _clearAttributes = false;
        }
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
                QualifiedName qn = decodeLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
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
                processUtf8CharacterString();
                break;
            }

            case 7: // '\007'
            {
                _octetBufferLength = read() + 3;
                processUtf8CharacterString();
                break;
            }

            case 8: // '\b'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
                processUtf8CharacterString();
                break;
            }

            case 9: // '\t'
            {
                _octetBufferLength = (_b & 1) + 1;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 10: // '\n'
            {
                _octetBufferLength = read() + 3;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 11: // '\013'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
                decodeUtf16StringAsCharBuffer();
                if((_b & 0x10) > 0)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 12: // '\f'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                decodeRestrictedAlphabetAsCharBuffer();
                if(addToTable)
                    _characterContentChunkTable.add(_charBuffer, _charBufferLength);
                try
                {
                    _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 13: // '\r'
            {
                boolean addToTable = (_b & 0x10) > 0;
                _identifier = (_b & 2) << 6;
                _b = read();
                _identifier |= (_b & 0xfc) >> 2;
                decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(_b);
                processCIIEncodingAlgorithm(addToTable);
                break;
            }

            case 14: // '\016'
            {
                int index = _b & 0xf;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 15: // '\017'
            {
                int index = ((_b & 3) << 8 | read()) + 16;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 16: // '\020'
            {
                int index = ((_b & 3) << 16 | read() << 8 | read()) + 1040;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
                break;
            }

            case 17: // '\021'
            {
                int index = (read() << 16 | read() << 8 | read()) + 0x40410;
                try
                {
                    _contentHandler.characters(_characterContentChunkTable._array, _characterContentChunkTable._offset[index], _characterContentChunkTable._length[index]);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processCII", e);
                }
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
                String system_identifier = (_b & 2) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                String public_identifier = (_b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
                try
                {
                    _contentHandler.skippedEntity(entity_reference_name);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException("processUnexpandedEntityReferenceII", e);
                }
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
        try
        {
            _contentHandler.endElement(name.namespaceName, name.localName, name.qName);
        }
        catch(SAXException e)
        {
            throw new FastInfosetException("processEII", e);
        }
    }

    private final void processUtf8CharacterString()
        throws FastInfosetException, IOException
    {
        if((_b & 0x10) > 0)
        {
            _characterContentChunkTable.ensureSize(_octetBufferLength);
            int charactersOffset = _characterContentChunkTable._arrayIndex;
            decodeUtf8StringAsCharBuffer(_characterContentChunkTable._array, charactersOffset);
            _characterContentChunkTable.add(_charBufferLength);
            try
            {
                _contentHandler.characters(_characterContentChunkTable._array, charactersOffset, _charBufferLength);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processCII", e);
            }
        } else
        {
            decodeUtf8StringAsCharBuffer();
            try
            {
                _contentHandler.characters(_charBuffer, 0, _charBufferLength);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processCII", e);
            }
        }
    }

    protected final void processEIIWithNamespaces()
        throws FastInfosetException, IOException
    {
        boolean hasAttributes = (_b & 0x40) > 0;
        _clearAttributes = _namespacePrefixesFeature;
        if(++_prefixTable._declarationId == 0x7fffffff)
            _prefixTable.clearDeclarationIds();
        String prefix = "";
        String namespaceName = "";
        int start = _namespacePrefixesIndex;
        int b;
        for(b = read(); (b & 0xfc) == 204; b = read())
        {
            if(_namespacePrefixesIndex == _namespacePrefixes.length)
            {
                int namespaceAIIs[] = new int[(_namespacePrefixesIndex * 3) / 2 + 1];
                System.arraycopy(_namespacePrefixes, 0, namespaceAIIs, 0, _namespacePrefixesIndex);
                _namespacePrefixes = namespaceAIIs;
            }
            switch(b & 3)
            {
            case 0: // '\0'
                prefix = namespaceName = "";
                _namespaceNameIndex = _prefixIndex = _namespacePrefixes[_namespacePrefixesIndex++] = -1;
                break;

            case 1: // '\001'
                prefix = "";
                namespaceName = decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(false);
                _prefixIndex = _namespacePrefixes[_namespacePrefixesIndex++] = -1;
                break;

            case 2: // '\002'
                prefix = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(false);
                namespaceName = "";
                _namespaceNameIndex = -1;
                _namespacePrefixes[_namespacePrefixesIndex++] = _prefixIndex;
                break;

            case 3: // '\003'
                prefix = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(true);
                namespaceName = decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(true);
                _namespacePrefixes[_namespacePrefixesIndex++] = _prefixIndex;
                break;
            }
            _prefixTable.pushScope(_prefixIndex, _namespaceNameIndex);
            if(_namespacePrefixesFeature)
                if(prefix != "")
                    _attributes.addAttribute(new QualifiedName("xmlns", "http://www.w3.org/2000/xmlns/", prefix), namespaceName);
                else
                    _attributes.addAttribute(EncodingConstants.DEFAULT_NAMESPACE_DECLARATION, namespaceName);
            try
            {
                _contentHandler.startPrefixMapping(prefix, namespaceName);
            }
            catch(SAXException e)
            {
                throw new IOException("processStartNamespaceAII");
            }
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
            QualifiedName qn = decodeLiteralQualifiedName(_b & 3, _elementNameTable.getNext());
            _elementNameTable.add(qn);
            processEII(qn, hasAttributes);
            break;

        case 1: // '\001'
        case 4: // '\004'
        default:
            throw new IOException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEIIAfterAIIs"));
        }
        try
        {
            for(int i = end - 1; i >= start; i--)
            {
                int prefixIndex = _namespacePrefixes[i];
                _prefixTable.popScope(prefixIndex);
                prefix = prefixIndex <= 0 ? prefixIndex != -1 ? "xml" : "" : _prefixTable.get(prefixIndex - 1);
                _contentHandler.endPrefixMapping(prefix);
            }

            _namespacePrefixesIndex = start;
        }
        catch(SAXException e)
        {
            throw new IOException("processStartNamespaceAII");
        }
    }

    protected final void processAIIs()
        throws FastInfosetException, IOException
    {
        _clearAttributes = true;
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
                name = decodeLiteralQualifiedName(b & 3, _attributeNameTable.getNext());
                DuplicateAttributeVerifier _tmp = _duplicateAttributeVerifier;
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
            b = read();
            switch(DecoderStateTables.NISTRING(b))
            {
            case 0: // '\0'
            {
                _octetBufferLength = (b & 7) + 1;
                String value = decodeUtf8StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
                break;
            }

            case 1: // '\001'
            {
                _octetBufferLength = read() + 9;
                String value = decodeUtf8StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
                break;
            }

            case 2: // '\002'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 265;
                String value = decodeUtf8StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
                break;
            }

            case 3: // '\003'
            {
                _octetBufferLength = (b & 7) + 1;
                String value = decodeUtf16StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
                break;
            }

            case 4: // '\004'
            {
                _octetBufferLength = read() + 9;
                String value = decodeUtf16StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
                break;
            }

            case 5: // '\005'
            {
                _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 265;
                String value = decodeUtf16StringAsString();
                if((b & 0x40) > 0)
                    _attributeValueTable.add(value);
                _attributes.addAttribute(name, value);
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
                _attributes.addAttribute(name, value);
                break;
            }

            case 7: // '\007'
            {
                boolean addToTable = (b & 0x40) > 0;
                _identifier = (b & 0xf) << 4;
                b = read();
                _identifier |= (b & 0xf0) >> 4;
                decodeOctetsOnFifthBitOfNonIdentifyingStringOnFirstBit(b);
                processAIIEncodingAlgorithm(name, addToTable);
                break;
            }

            case 8: // '\b'
            {
                _attributes.addAttribute(name, _attributeValueTable._array[b & 0x3f]);
                break;
            }

            case 9: // '\t'
            {
                int index = ((b & 0x1f) << 8 | read()) + 64;
                _attributes.addAttribute(name, _attributeValueTable._array[index]);
                break;
            }

            case 10: // '\n'
            {
                int index = ((b & 0xf) << 16 | read() << 8 | read()) + 8256;
                _attributes.addAttribute(name, _attributeValueTable._array[index]);
                break;
            }

            case 11: // '\013'
            {
                _attributes.addAttribute(name, "");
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
            if(_addToTable)
                _v.otherString.add(new CharArray(_charBuffer, 0, _charBufferLength, true));
            try
            {
                _lexicalHandler.comment(_charBuffer, 0, _charBufferLength);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processCommentII", e);
            }
            break;

        case 2: // '\002'
            throw new IOException(CommonResourceBundle.getInstance().getString("message.commentIIAlgorithmNotSupported"));

        case 1: // '\001'
            CharArray ca = _v.otherString.get(_integer);
            try
            {
                _lexicalHandler.comment(ca.ch, ca.start, ca.length);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processCommentII", e);
            }
            break;

        case 3: // '\003'
            try
            {
                _lexicalHandler.comment(_charBuffer, 0, 0);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processCommentII", e);
            }
            break;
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
            String data = new String(_charBuffer, 0, _charBufferLength);
            if(_addToTable)
                _v.otherString.add(new CharArrayString(data));
            try
            {
                _contentHandler.processingInstruction(target, data);
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processProcessingII", e);
            }
            break;

        case 2: // '\002'
            throw new IOException(CommonResourceBundle.getInstance().getString("message.processingIIWithEncodingAlgorithm"));

        case 1: // '\001'
            try
            {
                _contentHandler.processingInstruction(target, _v.otherString.get(_integer).toString());
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processProcessingII", e);
            }
            break;

        case 3: // '\003'
            try
            {
                _contentHandler.processingInstruction(target, "");
            }
            catch(SAXException e)
            {
                throw new FastInfosetException("processProcessingII", e);
            }
            break;
        }
    }

    protected final void processCIIEncodingAlgorithm(boolean addToTable)
        throws FastInfosetException, IOException
    {
        if(_identifier < 9)
        {
            if(_primitiveHandler != null)
                processCIIBuiltInEncodingAlgorithmAsPrimitive();
            else
            if(_algorithmHandler != null)
            {
                Object array = processBuiltInEncodingAlgorithmAsObject();
                try
                {
                    _algorithmHandler.object(null, _identifier, array);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException(e);
                }
            } else
            {
                StringBuffer buffer = new StringBuffer();
                processBuiltInEncodingAlgorithmAsCharacters(buffer);
                try
                {
                    _contentHandler.characters(buffer.toString().toCharArray(), 0, buffer.length());
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException(e);
                }
            }
            if(addToTable)
            {
                StringBuffer buffer = new StringBuffer();
                processBuiltInEncodingAlgorithmAsCharacters(buffer);
                _characterContentChunkTable.add(buffer.toString().toCharArray(), buffer.length());
            }
        } else
        if(_identifier == 9)
        {
            _octetBufferOffset -= _octetBufferLength;
            decodeUtf8StringIntoCharBuffer();
            try
            {
                _lexicalHandler.startCDATA();
                _contentHandler.characters(_charBuffer, 0, _charBufferLength);
                _lexicalHandler.endCDATA();
            }
            catch(SAXException e)
            {
                throw new FastInfosetException(e);
            }
            if(addToTable)
                _characterContentChunkTable.add(_charBuffer, _charBufferLength);
        } else
        if(_identifier >= 32 && _algorithmHandler != null)
        {
            String URI = _v.encodingAlgorithm.get(_identifier - 32);
            if(URI == null)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.URINotPresent", new Object[] {
                    Integer.valueOf(_identifier)
                }));
            EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
            if(ea != null)
            {
                Object data = ea.decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
                try
                {
                    _algorithmHandler.object(URI, _identifier, data);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException(e);
                }
            } else
            {
                try
                {
                    _algorithmHandler.octets(URI, _identifier, _octetBuffer, _octetBufferStart, _octetBufferLength);
                }
                catch(SAXException e)
                {
                    throw new FastInfosetException(e);
                }
            }
            if(addToTable)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.addToTableNotSupported"));
        } else
        if(_identifier >= 32)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.algorithmDataCannotBeReported"));
        else
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
    }

    protected final void processCIIBuiltInEncodingAlgorithmAsPrimitive()
        throws FastInfosetException, IOException
    {
        try
        {
            switch(_identifier)
            {
            case 0: // '\0'
            case 1: // '\001'
            {
                _primitiveHandler.bytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
                break;
            }

            case 2: // '\002'
            {
                int length = BuiltInEncodingAlgorithmFactory.shortEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.shortArray.length)
                {
                    short array[] = new short[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.shortArray, 0, array, 0, builtInAlgorithmState.shortArray.length);
                    builtInAlgorithmState.shortArray = array;
                }
                BuiltInEncodingAlgorithmFactory.shortEncodingAlgorithm.decodeFromBytesToShortArray(builtInAlgorithmState.shortArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.shorts(builtInAlgorithmState.shortArray, 0, length);
                break;
            }

            case 3: // '\003'
            {
                int length = BuiltInEncodingAlgorithmFactory.intEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.intArray.length)
                {
                    int array[] = new int[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.intArray, 0, array, 0, builtInAlgorithmState.intArray.length);
                    builtInAlgorithmState.intArray = array;
                }
                BuiltInEncodingAlgorithmFactory.intEncodingAlgorithm.decodeFromBytesToIntArray(builtInAlgorithmState.intArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.ints(builtInAlgorithmState.intArray, 0, length);
                break;
            }

            case 4: // '\004'
            {
                int length = BuiltInEncodingAlgorithmFactory.longEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.longArray.length)
                {
                    long array[] = new long[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.longArray, 0, array, 0, builtInAlgorithmState.longArray.length);
                    builtInAlgorithmState.longArray = array;
                }
                BuiltInEncodingAlgorithmFactory.longEncodingAlgorithm.decodeFromBytesToLongArray(builtInAlgorithmState.longArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.longs(builtInAlgorithmState.longArray, 0, length);
                break;
            }

            case 5: // '\005'
            {
                int length = BuiltInEncodingAlgorithmFactory.booleanEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength, _octetBuffer[_octetBufferStart] & 0xff);
                if(length > builtInAlgorithmState.booleanArray.length)
                {
                    boolean array[] = new boolean[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.booleanArray, 0, array, 0, builtInAlgorithmState.booleanArray.length);
                    builtInAlgorithmState.booleanArray = array;
                }
                BuiltInEncodingAlgorithmFactory.booleanEncodingAlgorithm.decodeFromBytesToBooleanArray(builtInAlgorithmState.booleanArray, 0, length, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.booleans(builtInAlgorithmState.booleanArray, 0, length);
                break;
            }

            case 6: // '\006'
            {
                int length = BuiltInEncodingAlgorithmFactory.floatEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.floatArray.length)
                {
                    float array[] = new float[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.floatArray, 0, array, 0, builtInAlgorithmState.floatArray.length);
                    builtInAlgorithmState.floatArray = array;
                }
                BuiltInEncodingAlgorithmFactory.floatEncodingAlgorithm.decodeFromBytesToFloatArray(builtInAlgorithmState.floatArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.floats(builtInAlgorithmState.floatArray, 0, length);
                break;
            }

            case 7: // '\007'
            {
                int length = BuiltInEncodingAlgorithmFactory.doubleEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.doubleArray.length)
                {
                    double array[] = new double[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.doubleArray, 0, array, 0, builtInAlgorithmState.doubleArray.length);
                    builtInAlgorithmState.doubleArray = array;
                }
                BuiltInEncodingAlgorithmFactory.doubleEncodingAlgorithm.decodeFromBytesToDoubleArray(builtInAlgorithmState.doubleArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.doubles(builtInAlgorithmState.doubleArray, 0, length);
                break;
            }

            case 8: // '\b'
            {
                int length = BuiltInEncodingAlgorithmFactory.uuidEncodingAlgorithm.getPrimtiveLengthFromOctetLength(_octetBufferLength);
                if(length > builtInAlgorithmState.longArray.length)
                {
                    long array[] = new long[(length * 3) / 2 + 1];
                    System.arraycopy(builtInAlgorithmState.longArray, 0, array, 0, builtInAlgorithmState.longArray.length);
                    builtInAlgorithmState.longArray = array;
                }
                BuiltInEncodingAlgorithmFactory.uuidEncodingAlgorithm.decodeFromBytesToLongArray(builtInAlgorithmState.longArray, 0, _octetBuffer, _octetBufferStart, _octetBufferLength);
                _primitiveHandler.uuids(builtInAlgorithmState.longArray, 0, length);
                break;
            }

            case 9: // '\t'
            {
                throw new UnsupportedOperationException("CDATA");
            }

            default:
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.unsupportedAlgorithm", new Object[] {
                    Integer.valueOf(_identifier)
                }));
            }
            }
        }
        catch(SAXException e)
        {
            throw new FastInfosetException(e);
        }
    }

    protected final void processAIIEncodingAlgorithm(QualifiedName name, boolean addToTable)
        throws FastInfosetException, IOException
    {
        if(_identifier < 9)
        {
            if(_primitiveHandler != null || _algorithmHandler != null)
            {
                Object data = processBuiltInEncodingAlgorithmAsObject();
                _attributes.addAttributeWithAlgorithmData(name, null, _identifier, data);
            } else
            {
                StringBuffer buffer = new StringBuffer();
                processBuiltInEncodingAlgorithmAsCharacters(buffer);
                _attributes.addAttribute(name, buffer.toString());
            }
        } else
        if(_identifier >= 32 && _algorithmHandler != null)
        {
            String URI = _v.encodingAlgorithm.get(_identifier - 32);
            if(URI == null)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.URINotPresent", new Object[] {
                    Integer.valueOf(_identifier)
                }));
            EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
            if(ea != null)
            {
                Object data = ea.decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
                _attributes.addAttributeWithAlgorithmData(name, URI, _identifier, data);
            } else
            {
                byte data[] = new byte[_octetBufferLength];
                System.arraycopy(_octetBuffer, _octetBufferStart, data, 0, _octetBufferLength);
                _attributes.addAttributeWithAlgorithmData(name, URI, _identifier, data);
            }
        } else
        {
            if(_identifier >= 32)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.algorithmDataCannotBeReported"));
            if(_identifier == 9)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.CDATAAlgorithmNotSupported"));
            else
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
        }
        if(addToTable)
            _attributeValueTable.add(_attributes.getValue(_attributes.getIndex(name.qName)));
    }

    protected final void processBuiltInEncodingAlgorithmAsCharacters(StringBuffer buffer)
        throws FastInfosetException, IOException
    {
        Object array = BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier).decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
        BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier).convertToCharacters(array, buffer);
    }

    protected final Object processBuiltInEncodingAlgorithmAsObject()
        throws FastInfosetException, IOException
    {
        return BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier).decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
    }

    private static final Logger logger = Logger.getLogger(com/sun/xml/fastinfoset/sax/SAXDocumentParser.getName());
    protected boolean _namespacePrefixesFeature;
    protected EntityResolver _entityResolver;
    protected DTDHandler _dtdHandler;
    protected ContentHandler _contentHandler;
    protected ErrorHandler _errorHandler;
    protected LexicalHandler _lexicalHandler;
    protected DeclHandler _declHandler;
    protected EncodingAlgorithmContentHandler _algorithmHandler;
    protected PrimitiveTypeContentHandler _primitiveHandler;
    protected BuiltInEncodingAlgorithmState builtInAlgorithmState;
    protected AttributesHolder _attributes;
    protected int _namespacePrefixes[];
    protected int _namespacePrefixesIndex;
    protected boolean _clearAttributes;

}

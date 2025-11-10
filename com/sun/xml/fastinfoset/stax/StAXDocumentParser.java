// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StAXDocumentParser.java

package com.sun.xml.fastinfoset.stax;

import com.sun.xml.fastinfoset.*;
import com.sun.xml.fastinfoset.algorithm.*;
import com.sun.xml.fastinfoset.org.apache.xerces.util.XMLChar;
import com.sun.xml.fastinfoset.sax.AttributesHolder;
import com.sun.xml.fastinfoset.util.*;
import com.sun.xml.fastinfoset.vocab.ParserVocabulary;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import org.jvnet.fastinfoset.*;
import org.jvnet.fastinfoset.stax.FastInfosetStreamReader;

// Referenced classes of package com.sun.xml.fastinfoset.stax:
//            StAXManager, EventLocation

public class StAXDocumentParser extends Decoder
    implements XMLStreamReader, FastInfosetStreamReader, OctetBufferListener
{
    protected class NamespaceContextImpl
        implements NamespaceContext
    {

        public final String getNamespaceURI(String prefix)
        {
            return StAXDocumentParser.this.this$0.getNamespaceFromPrefix(prefix);
        }

        public final String getPrefix(String namespaceURI)
        {
            return StAXDocumentParser.this.this$0.getPrefixFromNamespace(namespaceURI);
        }

        public final Iterator getPrefixes(String namespaceURI)
        {
            return StAXDocumentParser.this.this$0.getPrefixesFromNamespace(namespaceURI);
        }

        final StAXDocumentParser this$0;

        protected NamespaceContextImpl()
        {
            this.this$0 = StAXDocumentParser.this;
            super();
        }
    }


    public StAXDocumentParser()
    {
        _qNameStack = new QualifiedName[32];
        _namespaceAIIsStartStack = new int[32];
        _namespaceAIIsEndStack = new int[32];
        _stackCount = -1;
        _namespaceAIIsPrefix = new String[32];
        _namespaceAIIsNamespaceName = new String[32];
        _namespaceAIIsPrefixIndex = new int[32];
        _attributes = new AttributesHolder();
        _clearAttributes = false;
        _nsContext = new NamespaceContextImpl();
        base64TaleBytes = new byte[3];
        reset();
        _manager = new StAXManager(1);
    }

    public StAXDocumentParser(InputStream s)
    {
        this();
        setInputStream(s);
        _manager = new StAXManager(1);
    }

    public StAXDocumentParser(InputStream s, StAXManager manager)
    {
        this(s);
        _manager = manager;
    }

    public void setInputStream(InputStream s)
    {
        super.setInputStream(s);
        reset();
    }

    public void reset()
    {
        super.reset();
        if(_internalState != 0 && _internalState != 4)
        {
            for(int i = _namespaceAIIsIndex - 1; i >= 0; i--)
                _prefixTable.popScopeWithPrefixEntry(_namespaceAIIsPrefixIndex[i]);

            _stackCount = -1;
            _namespaceAIIsIndex = 0;
            _characters = null;
            _algorithmData = null;
        }
        _characterEncodingScheme = "UTF-8";
        _eventType = 7;
        _internalState = 0;
    }

    protected void resetOnError()
    {
        super.reset();
        if(_v != null)
            _prefixTable.clearCompletely();
        _duplicateAttributeVerifier.clear();
        _stackCount = -1;
        _namespaceAIIsIndex = 0;
        _characters = null;
        _algorithmData = null;
        _eventType = 7;
        _internalState = 0;
    }

    public Object getProperty(String name)
        throws IllegalArgumentException
    {
        if(_manager != null)
            return _manager.getProperty(name);
        else
            return null;
    }

    public int next()
        throws XMLStreamException
    {
        if(_internalState == -1) goto _L2; else goto _L1
_L1:
        _internalState;
        JVM INSTR tableswitch 0 4: default 292
    //                   0 48
    //                   1 64
    //                   2 129
    //                   3 179
    //                   4 276;
           goto _L3 _L4 _L5 _L6 _L7 _L8
_L3:
        break; /* Loop/switch isn't completed */
_L4:
        decodeHeader();
        processDII();
        _internalState = -1;
        break; /* Loop/switch isn't completed */
_L5:
        if(_currentNamespaceAIIsEnd > 0)
        {
            for(int i = _currentNamespaceAIIsEnd - 1; i >= _currentNamespaceAIIsStart; i--)
                _prefixTable.popScopeWithPrefixEntry(_namespaceAIIsPrefixIndex[i]);

            _namespaceAIIsIndex = _currentNamespaceAIIsStart;
        }
        popStack();
        _internalState = -1;
        return _eventType = 2;
_L6:
        for(int i = _currentNamespaceAIIsEnd - 1; i >= _currentNamespaceAIIsStart; i--)
            _prefixTable.popScopeWithPrefixEntry(_namespaceAIIsPrefixIndex[i]);

        _namespaceAIIsIndex = _currentNamespaceAIIsStart;
        _internalState = -1;
        break; /* Loop/switch isn't completed */
_L7:
        if(_currentNamespaceAIIsEnd > 0)
        {
            for(int i = _currentNamespaceAIIsEnd - 1; i >= _currentNamespaceAIIsStart; i--)
                _prefixTable.popScopeWithPrefixEntry(_namespaceAIIsPrefixIndex[i]);

            _namespaceAIIsIndex = _currentNamespaceAIIsStart;
        }
        if(_stackCount == -1)
        {
            _internalState = 4;
            return _eventType = 8;
        }
        int b;
        try
        {
            popStack();
            _internalState = _currentNamespaceAIIsEnd <= 0 ? -1 : 2;
            return _eventType = 2;
        }
        catch(IOException e)
        {
            resetOnError();
            logger.log(Level.FINE, "next() exception", e);
            throw new XMLStreamException(e);
        }
        catch(FastInfosetException e)
        {
            resetOnError();
            logger.log(Level.FINE, "next() exception", e);
            throw new XMLStreamException(e);
        }
        catch(RuntimeException e)
        {
            resetOnError();
            logger.log(Level.FINE, "next() exception", e);
            throw e;
        }
_L8:
        throw new NoSuchElementException(CommonResourceBundle.getInstance().getString("message.noMoreEvents"));
_L2:
        _characters = null;
        _algorithmData = null;
        _currentNamespaceAIIsEnd = 0;
        b = read();
        DecoderStateTables.EII(b);
        JVM INSTR tableswitch 0 23: default 1342
    //                   0 428
    //                   1 447
    //                   2 469
    //                   3 495
    //                   4 566
    //                   5 521
    //                   6 587
    //                   7 608
    //                   8 630
    //                   9 678
    //                   10 699
    //                   11 721
    //                   12 769
    //                   13 879
    //                   14 957
    //                   15 1014
    //                   16 1081
    //                   17 1157
    //                   18 1233
    //                   19 1242
    //                   20 1342
    //                   21 1251
    //                   22 1298
    //                   23 1261;
           goto _L9 _L10 _L11 _L12 _L13 _L14 _L15 _L16 _L17 _L18 _L19 _L20 _L21 _L22 _L23 _L24 _L25 _L26 _L27 _L28 _L29 _L9 _L30 _L31 _L32
_L10:
        processEII(_elementNameTable._array[b], false);
        return _eventType;
_L11:
        processEII(_elementNameTable._array[b & 0x1f], true);
        return _eventType;
_L12:
        processEII(processEIIIndexMedium(b), (b & 0x40) > 0);
        return _eventType;
_L13:
        processEII(processEIIIndexLarge(b), (b & 0x40) > 0);
        return _eventType;
_L15:
        QualifiedName qn = processLiteralQualifiedName(b & 3, _elementNameTable.getNext());
        _elementNameTable.add(qn);
        processEII(qn, (b & 0x40) > 0);
        return _eventType;
_L14:
        processEIIWithNamespaces((b & 0x40) > 0);
        return _eventType;
_L16:
        _octetBufferLength = (b & 1) + 1;
        processUtf8CharacterString(b);
        return _eventType = 4;
_L17:
        _octetBufferLength = read() + 3;
        processUtf8CharacterString(b);
        return _eventType = 4;
_L18:
        _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
        processUtf8CharacterString(b);
        return _eventType = 4;
_L19:
        _octetBufferLength = (b & 1) + 1;
        processUtf16CharacterString(b);
        return _eventType = 4;
_L20:
        _octetBufferLength = read() + 3;
        processUtf16CharacterString(b);
        return _eventType = 4;
_L21:
        _octetBufferLength = (read() << 24 | read() << 16 | read() << 8 | read()) + 259;
        processUtf16CharacterString(b);
        return _eventType = 4;
_L22:
        boolean addToTable = (b & 0x10) > 0;
        _identifier = (b & 2) << 6;
        int b2 = read();
        _identifier |= (b2 & 0xfc) >> 2;
        decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(b2);
        decodeRestrictedAlphabetAsCharBuffer();
        if(addToTable)
        {
            _charactersOffset = _characterContentChunkTable.add(_charBuffer, _charBufferLength);
            _characters = _characterContentChunkTable._array;
        } else
        {
            _characters = _charBuffer;
            _charactersOffset = 0;
        }
        return _eventType = 4;
_L23:
        boolean addToTable = (b & 0x10) > 0;
        _algorithmId = (b & 2) << 6;
        int b2 = read();
        _algorithmId |= (b2 & 0xfc) >> 2;
        decodeOctetsOnSeventhBitOfNonIdentifyingStringOnThirdBit(b2);
        processCIIEncodingAlgorithm(addToTable);
        if(_algorithmId == 9)
            return _eventType = 12;
        return _eventType = 4;
_L24:
        int index = b & 0xf;
        _characterContentChunkTable._cachedIndex = index;
        _characters = _characterContentChunkTable._array;
        _charactersOffset = _characterContentChunkTable._offset[index];
        _charBufferLength = _characterContentChunkTable._length[index];
        return _eventType = 4;
_L25:
        int index = ((b & 3) << 8 | read()) + 16;
        _characterContentChunkTable._cachedIndex = index;
        _characters = _characterContentChunkTable._array;
        _charactersOffset = _characterContentChunkTable._offset[index];
        _charBufferLength = _characterContentChunkTable._length[index];
        return _eventType = 4;
_L26:
        int index = ((b & 3) << 16 | read() << 8 | read()) + 1040;
        _characterContentChunkTable._cachedIndex = index;
        _characters = _characterContentChunkTable._array;
        _charactersOffset = _characterContentChunkTable._offset[index];
        _charBufferLength = _characterContentChunkTable._length[index];
        return _eventType = 4;
_L27:
        int index = (read() << 16 | read() << 8 | read()) + 0x40410;
        _characterContentChunkTable._cachedIndex = index;
        _characters = _characterContentChunkTable._array;
        _charactersOffset = _characterContentChunkTable._offset[index];
        _charBufferLength = _characterContentChunkTable._length[index];
        return _eventType = 4;
_L28:
        processCommentII();
        return _eventType;
_L29:
        processProcessingII();
        return _eventType;
_L30:
        processUnexpandedEntityReference(b);
        return next();
_L32:
        if(_stackCount != -1)
        {
            popStack();
            _internalState = 3;
            return _eventType = 2;
        }
        _internalState = 4;
        return _eventType = 8;
_L31:
        if(_stackCount != -1)
        {
            popStack();
            if(_currentNamespaceAIIsEnd > 0)
                _internalState = 2;
            return _eventType = 2;
        }
        _internalState = 4;
        return _eventType = 8;
_L9:
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEII"));
    }

    private final void processUtf8CharacterString(int b)
        throws IOException
    {
        if((b & 0x10) > 0)
        {
            _characterContentChunkTable.ensureSize(_octetBufferLength);
            _characters = _characterContentChunkTable._array;
            _charactersOffset = _characterContentChunkTable._arrayIndex;
            decodeUtf8StringAsCharBuffer(_characterContentChunkTable._array, _charactersOffset);
            _characterContentChunkTable.add(_charBufferLength);
        } else
        {
            decodeUtf8StringAsCharBuffer();
            _characters = _charBuffer;
            _charactersOffset = 0;
        }
    }

    private final void processUtf16CharacterString(int b)
        throws IOException
    {
        decodeUtf16StringAsCharBuffer();
        if((b & 0x10) > 0)
        {
            _charactersOffset = _characterContentChunkTable.add(_charBuffer, _charBufferLength);
            _characters = _characterContentChunkTable._array;
        } else
        {
            _characters = _charBuffer;
            _charactersOffset = 0;
        }
    }

    private void popStack()
    {
        _qualifiedName = _qNameStack[_stackCount];
        _currentNamespaceAIIsStart = _namespaceAIIsStartStack[_stackCount];
        _currentNamespaceAIIsEnd = _namespaceAIIsEndStack[_stackCount];
        _qNameStack[_stackCount--] = null;
    }

    public final void require(int type, String namespaceURI, String localName)
        throws XMLStreamException
    {
        if(type != _eventType)
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.eventTypeNotMatch", new Object[] {
                getEventTypeString(type)
            }));
        if(namespaceURI != null && !namespaceURI.equals(getNamespaceURI()))
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.namespaceURINotMatch", new Object[] {
                namespaceURI
            }));
        if(localName != null && !localName.equals(getLocalName()))
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.localNameNotMatch", new Object[] {
                localName
            }));
        else
            return;
    }

    public final String getElementText()
        throws XMLStreamException
    {
        if(getEventType() != 1)
        {
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.mustBeOnSTARTELEMENT"), getLocation());
        } else
        {
            next();
            return getElementText(true);
        }
    }

    public final String getElementText(boolean startElementRead)
        throws XMLStreamException
    {
        if(!startElementRead)
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.mustBeOnSTARTELEMENT"), getLocation());
        int eventType = getEventType();
        StringBuilder content = new StringBuilder();
        for(; eventType != 2; eventType = next())
        {
            if(eventType == 4 || eventType == 12 || eventType == 6 || eventType == 9)
            {
                content.append(getText());
                continue;
            }
            if(eventType == 3 || eventType == 5)
                continue;
            if(eventType == 8)
                throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.unexpectedEOF"));
            if(eventType == 1)
                throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.getElementTextExpectTextOnly"), getLocation());
            else
                throw new XMLStreamException((new StringBuilder()).append(CommonResourceBundle.getInstance().getString("message.unexpectedEventType")).append(getEventTypeString(eventType)).toString(), getLocation());
        }

        return content.toString();
    }

    public final int nextTag()
        throws XMLStreamException
    {
        next();
        return nextTag(true);
    }

    public final int nextTag(boolean currentTagRead)
        throws XMLStreamException
    {
        int eventType = getEventType();
        if(!currentTagRead)
            eventType = next();
        for(; eventType == 4 && isWhiteSpace() || eventType == 12 && isWhiteSpace() || eventType == 6 || eventType == 3 || eventType == 5; eventType = next());
        if(eventType != 1 && eventType != 2)
            throw new XMLStreamException(CommonResourceBundle.getInstance().getString("message.expectedStartOrEnd"), getLocation());
        else
            return eventType;
    }

    public final boolean hasNext()
        throws XMLStreamException
    {
        return _eventType != 8;
    }

    public void close()
        throws XMLStreamException
    {
        try
        {
            super.closeIfRequired();
        }
        catch(IOException ioexception) { }
    }

    public final String getNamespaceURI(String prefix)
    {
        String namespace = getNamespaceDecl(prefix);
        if(namespace == null)
        {
            if(prefix == null)
                throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.nullPrefix"));
            else
                return null;
        } else
        {
            return namespace;
        }
    }

    public final boolean isStartElement()
    {
        return _eventType == 1;
    }

    public final boolean isEndElement()
    {
        return _eventType == 2;
    }

    public final boolean isCharacters()
    {
        return _eventType == 4;
    }

    public final boolean isWhiteSpace()
    {
        if(isCharacters() || _eventType == 12)
        {
            char ch[] = getTextCharacters();
            int start = getTextStart();
            int length = getTextLength();
            for(int i = start; i < start + length; i++)
                if(!XMLChar.isSpace(ch[i]))
                    return false;

            return true;
        } else
        {
            return false;
        }
    }

    public final String getAttributeValue(String namespaceURI, String localName)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        if(localName == null)
            throw new IllegalArgumentException();
        if(namespaceURI != null)
        {
            for(int i = 0; i < _attributes.getLength(); i++)
                if(_attributes.getLocalName(i).equals(localName) && _attributes.getURI(i).equals(namespaceURI))
                    return _attributes.getValue(i);

        } else
        {
            for(int i = 0; i < _attributes.getLength(); i++)
                if(_attributes.getLocalName(i).equals(localName))
                    return _attributes.getValue(i);

        }
        return null;
    }

    public final int getAttributeCount()
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getLength();
    }

    public final QName getAttributeName(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getQualifiedName(index).getQName();
    }

    public final String getAttributeNamespace(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getURI(index);
    }

    public final String getAttributeLocalName(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getLocalName(index);
    }

    public final String getAttributePrefix(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getPrefix(index);
    }

    public final String getAttributeType(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getType(index);
    }

    public final String getAttributeValue(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getValue(index);
    }

    public final boolean isAttributeSpecified(int index)
    {
        return false;
    }

    public final int getNamespaceCount()
    {
        if(_eventType == 1 || _eventType == 2)
            return _currentNamespaceAIIsEnd <= 0 ? 0 : _currentNamespaceAIIsEnd - _currentNamespaceAIIsStart;
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetNamespaceCount"));
    }

    public final String getNamespacePrefix(int index)
    {
        if(_eventType == 1 || _eventType == 2)
            return _namespaceAIIsPrefix[_currentNamespaceAIIsStart + index];
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetNamespacePrefix"));
    }

    public final String getNamespaceURI(int index)
    {
        if(_eventType == 1 || _eventType == 2)
            return _namespaceAIIsNamespaceName[_currentNamespaceAIIsStart + index];
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetNamespacePrefix"));
    }

    public final NamespaceContext getNamespaceContext()
    {
        return _nsContext;
    }

    public final int getEventType()
    {
        return _eventType;
    }

    public final String getText()
    {
        if(_characters == null)
            checkTextState();
        if(_characters == _characterContentChunkTable._array)
            return _characterContentChunkTable.getString(_characterContentChunkTable._cachedIndex);
        else
            return new String(_characters, _charactersOffset, _charBufferLength);
    }

    public final char[] getTextCharacters()
    {
        if(_characters == null)
            checkTextState();
        return _characters;
    }

    public final int getTextStart()
    {
        if(_characters == null)
            checkTextState();
        return _charactersOffset;
    }

    public final int getTextLength()
    {
        if(_characters == null)
            checkTextState();
        return _charBufferLength;
    }

    public final int getTextCharacters(int sourceStart, char target[], int targetStart, int length)
        throws XMLStreamException
    {
        if(_characters == null)
            checkTextState();
        try
        {
            int bytesToCopy = Math.min(_charBufferLength, length);
            System.arraycopy(_characters, _charactersOffset + sourceStart, target, targetStart, bytesToCopy);
            return bytesToCopy;
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new XMLStreamException(e);
        }
    }

    protected final void checkTextState()
    {
        if(_algorithmData == null)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.InvalidStateForText"));
        try
        {
            convertEncodingAlgorithmDataToCharacters();
        }
        catch(Exception e)
        {
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.InvalidStateForText"));
        }
    }

    public final String getEncoding()
    {
        return _characterEncodingScheme;
    }

    public final boolean hasText()
    {
        return _characters != null;
    }

    public final Location getLocation()
    {
        return EventLocation.getNilLocation();
    }

    public final QName getName()
    {
        if(_eventType == 1 || _eventType == 2)
            return _qualifiedName.getQName();
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetName"));
    }

    public final String getLocalName()
    {
        if(_eventType == 1 || _eventType == 2)
            return _qualifiedName.localName;
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetLocalName"));
    }

    public final boolean hasName()
    {
        return _eventType == 1 || _eventType == 2;
    }

    public final String getNamespaceURI()
    {
        if(_eventType == 1 || _eventType == 2)
            return _qualifiedName.namespaceName;
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetNamespaceURI"));
    }

    public final String getPrefix()
    {
        if(_eventType == 1 || _eventType == 2)
            return _qualifiedName.prefix;
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetPrefix"));
    }

    public final String getVersion()
    {
        return null;
    }

    public final boolean isStandalone()
    {
        return false;
    }

    public final boolean standaloneSet()
    {
        return false;
    }

    public final String getCharacterEncodingScheme()
    {
        return null;
    }

    public final String getPITarget()
    {
        if(_eventType != 3)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetPITarget"));
        else
            return _piTarget;
    }

    public final String getPIData()
    {
        if(_eventType != 3)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetPIData"));
        else
            return _piData;
    }

    public final String getNameString()
    {
        if(_eventType == 1 || _eventType == 2)
            return _qualifiedName.getQNameString();
        else
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetName"));
    }

    public final String getAttributeNameString(int index)
    {
        if(_eventType != 1)
            throw new IllegalStateException(CommonResourceBundle.getInstance().getString("message.invalidCallingGetAttributeValue"));
        else
            return _attributes.getQualifiedName(index).getQNameString();
    }

    public final String getTextAlgorithmURI()
    {
        return _algorithmURI;
    }

    public final int getTextAlgorithmIndex()
    {
        return _algorithmId;
    }

    public final boolean hasTextAlgorithmBytes()
    {
        return _algorithmData != null;
    }

    /**
     * @deprecated Method getTextAlgorithmBytes is deprecated
     */

    public final byte[] getTextAlgorithmBytes()
    {
        if(_algorithmData == null)
        {
            return null;
        } else
        {
            byte algorithmData[] = new byte[_algorithmData.length];
            System.arraycopy(_algorithmData, 0, algorithmData, 0, _algorithmData.length);
            return algorithmData;
        }
    }

    public final byte[] getTextAlgorithmBytesClone()
    {
        if(_algorithmData == null)
        {
            return null;
        } else
        {
            byte algorithmData[] = new byte[_algorithmDataLength];
            System.arraycopy(_algorithmData, _algorithmDataOffset, algorithmData, 0, _algorithmDataLength);
            return algorithmData;
        }
    }

    public final int getTextAlgorithmStart()
    {
        return _algorithmDataOffset;
    }

    public final int getTextAlgorithmLength()
    {
        return _algorithmDataLength;
    }

    public final int getTextAlgorithmBytes(int sourceStart, byte target[], int targetStart, int length)
        throws XMLStreamException
    {
        try
        {
            System.arraycopy(_algorithmData, sourceStart, target, targetStart, length);
            return length;
        }
        catch(IndexOutOfBoundsException e)
        {
            throw new XMLStreamException(e);
        }
    }

    public final int peekNext()
        throws XMLStreamException
    {
        DecoderStateTables.EII(peek(this));
        JVM INSTR tableswitch 0 23: default 146
    //                   0 120
    //                   1 120
    //                   2 120
    //                   3 120
    //                   4 120
    //                   5 120
    //                   6 122
    //                   7 122
    //                   8 122
    //                   9 122
    //                   10 122
    //                   11 122
    //                   12 122
    //                   13 122
    //                   14 122
    //                   15 122
    //                   16 122
    //                   17 122
    //                   18 124
    //                   19 126
    //                   20 146
    //                   21 128
    //                   22 131
    //                   23 131;
           goto _L1 _L2 _L2 _L2 _L2 _L2 _L2 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L3 _L4 _L5 _L1 _L6 _L7 _L7
_L2:
        return 1;
_L3:
        try
        {
            return 4;
        }
        catch(IOException e)
        {
            throw new XMLStreamException(e);
        }
        catch(FastInfosetException e)
        {
            throw new XMLStreamException(e);
        }
_L4:
        return 5;
_L5:
        return 3;
_L6:
        return 9;
_L7:
        return _stackCount == -1 ? 8 : 2;
_L1:
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEII"));
    }

    public void onBeforeOctetBufferOverwrite()
    {
        if(_algorithmData != null)
        {
            _algorithmData = getTextAlgorithmBytesClone();
            _algorithmDataOffset = 0;
            _isAlgorithmDataCloned = true;
        }
    }

    public final int accessNamespaceCount()
    {
        return _currentNamespaceAIIsEnd <= 0 ? 0 : _currentNamespaceAIIsEnd - _currentNamespaceAIIsStart;
    }

    public final String accessLocalName()
    {
        return _qualifiedName.localName;
    }

    public final String accessNamespaceURI()
    {
        return _qualifiedName.namespaceName;
    }

    public final String accessPrefix()
    {
        return _qualifiedName.prefix;
    }

    public final char[] accessTextCharacters()
    {
        if(_characters == null)
        {
            return null;
        } else
        {
            char clonedCharacters[] = new char[_characters.length];
            System.arraycopy(_characters, 0, clonedCharacters, 0, _characters.length);
            return clonedCharacters;
        }
    }

    public final int accessTextStart()
    {
        return _charactersOffset;
    }

    public final int accessTextLength()
    {
        return _charBufferLength;
    }

    protected final void processDII()
        throws FastInfosetException, IOException
    {
        int b = read();
        if(b > 0)
            processDIIOptionalProperties(b);
    }

    protected final void processDIIOptionalProperties(int b)
        throws FastInfosetException, IOException
    {
        if(b == 32)
        {
            decodeInitialVocabulary();
            return;
        }
        if((b & 0x40) > 0)
            decodeAdditionalData();
        if((b & 0x20) > 0)
            decodeInitialVocabulary();
        if((b & 0x10) > 0)
            decodeNotations();
        if((b & 8) > 0)
            decodeUnparsedEntities();
        if((b & 4) > 0)
            _characterEncodingScheme = decodeCharacterEncodingScheme();
        boolean flag;
        if((b & 2) > 0)
            flag = read() > 0;
        if((b & 1) > 0)
            decodeVersion();
    }

    protected final void resizeNamespaceAIIs()
    {
        String namespaceAIIsPrefix[] = new String[_namespaceAIIsIndex * 2];
        System.arraycopy(_namespaceAIIsPrefix, 0, namespaceAIIsPrefix, 0, _namespaceAIIsIndex);
        _namespaceAIIsPrefix = namespaceAIIsPrefix;
        String namespaceAIIsNamespaceName[] = new String[_namespaceAIIsIndex * 2];
        System.arraycopy(_namespaceAIIsNamespaceName, 0, namespaceAIIsNamespaceName, 0, _namespaceAIIsIndex);
        _namespaceAIIsNamespaceName = namespaceAIIsNamespaceName;
        int namespaceAIIsPrefixIndex[] = new int[_namespaceAIIsIndex * 2];
        System.arraycopy(_namespaceAIIsPrefixIndex, 0, namespaceAIIsPrefixIndex, 0, _namespaceAIIsIndex);
        _namespaceAIIsPrefixIndex = namespaceAIIsPrefixIndex;
    }

    protected final void processEIIWithNamespaces(boolean hasAttributes)
        throws FastInfosetException, IOException
    {
        if(++_prefixTable._declarationId == 0x7fffffff)
            _prefixTable.clearDeclarationIds();
        _currentNamespaceAIIsStart = _namespaceAIIsIndex;
        String prefix = "";
        String namespaceName = "";
        int b;
        for(b = read(); (b & 0xfc) == 204; b = read())
        {
            if(_namespaceAIIsIndex == _namespaceAIIsPrefix.length)
                resizeNamespaceAIIs();
            switch(b & 3)
            {
            case 0: // '\0'
                prefix = namespaceName = _namespaceAIIsPrefix[_namespaceAIIsIndex] = _namespaceAIIsNamespaceName[_namespaceAIIsIndex] = "";
                _namespaceNameIndex = _prefixIndex = _namespaceAIIsPrefixIndex[_namespaceAIIsIndex++] = -1;
                break;

            case 1: // '\001'
                prefix = _namespaceAIIsPrefix[_namespaceAIIsIndex] = "";
                namespaceName = _namespaceAIIsNamespaceName[_namespaceAIIsIndex] = decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(false);
                _prefixIndex = _namespaceAIIsPrefixIndex[_namespaceAIIsIndex++] = -1;
                break;

            case 2: // '\002'
                prefix = _namespaceAIIsPrefix[_namespaceAIIsIndex] = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(false);
                namespaceName = _namespaceAIIsNamespaceName[_namespaceAIIsIndex] = "";
                _namespaceNameIndex = -1;
                _namespaceAIIsPrefixIndex[_namespaceAIIsIndex++] = _prefixIndex;
                break;

            case 3: // '\003'
                prefix = _namespaceAIIsPrefix[_namespaceAIIsIndex] = decodeIdentifyingNonEmptyStringOnFirstBitAsPrefix(true);
                namespaceName = _namespaceAIIsNamespaceName[_namespaceAIIsIndex] = decodeIdentifyingNonEmptyStringOnFirstBitAsNamespaceName(true);
                _namespaceAIIsPrefixIndex[_namespaceAIIsIndex++] = _prefixIndex;
                break;
            }
            _prefixTable.pushScopeWithPrefixEntry(prefix, namespaceName, _prefixIndex, _namespaceNameIndex);
        }

        if(b != 240)
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.EIInamespaceNameNotTerminatedCorrectly"));
        _currentNamespaceAIIsEnd = _namespaceAIIsIndex;
        b = read();
        switch(DecoderStateTables.EII(b))
        {
        case 0: // '\0'
            processEII(_elementNameTable._array[b], hasAttributes);
            break;

        case 2: // '\002'
            processEII(processEIIIndexMedium(b), hasAttributes);
            break;

        case 3: // '\003'
            processEII(processEIIIndexLarge(b), hasAttributes);
            break;

        case 5: // '\005'
            QualifiedName qn = processLiteralQualifiedName(b & 3, _elementNameTable.getNext());
            _elementNameTable.add(qn);
            processEII(qn, hasAttributes);
            break;

        case 1: // '\001'
        case 4: // '\004'
        default:
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.IllegalStateDecodingEIIAfterAIIs"));
        }
    }

    protected final void processEII(QualifiedName name, boolean hasAttributes)
        throws FastInfosetException, IOException
    {
        if(_prefixTable._currentInScope[name.prefixIndex] != name.namespaceNameIndex)
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qnameOfEIINotInScope"));
        _eventType = 1;
        _qualifiedName = name;
        if(_clearAttributes)
        {
            _attributes.clear();
            _clearAttributes = false;
        }
        if(hasAttributes)
            processAIIs();
        _stackCount++;
        if(_stackCount == _qNameStack.length)
        {
            QualifiedName qNameStack[] = new QualifiedName[_qNameStack.length * 2];
            System.arraycopy(_qNameStack, 0, qNameStack, 0, _qNameStack.length);
            _qNameStack = qNameStack;
            int namespaceAIIsStartStack[] = new int[_namespaceAIIsStartStack.length * 2];
            System.arraycopy(_namespaceAIIsStartStack, 0, namespaceAIIsStartStack, 0, _namespaceAIIsStartStack.length);
            _namespaceAIIsStartStack = namespaceAIIsStartStack;
            int namespaceAIIsEndStack[] = new int[_namespaceAIIsEndStack.length * 2];
            System.arraycopy(_namespaceAIIsEndStack, 0, namespaceAIIsEndStack, 0, _namespaceAIIsEndStack.length);
            _namespaceAIIsEndStack = namespaceAIIsEndStack;
        }
        _qNameStack[_stackCount] = _qualifiedName;
        _namespaceAIIsStartStack[_stackCount] = _currentNamespaceAIIsStart;
        _namespaceAIIsEndStack[_stackCount] = _currentNamespaceAIIsEnd;
    }

    protected final void processAIIs()
        throws FastInfosetException, IOException
    {
        if(++_duplicateAttributeVerifier._currentIteration == 0x7fffffff)
            _duplicateAttributeVerifier.clear();
        _clearAttributes = true;
        boolean terminate = false;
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
                _internalState = 1;
                // fall through
            }

            case 4: // '\004'
            {
                terminate = true;
                continue;
            }

            default:
            {
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingAIIs"));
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
                throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingAIIValue"));
            }
            }
        } while(!terminate);
        _duplicateAttributeVerifier._poolCurrent = _duplicateAttributeVerifier._poolHead;
    }

    protected final QualifiedName processEIIIndexMedium(int b)
        throws FastInfosetException, IOException
    {
        int i = ((b & 7) << 8 | read()) + 32;
        return _elementNameTable._array[i];
    }

    protected final QualifiedName processEIIIndexLarge(int b)
        throws FastInfosetException, IOException
    {
        int i;
        if((b & 0x30) == 32)
            i = ((b & 7) << 16 | read() << 8 | read()) + 2080;
        else
            i = ((read() & 0xf) << 16 | read() << 8 | read()) + 0x80820;
        return _elementNameTable._array[i];
    }

    protected final QualifiedName processLiteralQualifiedName(int state, QualifiedName q)
        throws FastInfosetException, IOException
    {
        if(q == null)
            q = new QualifiedName();
        switch(state)
        {
        case 0: // '\0'
            return q.set("", "", decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), "", 0, -1, -1, _identifier);

        case 1: // '\001'
            return q.set("", decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(false), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), "", 0, -1, _namespaceNameIndex, _identifier);

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.qNameMissingNamespaceName"));

        case 3: // '\003'
            return q.set(decodeIdentifyingNonEmptyStringIndexOnFirstBitAsPrefix(true), decodeIdentifyingNonEmptyStringIndexOnFirstBitAsNamespaceName(true), decodeIdentifyingNonEmptyStringOnFirstBit(_v.localName), "", 0, _prefixIndex, _namespaceNameIndex, _identifier);
        }
        throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.decodingEII"));
    }

    protected final void processCommentII()
        throws FastInfosetException, IOException
    {
        _eventType = 5;
        switch(decodeNonIdentifyingStringOnFirstBit())
        {
        default:
            break;

        case 0: // '\0'
            if(_addToTable)
                _v.otherString.add(new CharArray(_charBuffer, 0, _charBufferLength, true));
            _characters = _charBuffer;
            _charactersOffset = 0;
            break;

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.commentIIAlgorithmNotSupported"));

        case 1: // '\001'
            CharArray ca = _v.otherString.get(_integer);
            _characters = ca.ch;
            _charactersOffset = ca.start;
            _charBufferLength = ca.length;
            break;

        case 3: // '\003'
            _characters = _charBuffer;
            _charactersOffset = 0;
            _charBufferLength = 0;
            break;
        }
    }

    protected final void processProcessingII()
        throws FastInfosetException, IOException
    {
        _eventType = 3;
        _piTarget = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
        switch(decodeNonIdentifyingStringOnFirstBit())
        {
        default:
            break;

        case 0: // '\0'
            _piData = new String(_charBuffer, 0, _charBufferLength);
            if(_addToTable)
                _v.otherString.add(new CharArrayString(_piData));
            break;

        case 2: // '\002'
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.processingIIWithEncodingAlgorithm"));

        case 1: // '\001'
            _piData = _v.otherString.get(_integer).toString();
            break;

        case 3: // '\003'
            _piData = "";
            break;
        }
    }

    protected final void processUnexpandedEntityReference(int b)
        throws FastInfosetException, IOException
    {
        _eventType = 9;
        String entity_reference_name = decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherNCName);
        String system_identifier = (b & 2) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
        String public_identifier = (b & 1) <= 0 ? "" : decodeIdentifyingNonEmptyStringOnFirstBit(_v.otherURI);
        if(logger.isLoggable(Level.FINEST))
            logger.log(Level.FINEST, "processUnexpandedEntityReference: entity_reference_name={0} system_identifier={1}public_identifier={2}", new Object[] {
                entity_reference_name, system_identifier, public_identifier
            });
    }

    protected final void processCIIEncodingAlgorithm(boolean addToTable)
        throws FastInfosetException, IOException
    {
        _algorithmData = _octetBuffer;
        _algorithmDataOffset = _octetBufferStart;
        _algorithmDataLength = _octetBufferLength;
        _isAlgorithmDataCloned = false;
        if(_algorithmId >= 32)
        {
            _algorithmURI = _v.encodingAlgorithm.get(_algorithmId - 32);
            if(_algorithmURI == null)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.URINotPresent", new Object[] {
                    Integer.valueOf(_identifier)
                }));
        } else
        if(_algorithmId > 9)
            throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
        if(addToTable)
        {
            convertEncodingAlgorithmDataToCharacters();
            _characterContentChunkTable.add(_characters, _characters.length);
        }
    }

    protected final void processAIIEncodingAlgorithm(QualifiedName name, boolean addToTable)
        throws FastInfosetException, IOException
    {
        EncodingAlgorithm ea = null;
        String URI = null;
        if(_identifier >= 32)
        {
            URI = _v.encodingAlgorithm.get(_identifier - 32);
            if(URI == null)
                throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.URINotPresent", new Object[] {
                    Integer.valueOf(_identifier)
                }));
            if(_registeredEncodingAlgorithms != null)
                ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(URI);
        } else
        {
            if(_identifier >= 9)
                if(_identifier == 9)
                    throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.CDATAAlgorithmNotSupported"));
                else
                    throw new EncodingAlgorithmException(CommonResourceBundle.getInstance().getString("message.identifiers10to31Reserved"));
            ea = BuiltInEncodingAlgorithmFactory.getAlgorithm(_identifier);
        }
        Object algorithmData;
        if(ea != null)
        {
            algorithmData = ea.decodeFromBytes(_octetBuffer, _octetBufferStart, _octetBufferLength);
        } else
        {
            byte data[] = new byte[_octetBufferLength];
            System.arraycopy(_octetBuffer, _octetBufferStart, data, 0, _octetBufferLength);
            algorithmData = data;
        }
        _attributes.addAttributeWithAlgorithmData(name, URI, _identifier, algorithmData);
        if(addToTable)
            _attributeValueTable.add(_attributes.getValue(_attributes.getIndex(name.qName)));
    }

    protected final void convertEncodingAlgorithmDataToCharacters()
        throws FastInfosetException, IOException
    {
        StringBuffer buffer = new StringBuffer();
        if(_algorithmId == 1)
            convertBase64AlorithmDataToCharacters(buffer);
        else
        if(_algorithmId < 9)
        {
            Object array = BuiltInEncodingAlgorithmFactory.getAlgorithm(_algorithmId).decodeFromBytes(_algorithmData, _algorithmDataOffset, _algorithmDataLength);
            BuiltInEncodingAlgorithmFactory.getAlgorithm(_algorithmId).convertToCharacters(array, buffer);
        } else
        {
            if(_algorithmId == 9)
            {
                _octetBufferOffset -= _octetBufferLength;
                decodeUtf8StringIntoCharBuffer();
                _characters = _charBuffer;
                _charactersOffset = 0;
                return;
            }
            if(_algorithmId >= 32)
            {
                EncodingAlgorithm ea = (EncodingAlgorithm)_registeredEncodingAlgorithms.get(_algorithmURI);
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
        _characters = new char[buffer.length()];
        buffer.getChars(0, buffer.length(), _characters, 0);
        _charactersOffset = 0;
        _charBufferLength = _characters.length;
    }

    protected void convertBase64AlorithmDataToCharacters(StringBuffer buffer)
        throws EncodingAlgorithmException, IOException
    {
        int afterTaleOffset = 0;
        if(base64TaleLength > 0)
        {
            int bytesToCopy = Math.min(3 - base64TaleLength, _algorithmDataLength);
            System.arraycopy(_algorithmData, _algorithmDataOffset, base64TaleBytes, base64TaleLength, bytesToCopy);
            if(base64TaleLength + bytesToCopy == 3)
                base64DecodeWithCloning(buffer, base64TaleBytes, 0, 3);
            else
            if(!isBase64Follows())
            {
                base64DecodeWithCloning(buffer, base64TaleBytes, 0, base64TaleLength + bytesToCopy);
                return;
            } else
            {
                base64TaleLength += bytesToCopy;
                return;
            }
            afterTaleOffset = bytesToCopy;
            base64TaleLength = 0;
        }
        int taleBytesRemaining = isBase64Follows() ? (_algorithmDataLength - afterTaleOffset) % 3 : 0;
        if(_isAlgorithmDataCloned)
            base64DecodeWithoutCloning(buffer, _algorithmData, _algorithmDataOffset + afterTaleOffset, _algorithmDataLength - afterTaleOffset - taleBytesRemaining);
        else
            base64DecodeWithCloning(buffer, _algorithmData, _algorithmDataOffset + afterTaleOffset, _algorithmDataLength - afterTaleOffset - taleBytesRemaining);
        if(taleBytesRemaining > 0)
        {
            System.arraycopy(_algorithmData, (_algorithmDataOffset + _algorithmDataLength) - taleBytesRemaining, base64TaleBytes, 0, taleBytesRemaining);
            base64TaleLength = taleBytesRemaining;
        }
    }

    private void base64DecodeWithCloning(StringBuffer dstBuffer, byte data[], int offset, int length)
        throws EncodingAlgorithmException
    {
        Object array = BuiltInEncodingAlgorithmFactory.base64EncodingAlgorithm.decodeFromBytes(data, offset, length);
        BuiltInEncodingAlgorithmFactory.base64EncodingAlgorithm.convertToCharacters(array, dstBuffer);
    }

    private void base64DecodeWithoutCloning(StringBuffer dstBuffer, byte data[], int offset, int length)
        throws EncodingAlgorithmException
    {
        BuiltInEncodingAlgorithmFactory.base64EncodingAlgorithm.convertToCharacters(data, offset, length, dstBuffer);
    }

    public boolean isBase64Follows()
        throws IOException
    {
        int b = peek(this);
        switch(DecoderStateTables.EII(b))
        {
        case 13: // '\r'
            int algorithmId = (b & 2) << 6;
            int b2 = peek2(this);
            algorithmId |= (b2 & 0xfc) >> 2;
            return algorithmId == 1;
        }
        return false;
    }

    public final String getNamespaceDecl(String prefix)
    {
        return _prefixTable.getNamespaceFromPrefix(prefix);
    }

    public final String getURI(String prefix)
    {
        return getNamespaceDecl(prefix);
    }

    public final Iterator getPrefixes()
    {
        return _prefixTable.getPrefixes();
    }

    public final AttributesHolder getAttributesHolder()
    {
        return _attributes;
    }

    public final void setManager(StAXManager manager)
    {
        _manager = manager;
    }

    static final String getEventTypeString(int eventType)
    {
        switch(eventType)
        {
        case 1: // '\001'
            return "START_ELEMENT";

        case 2: // '\002'
            return "END_ELEMENT";

        case 3: // '\003'
            return "PROCESSING_INSTRUCTION";

        case 4: // '\004'
            return "CHARACTERS";

        case 5: // '\005'
            return "COMMENT";

        case 7: // '\007'
            return "START_DOCUMENT";

        case 8: // '\b'
            return "END_DOCUMENT";

        case 9: // '\t'
            return "ENTITY_REFERENCE";

        case 10: // '\n'
            return "ATTRIBUTE";

        case 11: // '\013'
            return "DTD";

        case 12: // '\f'
            return "CDATA";

        case 6: // '\006'
        default:
            return "UNKNOWN_EVENT_TYPE";
        }
    }

    private static final Logger logger = Logger.getLogger(com/sun/xml/fastinfoset/stax/StAXDocumentParser.getName());
    protected static final int INTERNAL_STATE_START_DOCUMENT = 0;
    protected static final int INTERNAL_STATE_START_ELEMENT_TERMINATE = 1;
    protected static final int INTERNAL_STATE_SINGLE_TERMINATE_ELEMENT_WITH_NAMESPACES = 2;
    protected static final int INTERNAL_STATE_DOUBLE_TERMINATE_ELEMENT = 3;
    protected static final int INTERNAL_STATE_END_DOCUMENT = 4;
    protected static final int INTERNAL_STATE_VOID = -1;
    protected int _internalState;
    protected int _eventType;
    protected QualifiedName _qNameStack[];
    protected int _namespaceAIIsStartStack[];
    protected int _namespaceAIIsEndStack[];
    protected int _stackCount;
    protected String _namespaceAIIsPrefix[];
    protected String _namespaceAIIsNamespaceName[];
    protected int _namespaceAIIsPrefixIndex[];
    protected int _namespaceAIIsIndex;
    protected int _currentNamespaceAIIsStart;
    protected int _currentNamespaceAIIsEnd;
    protected QualifiedName _qualifiedName;
    protected AttributesHolder _attributes;
    protected boolean _clearAttributes;
    protected char _characters[];
    protected int _charactersOffset;
    protected String _algorithmURI;
    protected int _algorithmId;
    protected boolean _isAlgorithmDataCloned;
    protected byte _algorithmData[];
    protected int _algorithmDataOffset;
    protected int _algorithmDataLength;
    protected String _piTarget;
    protected String _piData;
    protected NamespaceContextImpl _nsContext;
    protected String _characterEncodingScheme;
    protected StAXManager _manager;
    private byte base64TaleBytes[];
    private int base64TaleLength;




}

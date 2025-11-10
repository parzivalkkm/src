// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetConnector.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.WhiteSpaceProcessor;
import com.sun.xml.fastinfoset.stax.StAXDocumentParser;
import javax.xml.stream.*;
import org.jvnet.fastinfoset.EncodingAlgorithmIndexes;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            StAXConnector, Base64Data, XmlVisitor, TagName

final class FastInfosetConnector extends StAXConnector
{
    private final class CharSequenceImpl
        implements CharSequence
    {

        public void set()
        {
            ch = fastInfosetStreamReader.getTextCharacters();
            start = fastInfosetStreamReader.getTextStart();
            length = fastInfosetStreamReader.getTextLength();
        }

        public final int length()
        {
            return length;
        }

        public final char charAt(int index)
        {
            return ch[start + index];
        }

        public final CharSequence subSequence(int start, int end)
        {
            return new CharSequenceImpl(ch, this.start + start, end - start);
        }

        public String toString()
        {
            return new String(ch, start, length);
        }

        char ch[];
        int start;
        int length;
        final FastInfosetConnector this$0;

        CharSequenceImpl()
        {
            this$0 = FastInfosetConnector.this;
            super();
        }

        CharSequenceImpl(char ch[], int start, int length)
        {
            this$0 = FastInfosetConnector.this;
            super();
            this.ch = ch;
            this.start = start;
            this.length = length;
        }
    }


    public FastInfosetConnector(StAXDocumentParser fastInfosetStreamReader, XmlVisitor visitor)
    {
        super(visitor);
        fastInfosetStreamReader.setStringInterning(true);
        this.fastInfosetStreamReader = fastInfosetStreamReader;
    }

    public void bridge()
        throws XMLStreamException
    {
        try
        {
            int depth = 0;
            int event = fastInfosetStreamReader.getEventType();
            if(event == 7)
                while(!fastInfosetStreamReader.isStartElement()) 
                    event = fastInfosetStreamReader.next();
            if(event != 1)
                throw new IllegalStateException((new StringBuilder()).append("The current event is not START_ELEMENT\n but ").append(event).toString());
            handleStartDocument(fastInfosetStreamReader.getNamespaceContext());
label0:
            do
            {
                switch(event)
                {
                case 3: // '\003'
                case 5: // '\005'
                case 7: // '\007'
                case 8: // '\b'
                case 9: // '\t'
                case 10: // '\n'
                case 11: // '\013'
                default:
                    break;

                case 1: // '\001'
                    handleStartElement();
                    depth++;
                    break;

                case 2: // '\002'
                    depth--;
                    handleEndElement();
                    if(depth != 0)
                        break;
                    break label0;

                case 4: // '\004'
                case 6: // '\006'
                case 12: // '\f'
                    if(!predictor.expectText())
                        break;
                    event = fastInfosetStreamReader.peekNext();
                    if(event == 2)
                    {
                        processNonIgnorableText();
                        break;
                    }
                    if(event == 1)
                        processIgnorableText();
                    else
                        handleFragmentedCharacters();
                    break;
                }
                event = fastInfosetStreamReader.next();
            } while(true);
            fastInfosetStreamReader.next();
            handleEndDocument();
        }
        catch(SAXException e)
        {
            throw new XMLStreamException(e);
        }
    }

    protected Location getCurrentLocation()
    {
        return fastInfosetStreamReader.getLocation();
    }

    protected String getCurrentQName()
    {
        return fastInfosetStreamReader.getNameString();
    }

    private void handleStartElement()
        throws SAXException
    {
        processUnreportedText();
        for(int i = 0; i < fastInfosetStreamReader.accessNamespaceCount(); i++)
            visitor.startPrefixMapping(fastInfosetStreamReader.getNamespacePrefix(i), fastInfosetStreamReader.getNamespaceURI(i));

        tagName.uri = fastInfosetStreamReader.accessNamespaceURI();
        tagName.local = fastInfosetStreamReader.accessLocalName();
        tagName.atts = fastInfosetStreamReader.getAttributesHolder();
        visitor.startElement(tagName);
    }

    private void handleFragmentedCharacters()
        throws XMLStreamException, SAXException
    {
        buffer.setLength(0);
        buffer.append(fastInfosetStreamReader.getTextCharacters(), fastInfosetStreamReader.getTextStart(), fastInfosetStreamReader.getTextLength());
        do
            switch(fastInfosetStreamReader.peekNext())
            {
            case 1: // '\001'
                processBufferedText(true);
                return;

            case 2: // '\002'
                processBufferedText(false);
                return;

            case 4: // '\004'
            case 6: // '\006'
            case 12: // '\f'
                fastInfosetStreamReader.next();
                buffer.append(fastInfosetStreamReader.getTextCharacters(), fastInfosetStreamReader.getTextStart(), fastInfosetStreamReader.getTextLength());
                break;

            case 3: // '\003'
            case 5: // '\005'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            default:
                fastInfosetStreamReader.next();
                break;
            }
        while(true);
    }

    private void handleEndElement()
        throws SAXException
    {
        processUnreportedText();
        tagName.uri = fastInfosetStreamReader.accessNamespaceURI();
        tagName.local = fastInfosetStreamReader.accessLocalName();
        visitor.endElement(tagName);
        for(int i = fastInfosetStreamReader.accessNamespaceCount() - 1; i >= 0; i--)
            visitor.endPrefixMapping(fastInfosetStreamReader.getNamespacePrefix(i));

    }

    private void processNonIgnorableText()
        throws SAXException
    {
        textReported = true;
        boolean isTextAlgorithmAplied = fastInfosetStreamReader.getTextAlgorithmBytes() != null;
        if(isTextAlgorithmAplied && fastInfosetStreamReader.getTextAlgorithmIndex() == 1)
        {
            base64Data.set(fastInfosetStreamReader.getTextAlgorithmBytesClone(), null);
            visitor.text(base64Data);
        } else
        {
            if(isTextAlgorithmAplied)
                fastInfosetStreamReader.getText();
            charArray.set();
            visitor.text(charArray);
        }
    }

    private void processIgnorableText()
        throws SAXException
    {
        boolean isTextAlgorithmAplied = fastInfosetStreamReader.getTextAlgorithmBytes() != null;
        if(isTextAlgorithmAplied && fastInfosetStreamReader.getTextAlgorithmIndex() == 1)
        {
            base64Data.set(fastInfosetStreamReader.getTextAlgorithmBytesClone(), null);
            visitor.text(base64Data);
            textReported = true;
        } else
        {
            if(isTextAlgorithmAplied)
                fastInfosetStreamReader.getText();
            charArray.set();
            if(!WhiteSpaceProcessor.isWhiteSpace(charArray))
            {
                visitor.text(charArray);
                textReported = true;
            }
        }
    }

    private void processBufferedText(boolean ignorable)
        throws SAXException
    {
        if(!ignorable || !WhiteSpaceProcessor.isWhiteSpace(buffer))
        {
            visitor.text(buffer);
            textReported = true;
        }
    }

    private void processUnreportedText()
        throws SAXException
    {
        if(!textReported && predictor.expectText())
            visitor.text("");
        textReported = false;
    }

    private final StAXDocumentParser fastInfosetStreamReader;
    private boolean textReported;
    private final Base64Data base64Data = new Base64Data();
    private final StringBuilder buffer = new StringBuilder();
    private final CharSequenceImpl charArray = new CharSequenceImpl();

}

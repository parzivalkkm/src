// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastInfosetStreamWriterOutput.java

package com.sun.xml.bind.v2.runtime.output;

import com.sun.xml.bind.marshaller.NoEscapeHandler;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.Base64Data;
import com.sun.xml.fastinfoset.EncodingConstants;
import com.sun.xml.fastinfoset.stax.StAXDocumentSerializer;
import java.io.IOException;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import org.jvnet.fastinfoset.VocabularyApplicationData;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            XMLStreamWriterOutput, NamespaceContextImpl, Encoded, Pcdata

public final class FastInfosetStreamWriterOutput extends XMLStreamWriterOutput
{
    static final class AppData
        implements VocabularyApplicationData
    {

        public void clear()
        {
            TablesPerJAXBContext c;
            for(Iterator iterator = collectionOfContexts.iterator(); iterator.hasNext(); c.requireClearTables())
                c = (TablesPerJAXBContext)iterator.next();

        }

        final Map contexts = new WeakHashMap();
        final Collection collectionOfContexts;

        AppData()
        {
            collectionOfContexts = contexts.values();
        }
    }

    static final class TablesPerJAXBContext
    {

        public void requireClearTables()
        {
            requiresClear = true;
        }

        public void clearOrResetTables(int intialIndexOffset)
        {
            if(requiresClear)
            {
                requiresClear = false;
                indexOffset += maxIndex;
                maxIndex = intialIndexOffset + elementIndexes.length + attributeIndexes.length;
                if(indexOffset + maxIndex < 0)
                    clearAll();
            } else
            {
                maxIndex = intialIndexOffset + elementIndexes.length + attributeIndexes.length;
                if(indexOffset + maxIndex < 0)
                    resetAll();
            }
        }

        private void clearAll()
        {
            clear(elementIndexes);
            clear(attributeIndexes);
            clear(localNameIndexes);
            indexOffset = 1;
        }

        private void clear(int array[])
        {
            for(int i = 0; i < array.length; i++)
                array[i] = 0;

        }

        public void incrementMaxIndexValue()
        {
            maxIndex++;
            if(indexOffset + maxIndex < 0)
                resetAll();
        }

        private void resetAll()
        {
            clear(elementIndexes);
            clear(attributeIndexes);
            clear(localNameIndexes);
            indexOffset = 1;
        }

        private void reset(int array[])
        {
            for(int i = 0; i < array.length; i++)
                if(array[i] > indexOffset)
                    array[i] = (array[i] - indexOffset) + 1;
                else
                    array[i] = 0;

        }

        final int elementIndexes[];
        final int elementIndexPrefixes[];
        final int attributeIndexes[];
        final int localNameIndexes[];
        int indexOffset;
        int maxIndex;
        boolean requiresClear;

        TablesPerJAXBContext(JAXBContextImpl context, int initialIndexOffset)
        {
            elementIndexes = new int[context.getNumberOfElementNames()];
            elementIndexPrefixes = new int[context.getNumberOfElementNames()];
            attributeIndexes = new int[context.getNumberOfAttributeNames()];
            localNameIndexes = new int[context.getNumberOfLocalNames()];
            indexOffset = 1;
            maxIndex = initialIndexOffset + elementIndexes.length + attributeIndexes.length;
        }
    }


    public FastInfosetStreamWriterOutput(StAXDocumentSerializer out, JAXBContextImpl context)
    {
        super(out, NoEscapeHandler.theInstance);
        fiout = out;
        localNames = context.getUTF8NameTable();
        VocabularyApplicationData vocabAppData = fiout.getVocabularyApplicationData();
        AppData appData = null;
        if(vocabAppData == null || !(vocabAppData instanceof AppData))
        {
            appData = new AppData();
            fiout.setVocabularyApplicationData(appData);
        } else
        {
            appData = (AppData)vocabAppData;
        }
        TablesPerJAXBContext tablesPerContext = (TablesPerJAXBContext)appData.contexts.get(context);
        if(tablesPerContext != null)
        {
            tables = tablesPerContext;
            tables.clearOrResetTables(out.getLocalNameIndex());
        } else
        {
            tables = new TablesPerJAXBContext(context, out.getLocalNameIndex());
            appData.contexts.put(context, tables);
        }
    }

    public void startDocument(XMLSerializer serializer, boolean fragment, int nsUriIndex2prefixIndex[], NamespaceContextImpl nsContext)
        throws IOException, SAXException, XMLStreamException
    {
        super.startDocument(serializer, fragment, nsUriIndex2prefixIndex, nsContext);
        if(fragment)
            fiout.initiateLowLevelWriting();
    }

    public void endDocument(boolean fragment)
        throws IOException, SAXException, XMLStreamException
    {
        super.endDocument(fragment);
    }

    public void beginStartTag(Name name)
        throws IOException
    {
        fiout.writeLowLevelTerminationAndMark();
        if(nsContext.getCurrent().count() == 0)
        {
            int qNameIndex = tables.elementIndexes[name.qNameIndex] - tables.indexOffset;
            int prefixIndex = nsUriIndex2prefixIndex[name.nsUriIndex];
            if(qNameIndex >= 0 && tables.elementIndexPrefixes[name.qNameIndex] == prefixIndex)
            {
                fiout.writeLowLevelStartElementIndexed(0, qNameIndex);
            } else
            {
                tables.elementIndexes[name.qNameIndex] = fiout.getNextElementIndex() + tables.indexOffset;
                tables.elementIndexPrefixes[name.qNameIndex] = prefixIndex;
                writeLiteral(60, name, nsContext.getPrefix(prefixIndex), nsContext.getNamespaceURI(prefixIndex));
            }
        } else
        {
            beginStartTagWithNamespaces(name);
        }
    }

    public void beginStartTagWithNamespaces(Name name)
        throws IOException
    {
        NamespaceContextImpl.Element nse = nsContext.getCurrent();
        fiout.writeLowLevelStartNamespaces();
        for(int i = nse.count() - 1; i >= 0; i--)
        {
            String uri = nse.getNsUri(i);
            if(uri.length() != 0 || nse.getBase() != 1)
                fiout.writeLowLevelNamespace(nse.getPrefix(i), uri);
        }

        fiout.writeLowLevelEndNamespaces();
        int qNameIndex = tables.elementIndexes[name.qNameIndex] - tables.indexOffset;
        int prefixIndex = nsUriIndex2prefixIndex[name.nsUriIndex];
        if(qNameIndex >= 0 && tables.elementIndexPrefixes[name.qNameIndex] == prefixIndex)
        {
            fiout.writeLowLevelStartElementIndexed(0, qNameIndex);
        } else
        {
            tables.elementIndexes[name.qNameIndex] = fiout.getNextElementIndex() + tables.indexOffset;
            tables.elementIndexPrefixes[name.qNameIndex] = prefixIndex;
            writeLiteral(60, name, nsContext.getPrefix(prefixIndex), nsContext.getNamespaceURI(prefixIndex));
        }
    }

    public void attribute(Name name, String value)
        throws IOException
    {
        fiout.writeLowLevelStartAttributes();
        int qNameIndex = tables.attributeIndexes[name.qNameIndex] - tables.indexOffset;
        if(qNameIndex >= 0)
        {
            fiout.writeLowLevelAttributeIndexed(qNameIndex);
        } else
        {
            tables.attributeIndexes[name.qNameIndex] = fiout.getNextAttributeIndex() + tables.indexOffset;
            int namespaceURIId = name.nsUriIndex;
            if(namespaceURIId == -1)
            {
                writeLiteral(120, name, "", "");
            } else
            {
                int prefix = nsUriIndex2prefixIndex[namespaceURIId];
                writeLiteral(120, name, nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix));
            }
        }
        fiout.writeLowLevelAttributeValue(value);
    }

    private void writeLiteral(int type, Name name, String prefix, String namespaceURI)
        throws IOException
    {
        int localNameIndex = tables.localNameIndexes[name.localNameIndex] - tables.indexOffset;
        if(localNameIndex < 0)
        {
            tables.localNameIndexes[name.localNameIndex] = fiout.getNextLocalNameIndex() + tables.indexOffset;
            fiout.writeLowLevelStartNameLiteral(type, prefix, localNames[name.localNameIndex].buf, namespaceURI);
        } else
        {
            fiout.writeLowLevelStartNameLiteral(type, prefix, localNameIndex, namespaceURI);
        }
    }

    public void endStartTag()
        throws IOException
    {
        fiout.writeLowLevelEndStartElement();
    }

    public void endTag(Name name)
        throws IOException
    {
        fiout.writeLowLevelEndElement();
    }

    public void endTag(int prefix, String localName)
        throws IOException
    {
        fiout.writeLowLevelEndElement();
    }

    public void text(Pcdata value, boolean needsSeparatingWhitespace)
        throws IOException
    {
        if(needsSeparatingWhitespace)
            fiout.writeLowLevelText(" ");
        if(!(value instanceof Base64Data))
        {
            int len = value.length();
            if(len < buf.length)
            {
                value.writeTo(buf, 0);
                fiout.writeLowLevelText(buf, len);
            } else
            {
                fiout.writeLowLevelText(value.toString());
            }
        } else
        {
            Base64Data dataValue = (Base64Data)value;
            fiout.writeLowLevelOctets(dataValue.get(), dataValue.getDataLen());
        }
    }

    public void text(String value, boolean needsSeparatingWhitespace)
        throws IOException
    {
        if(needsSeparatingWhitespace)
            fiout.writeLowLevelText(" ");
        fiout.writeLowLevelText(value);
    }

    public void beginStartTag(int prefix, String localName)
        throws IOException
    {
        fiout.writeLowLevelTerminationAndMark();
        int type = 0;
        if(nsContext.getCurrent().count() > 0)
        {
            NamespaceContextImpl.Element nse = nsContext.getCurrent();
            fiout.writeLowLevelStartNamespaces();
            for(int i = nse.count() - 1; i >= 0; i--)
            {
                String uri = nse.getNsUri(i);
                if(uri.length() != 0 || nse.getBase() != 1)
                    fiout.writeLowLevelNamespace(nse.getPrefix(i), uri);
            }

            fiout.writeLowLevelEndNamespaces();
            type = 0;
        }
        boolean isIndexed = fiout.writeLowLevelStartElement(type, nsContext.getPrefix(prefix), localName, nsContext.getNamespaceURI(prefix));
        if(!isIndexed)
            tables.incrementMaxIndexValue();
    }

    public void attribute(int prefix, String localName, String value)
        throws IOException
    {
        fiout.writeLowLevelStartAttributes();
        boolean isIndexed;
        if(prefix == -1)
            isIndexed = fiout.writeLowLevelAttribute("", "", localName);
        else
            isIndexed = fiout.writeLowLevelAttribute(nsContext.getPrefix(prefix), nsContext.getNamespaceURI(prefix), localName);
        if(!isIndexed)
            tables.incrementMaxIndexValue();
        fiout.writeLowLevelAttributeValue(value);
    }

    private final StAXDocumentSerializer fiout;
    private final Encoded localNames[];
    private final TablesPerJAXBContext tables;
}

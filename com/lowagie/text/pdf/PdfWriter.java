// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocListener;
import com.lowagie.text.DocWriter;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Image;
import com.lowagie.text.ImgJBIG2;
import com.lowagie.text.ImgWMF;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.collection.PdfCollection;
import com.lowagie.text.pdf.events.PdfPageEventForwarder;
import com.lowagie.text.pdf.interfaces.PdfAnnotations;
import com.lowagie.text.pdf.interfaces.PdfDocumentActions;
import com.lowagie.text.pdf.interfaces.PdfEncryptionSettings;
import com.lowagie.text.pdf.interfaces.PdfPageActions;
import com.lowagie.text.pdf.interfaces.PdfRunDirection;
import com.lowagie.text.pdf.interfaces.PdfVersion;
import com.lowagie.text.pdf.interfaces.PdfViewerPreferences;
import com.lowagie.text.pdf.interfaces.PdfXConformance;
import com.lowagie.text.pdf.internal.PdfVersionImp;
import com.lowagie.text.pdf.internal.PdfXConformanceImp;
import com.lowagie.text.xml.xmp.XmpWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfPages, PdfArray, PdfDictionary, PdfContentByte, 
//            PdfDocument, PdfDestination, PdfString, PdfIndirectReference, 
//            PdfException, PdfStream, FontDetails, PdfTemplate, 
//            PRIndirectReference, PdfReaderInstance, ColorDetails, PdfPatternPainter, 
//            PdfShadingPattern, PdfShading, PdfLayerMembership, PdfLayer, 
//            PdfOCG, PdfNumber, PdfXConformanceException, PdfICCBased, 
//            PRStream, PdfEncryption, PdfName, DocumentFont, 
//            PdfImportedPage, PdfObject, PdfStructureTreeRoot, PdfOCProperties, 
//            SpotColor, PdfImage, PdfBoolean, PdfIndirectObject, 
//            PdfPage, OutputStreamCounter, SimpleBookmark, PdfAction, 
//            PdfFileSpecification, PdfReader, BaseFont, ExtendedColor, 
//            PdfPageEvent, PdfContents, PdfOutline, PdfPageLabels, 
//            PdfAcroForm, PdfAnnotation, PdfFormField, RandomAccessFileOrArray, 
//            PdfSpotColor, PdfTransition, ByteBuffer

public class PdfWriter extends DocWriter
    implements PdfViewerPreferences, PdfEncryptionSettings, PdfVersion, PdfDocumentActions, PdfPageActions, PdfXConformance, PdfRunDirection, PdfAnnotations
{
    static class PdfTrailer extends PdfDictionary
    {

        public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
            throws IOException
        {
            outputstream.write(DocWriter.getISOBytes("trailer\n"));
            super.toPdf(null, outputstream);
            outputstream.write(DocWriter.getISOBytes("\nstartxref\n"));
            outputstream.write(DocWriter.getISOBytes(String.valueOf(offset)));
            outputstream.write(DocWriter.getISOBytes("\n%%EOF\n"));
        }

        int offset;

        PdfTrailer(int i, int j, PdfIndirectReference pdfindirectreference, PdfIndirectReference pdfindirectreference1, PdfIndirectReference pdfindirectreference2, PdfObject pdfobject, int k)
        {
            offset = j;
            put(PdfName.SIZE, new PdfNumber(i));
            put(PdfName.ROOT, pdfindirectreference);
            if(pdfindirectreference1 != null)
                put(PdfName.INFO, pdfindirectreference1);
            if(pdfindirectreference2 != null)
                put(PdfName.ENCRYPT, pdfindirectreference2);
            if(pdfobject != null)
                put(PdfName.ID, pdfobject);
            if(k > 0)
                put(PdfName.PREV, new PdfNumber(k));
        }
    }

    public static class PdfBody
    {
        static class PdfCrossReference
            implements Comparable
        {

            int getRefnum()
            {
                return refnum;
            }

            public void toPdf(OutputStream outputstream)
                throws IOException
            {
                StringBuffer stringbuffer = (new StringBuffer("0000000000")).append(offset);
                stringbuffer.delete(0, stringbuffer.length() - 10);
                StringBuffer stringbuffer1 = (new StringBuffer("00000")).append(generation);
                stringbuffer1.delete(0, stringbuffer1.length() - 5);
                stringbuffer.append(' ').append(stringbuffer1).append(generation != 65535 ? " n \n" : " f \n");
                outputstream.write(DocWriter.getISOBytes(stringbuffer.toString()));
            }

            public void toPdf(int i, OutputStream outputstream)
                throws IOException
            {
                outputstream.write((byte)type);
                while(--i >= 0) 
                    outputstream.write((byte)(offset >>> 8 * i & 0xff));
                outputstream.write((byte)(generation >>> 8 & 0xff));
                outputstream.write((byte)(generation & 0xff));
            }

            public int compareTo(Object obj)
            {
                PdfCrossReference pdfcrossreference = (PdfCrossReference)obj;
                return refnum >= pdfcrossreference.refnum ? ((int) (refnum != pdfcrossreference.refnum ? 1 : 0)) : -1;
            }

            public boolean equals(Object obj)
            {
                if(obj instanceof PdfCrossReference)
                {
                    PdfCrossReference pdfcrossreference = (PdfCrossReference)obj;
                    return refnum == pdfcrossreference.refnum;
                } else
                {
                    return false;
                }
            }

            public int hashCode()
            {
                return refnum;
            }

            private int type;
            private int offset;
            private int refnum;
            private int generation;

            PdfCrossReference(int i, int j, int k)
            {
                type = 0;
                offset = j;
                refnum = i;
                generation = k;
            }

            PdfCrossReference(int i, int j)
            {
                type = 1;
                offset = j;
                refnum = i;
                generation = 0;
            }

            PdfCrossReference(int i, int j, int k, int l)
            {
                type = i;
                offset = k;
                refnum = j;
                generation = l;
            }
        }


        void setRefnum(int i)
        {
            refnum = i;
        }

        private PdfCrossReference addToObjStm(PdfObject pdfobject, int i)
            throws IOException
        {
            if(numObj >= 200)
                flushObjStm();
            if(index == null)
            {
                index = new ByteBuffer();
                streamObjects = new ByteBuffer();
                currentObjNum = getIndirectReferenceNumber();
                numObj = 0;
            }
            int j = streamObjects.size();
            int k = numObj++;
            PdfEncryption pdfencryption = writer.crypto;
            writer.crypto = null;
            pdfobject.toPdf(writer, streamObjects);
            writer.crypto = pdfencryption;
            streamObjects.append(' ');
            index.append(i).append(' ').append(j).append(' ');
            return new PdfCrossReference(2, i, currentObjNum, k);
        }

        private void flushObjStm()
            throws IOException
        {
            if(numObj == 0)
            {
                return;
            } else
            {
                int i = index.size();
                index.append(streamObjects);
                PdfStream pdfstream = new PdfStream(index.toByteArray());
                pdfstream.flateCompress(writer.getCompressionLevel());
                pdfstream.put(PdfName.TYPE, PdfName.OBJSTM);
                pdfstream.put(PdfName.N, new PdfNumber(numObj));
                pdfstream.put(PdfName.FIRST, new PdfNumber(i));
                add(pdfstream, currentObjNum);
                index = null;
                streamObjects = null;
                numObj = 0;
                return;
            }
        }

        PdfIndirectObject add(PdfObject pdfobject)
            throws IOException
        {
            return add(pdfobject, getIndirectReferenceNumber());
        }

        PdfIndirectObject add(PdfObject pdfobject, boolean flag)
            throws IOException
        {
            return add(pdfobject, getIndirectReferenceNumber(), flag);
        }

        PdfIndirectReference getPdfIndirectReference()
        {
            return new PdfIndirectReference(0, getIndirectReferenceNumber());
        }

        int getIndirectReferenceNumber()
        {
            int i = refnum++;
            xrefs.add(new PdfCrossReference(i, 0, 0x10000));
            return i;
        }

        PdfIndirectObject add(PdfObject pdfobject, PdfIndirectReference pdfindirectreference)
            throws IOException
        {
            return add(pdfobject, pdfindirectreference.getNumber());
        }

        PdfIndirectObject add(PdfObject pdfobject, PdfIndirectReference pdfindirectreference, boolean flag)
            throws IOException
        {
            return add(pdfobject, pdfindirectreference.getNumber(), flag);
        }

        PdfIndirectObject add(PdfObject pdfobject, int i)
            throws IOException
        {
            return add(pdfobject, i, true);
        }

        PdfIndirectObject add(PdfObject pdfobject, int i, boolean flag)
            throws IOException
        {
            if(flag && pdfobject.canBeInObjStm() && writer.isFullCompression())
            {
                PdfCrossReference pdfcrossreference = addToObjStm(pdfobject, i);
                PdfIndirectObject pdfindirectobject1 = new PdfIndirectObject(i, pdfobject, writer);
                if(!xrefs.add(pdfcrossreference))
                {
                    xrefs.remove(pdfcrossreference);
                    xrefs.add(pdfcrossreference);
                }
                return pdfindirectobject1;
            }
            PdfIndirectObject pdfindirectobject = new PdfIndirectObject(i, pdfobject, writer);
            PdfCrossReference pdfcrossreference1 = new PdfCrossReference(i, position);
            if(!xrefs.add(pdfcrossreference1))
            {
                xrefs.remove(pdfcrossreference1);
                xrefs.add(pdfcrossreference1);
            }
            pdfindirectobject.writeTo(writer.getOs());
            position = writer.getOs().getCounter();
            return pdfindirectobject;
        }

        int offset()
        {
            return position;
        }

        int size()
        {
            return Math.max(((PdfCrossReference)xrefs.last()).getRefnum() + 1, refnum);
        }

        void writeCrossReferenceTable(OutputStream outputstream, PdfIndirectReference pdfindirectreference, PdfIndirectReference pdfindirectreference1, PdfIndirectReference pdfindirectreference2, PdfObject pdfobject, int i)
            throws IOException
        {
            int j = 0;
            if(writer.isFullCompression())
            {
                flushObjStm();
                j = getIndirectReferenceNumber();
                xrefs.add(new PdfCrossReference(j, position));
            }
            PdfCrossReference pdfcrossreference = (PdfCrossReference)xrefs.first();
            int k = pdfcrossreference.getRefnum();
            int i1 = 0;
            ArrayList arraylist = new ArrayList();
            for(Iterator iterator = xrefs.iterator(); iterator.hasNext();)
            {
                PdfCrossReference pdfcrossreference1 = (PdfCrossReference)iterator.next();
                if(k + i1 == pdfcrossreference1.getRefnum())
                {
                    i1++;
                } else
                {
                    arraylist.add(new Integer(k));
                    arraylist.add(new Integer(i1));
                    k = pdfcrossreference1.getRefnum();
                    i1 = 1;
                }
            }

            arraylist.add(new Integer(k));
            arraylist.add(new Integer(i1));
            if(writer.isFullCompression())
            {
                int k1 = 4;
                for(int l1 = 0xff000000; k1 > 1 && (l1 & position) == 0; k1--)
                    l1 >>>= 8;

                ByteBuffer bytebuffer = new ByteBuffer();
                PdfCrossReference pdfcrossreference2;
                for(Iterator iterator2 = xrefs.iterator(); iterator2.hasNext(); pdfcrossreference2.toPdf(k1, bytebuffer))
                    pdfcrossreference2 = (PdfCrossReference)iterator2.next();

                PdfStream pdfstream = new PdfStream(bytebuffer.toByteArray());
                bytebuffer = null;
                pdfstream.flateCompress(writer.getCompressionLevel());
                pdfstream.put(PdfName.SIZE, new PdfNumber(size()));
                pdfstream.put(PdfName.ROOT, pdfindirectreference);
                if(pdfindirectreference1 != null)
                    pdfstream.put(PdfName.INFO, pdfindirectreference1);
                if(pdfindirectreference2 != null)
                    pdfstream.put(PdfName.ENCRYPT, pdfindirectreference2);
                if(pdfobject != null)
                    pdfstream.put(PdfName.ID, pdfobject);
                pdfstream.put(PdfName.W, new PdfArray(new int[] {
                    1, k1, 2
                }));
                pdfstream.put(PdfName.TYPE, PdfName.XREF);
                PdfArray pdfarray = new PdfArray();
                for(int j2 = 0; j2 < arraylist.size(); j2++)
                    pdfarray.add(new PdfNumber(((Integer)arraylist.get(j2)).intValue()));

                pdfstream.put(PdfName.INDEX, pdfarray);
                if(i > 0)
                    pdfstream.put(PdfName.PREV, new PdfNumber(i));
                PdfEncryption pdfencryption = writer.crypto;
                writer.crypto = null;
                PdfIndirectObject pdfindirectobject = new PdfIndirectObject(j, pdfstream, writer);
                pdfindirectobject.writeTo(writer.getOs());
                writer.crypto = pdfencryption;
            } else
            {
                outputstream.write(DocWriter.getISOBytes("xref\n"));
                Iterator iterator1 = xrefs.iterator();
                for(int i2 = 0; i2 < arraylist.size(); i2 += 2)
                {
                    int l = ((Integer)arraylist.get(i2)).intValue();
                    int j1 = ((Integer)arraylist.get(i2 + 1)).intValue();
                    outputstream.write(DocWriter.getISOBytes(String.valueOf(l)));
                    outputstream.write(DocWriter.getISOBytes(" "));
                    outputstream.write(DocWriter.getISOBytes(String.valueOf(j1)));
                    outputstream.write(10);
                    while(j1-- > 0) 
                    {
                        PdfCrossReference pdfcrossreference3 = (PdfCrossReference)iterator1.next();
                        pdfcrossreference3.toPdf(outputstream);
                    }
                }

            }
        }

        private static final int OBJSINSTREAM = 200;
        private TreeSet xrefs;
        private int refnum;
        private int position;
        private PdfWriter writer;
        private ByteBuffer index;
        private ByteBuffer streamObjects;
        private int currentObjNum;
        private int numObj;


        PdfBody(PdfWriter pdfwriter)
        {
            numObj = 0;
            xrefs = new TreeSet();
            xrefs.add(new PdfCrossReference(0, 0, 65535));
            position = pdfwriter.getOs().getCounter();
            refnum = 1;
            writer = pdfwriter;
        }
    }


    protected PdfWriter()
    {
        root = new PdfPages(this);
        pageReferences = new ArrayList();
        currentPageNumber = 1;
        tabs = null;
        prevxref = 0;
        pdf_version = new PdfVersionImp();
        xmpMetadata = null;
        pdfxConformance = new PdfXConformanceImp();
        fullCompression = false;
        compressionLevel = -1;
        documentFonts = new LinkedHashMap();
        fontNumber = 1;
        formXObjects = new HashMap();
        formXObjectsCounter = 1;
        importedPages = new HashMap();
        documentColors = new HashMap();
        colorNumber = 1;
        documentPatterns = new HashMap();
        patternNumber = 1;
        documentShadingPatterns = new HashMap();
        documentShadings = new HashMap();
        documentExtGState = new HashMap();
        documentProperties = new HashMap();
        tagged = false;
        documentOCG = new HashSet();
        documentOCGorder = new ArrayList();
        OCGRadioGroup = new PdfArray();
        OCGLocked = new PdfArray();
        spaceCharRatio = 2.5F;
        runDirection = 1;
        userunit = 0.0F;
        defaultColorspace = new PdfDictionary();
        documentSpotPatterns = new HashMap();
        imageDictionary = new PdfDictionary();
        images = new HashMap();
        JBIG2Globals = new HashMap();
    }

    protected PdfWriter(PdfDocument pdfdocument, OutputStream outputstream)
    {
        super(pdfdocument, outputstream);
        root = new PdfPages(this);
        pageReferences = new ArrayList();
        currentPageNumber = 1;
        tabs = null;
        prevxref = 0;
        pdf_version = new PdfVersionImp();
        xmpMetadata = null;
        pdfxConformance = new PdfXConformanceImp();
        fullCompression = false;
        compressionLevel = -1;
        documentFonts = new LinkedHashMap();
        fontNumber = 1;
        formXObjects = new HashMap();
        formXObjectsCounter = 1;
        importedPages = new HashMap();
        documentColors = new HashMap();
        colorNumber = 1;
        documentPatterns = new HashMap();
        patternNumber = 1;
        documentShadingPatterns = new HashMap();
        documentShadings = new HashMap();
        documentExtGState = new HashMap();
        documentProperties = new HashMap();
        tagged = false;
        documentOCG = new HashSet();
        documentOCGorder = new ArrayList();
        OCGRadioGroup = new PdfArray();
        OCGLocked = new PdfArray();
        spaceCharRatio = 2.5F;
        runDirection = 1;
        userunit = 0.0F;
        defaultColorspace = new PdfDictionary();
        documentSpotPatterns = new HashMap();
        imageDictionary = new PdfDictionary();
        images = new HashMap();
        JBIG2Globals = new HashMap();
        pdf = pdfdocument;
        directContent = new PdfContentByte(this);
        directContentUnder = new PdfContentByte(this);
    }

    public static PdfWriter getInstance(Document document, OutputStream outputstream)
        throws DocumentException
    {
        PdfDocument pdfdocument = new PdfDocument();
        document.addDocListener(pdfdocument);
        PdfWriter pdfwriter = new PdfWriter(pdfdocument, outputstream);
        pdfdocument.addWriter(pdfwriter);
        return pdfwriter;
    }

    public static PdfWriter getInstance(Document document, OutputStream outputstream, DocListener doclistener)
        throws DocumentException
    {
        PdfDocument pdfdocument = new PdfDocument();
        pdfdocument.addDocListener(doclistener);
        document.addDocListener(pdfdocument);
        PdfWriter pdfwriter = new PdfWriter(pdfdocument, outputstream);
        pdfdocument.addWriter(pdfwriter);
        return pdfwriter;
    }

    PdfDocument getPdfDocument()
    {
        return pdf;
    }

    public PdfDictionary getInfo()
    {
        return pdf.getInfo();
    }

    public float getVerticalPosition(boolean flag)
    {
        return pdf.getVerticalPosition(flag);
    }

    public PdfContentByte getDirectContent()
    {
        if(!open)
            throw new RuntimeException("The document is not open.");
        else
            return directContent;
    }

    public PdfContentByte getDirectContentUnder()
    {
        if(!open)
            throw new RuntimeException("The document is not open.");
        else
            return directContentUnder;
    }

    void resetContent()
    {
        directContent.reset();
        directContentUnder.reset();
    }

    void addLocalDestinations(TreeMap treemap)
        throws IOException
    {
        for(Iterator iterator = treemap.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s = (String)entry.getKey();
            Object aobj[] = (Object[])entry.getValue();
            PdfDestination pdfdestination = (PdfDestination)aobj[2];
            if(aobj[1] == null)
                aobj[1] = getPdfIndirectReference();
            if(pdfdestination == null)
                addToBody(new PdfString("invalid_" + s), (PdfIndirectReference)aobj[1]);
            else
                addToBody(pdfdestination, (PdfIndirectReference)aobj[1]);
        }

    }

    public PdfIndirectObject addToBody(PdfObject pdfobject)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject);
        return pdfindirectobject;
    }

    public PdfIndirectObject addToBody(PdfObject pdfobject, boolean flag)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject, flag);
        return pdfindirectobject;
    }

    public PdfIndirectObject addToBody(PdfObject pdfobject, PdfIndirectReference pdfindirectreference)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject, pdfindirectreference);
        return pdfindirectobject;
    }

    public PdfIndirectObject addToBody(PdfObject pdfobject, PdfIndirectReference pdfindirectreference, boolean flag)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject, pdfindirectreference, flag);
        return pdfindirectobject;
    }

    public PdfIndirectObject addToBody(PdfObject pdfobject, int i)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject, i);
        return pdfindirectobject;
    }

    public PdfIndirectObject addToBody(PdfObject pdfobject, int i, boolean flag)
        throws IOException
    {
        PdfIndirectObject pdfindirectobject = body.add(pdfobject, i, flag);
        return pdfindirectobject;
    }

    public PdfIndirectReference getPdfIndirectReference()
    {
        return body.getPdfIndirectReference();
    }

    int getIndirectReferenceNumber()
    {
        return body.getIndirectReferenceNumber();
    }

    OutputStreamCounter getOs()
    {
        return os;
    }

    protected PdfDictionary getCatalog(PdfIndirectReference pdfindirectreference)
    {
        PdfDocument.PdfCatalog pdfcatalog = pdf.getCatalog(pdfindirectreference);
        if(tagged)
        {
            try
            {
                getStructureTreeRoot().buildTree();
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            pdfcatalog.put(PdfName.STRUCTTREEROOT, structureTreeRoot.getIndRef());
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.MARKED, PdfBoolean.PDFTRUE);
            if(userProperties)
                pdfdictionary.put(PdfName.USERPROPERTIES, PdfBoolean.PDFTRUE);
            pdfcatalog.put(PdfName.MARKINFO, pdfdictionary);
        }
        if(!documentOCG.isEmpty())
        {
            fillOCProperties(false);
            pdfcatalog.put(PdfName.OCPROPERTIES, OCProperties);
        }
        return pdfcatalog;
    }

    public PdfDictionary getExtraCatalog()
    {
        if(extraCatalog == null)
            extraCatalog = new PdfDictionary();
        return extraCatalog;
    }

    public void setLinearPageMode()
    {
        root.setLinearMode(null);
    }

    public int reorderPages(int ai[])
        throws DocumentException
    {
        return root.reorderPages(ai);
    }

    public PdfIndirectReference getPageReference(int i)
    {
        if(--i < 0)
            throw new IndexOutOfBoundsException("The page numbers start at 1.");
        PdfIndirectReference pdfindirectreference;
        if(i < pageReferences.size())
        {
            pdfindirectreference = (PdfIndirectReference)pageReferences.get(i);
            if(pdfindirectreference == null)
            {
                pdfindirectreference = body.getPdfIndirectReference();
                pageReferences.set(i, pdfindirectreference);
            }
        } else
        {
            int j = i - pageReferences.size();
            for(int k = 0; k < j; k++)
                pageReferences.add(null);

            pdfindirectreference = body.getPdfIndirectReference();
            pageReferences.add(pdfindirectreference);
        }
        return pdfindirectreference;
    }

    public int getPageNumber()
    {
        return pdf.getPageNumber();
    }

    PdfIndirectReference getCurrentPage()
    {
        return getPageReference(currentPageNumber);
    }

    public int getCurrentPageNumber()
    {
        return currentPageNumber;
    }

    public void setTabs(PdfName pdfname)
    {
        tabs = pdfname;
    }

    public PdfName getTabs()
    {
        return tabs;
    }

    PdfIndirectReference add(PdfPage pdfpage, PdfContents pdfcontents)
        throws PdfException
    {
        if(!open)
            throw new PdfException("The document isn't open.");
        PdfIndirectObject pdfindirectobject;
        try
        {
            pdfindirectobject = addToBody(pdfcontents);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        pdfpage.add(pdfindirectobject.getIndirectReference());
        if(group != null)
        {
            pdfpage.put(PdfName.GROUP, group);
            group = null;
        } else
        if(rgbTransparencyBlending)
        {
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.TYPE, PdfName.GROUP);
            pdfdictionary.put(PdfName.S, PdfName.TRANSPARENCY);
            pdfdictionary.put(PdfName.CS, PdfName.DEVICERGB);
            pdfpage.put(PdfName.GROUP, pdfdictionary);
        }
        root.addPage(pdfpage);
        currentPageNumber++;
        return null;
    }

    public void setPageEvent(PdfPageEvent pdfpageevent)
    {
        if(pdfpageevent == null)
            pageEvent = null;
        else
        if(pageEvent == null)
            pageEvent = pdfpageevent;
        else
        if(pageEvent instanceof PdfPageEventForwarder)
        {
            ((PdfPageEventForwarder)pageEvent).addPageEvent(pdfpageevent);
        } else
        {
            PdfPageEventForwarder pdfpageeventforwarder = new PdfPageEventForwarder();
            pdfpageeventforwarder.addPageEvent(pageEvent);
            pdfpageeventforwarder.addPageEvent(pdfpageevent);
            pageEvent = pdfpageeventforwarder;
        }
    }

    public PdfPageEvent getPageEvent()
    {
        return pageEvent;
    }

    public void open()
    {
        super.open();
        try
        {
            pdf_version.writeHeader(os);
            body = new PdfBody(this);
            if(pdfxConformance.isPdfX32002())
            {
                PdfDictionary pdfdictionary = new PdfDictionary();
                pdfdictionary.put(PdfName.GAMMA, new PdfArray(new float[] {
                    2.2F, 2.2F, 2.2F
                }));
                pdfdictionary.put(PdfName.MATRIX, new PdfArray(new float[] {
                    0.4124F, 0.2126F, 0.0193F, 0.3576F, 0.7152F, 0.1192F, 0.1805F, 0.0722F, 0.9505F
                }));
                pdfdictionary.put(PdfName.WHITEPOINT, new PdfArray(new float[] {
                    0.9505F, 1.0F, 1.089F
                }));
                PdfArray pdfarray = new PdfArray(PdfName.CALRGB);
                pdfarray.add(pdfdictionary);
                setDefaultColorspace(PdfName.DEFAULTRGB, addToBody(pdfarray).getIndirectReference());
            }
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void close()
    {
        if(open)
        {
            if(currentPageNumber - 1 != pageReferences.size())
                throw new RuntimeException("The page " + pageReferences.size() + " was requested but the document has only " + (currentPageNumber - 1) + " pages.");
            pdf.close();
            try
            {
                addSharedObjectsToBody();
                PdfIndirectReference pdfindirectreference = root.writePageTree();
                PdfDictionary pdfdictionary = getCatalog(pdfindirectreference);
                if(xmpMetadata != null)
                {
                    PdfStream pdfstream = new PdfStream(xmpMetadata);
                    pdfstream.put(PdfName.TYPE, PdfName.METADATA);
                    pdfstream.put(PdfName.SUBTYPE, PdfName.XML);
                    if(crypto != null && !crypto.isMetadataEncrypted())
                    {
                        PdfArray pdfarray = new PdfArray();
                        pdfarray.add(PdfName.CRYPT);
                        pdfstream.put(PdfName.FILTER, pdfarray);
                    }
                    pdfdictionary.put(PdfName.METADATA, body.add(pdfstream).getIndirectReference());
                }
                if(isPdfX())
                {
                    pdfxConformance.completeInfoDictionary(getInfo());
                    pdfxConformance.completeExtraCatalog(getExtraCatalog());
                }
                if(extraCatalog != null)
                    pdfdictionary.mergeDifferent(extraCatalog);
                writeOutlines(pdfdictionary, false);
                PdfIndirectObject pdfindirectobject = addToBody(pdfdictionary, false);
                PdfIndirectObject pdfindirectobject1 = addToBody(getInfo(), false);
                PdfIndirectReference pdfindirectreference1 = null;
                PdfObject pdfobject = null;
                body.flushObjStm();
                if(crypto != null)
                {
                    PdfIndirectObject pdfindirectobject2 = addToBody(crypto.getEncryptionDictionary(), false);
                    pdfindirectreference1 = pdfindirectobject2.getIndirectReference();
                    pdfobject = crypto.getFileID();
                } else
                {
                    pdfobject = PdfEncryption.createInfoId(PdfEncryption.createDocumentId());
                }
                body.writeCrossReferenceTable(os, pdfindirectobject.getIndirectReference(), pdfindirectobject1.getIndirectReference(), pdfindirectreference1, pdfobject, prevxref);
                if(fullCompression)
                {
                    os.write(getISOBytes("startxref\n"));
                    os.write(getISOBytes(String.valueOf(body.offset())));
                    os.write(getISOBytes("\n%%EOF\n"));
                } else
                {
                    PdfTrailer pdftrailer = new PdfTrailer(body.size(), body.offset(), pdfindirectobject.getIndirectReference(), pdfindirectobject1.getIndirectReference(), pdfindirectreference1, pdfobject, prevxref);
                    pdftrailer.toPdf(this, os);
                }
                super.close();
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
        }
    }

    protected void addSharedObjectsToBody()
        throws IOException
    {
        FontDetails fontdetails;
        for(Iterator iterator = documentFonts.values().iterator(); iterator.hasNext(); fontdetails.writeFont(this))
            fontdetails = (FontDetails)iterator.next();

        Iterator iterator1 = formXObjects.values().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Object aobj[] = (Object[])iterator1.next();
            PdfTemplate pdftemplate = (PdfTemplate)aobj[1];
            if((pdftemplate == null || !(pdftemplate.getIndirectReference() instanceof PRIndirectReference)) && pdftemplate != null && pdftemplate.getType() == 1)
                addToBody(pdftemplate.getFormXObject(compressionLevel), pdftemplate.getIndirectReference());
        } while(true);
        for(iterator1 = importedPages.values().iterator(); iterator1.hasNext(); currentPdfReaderInstance.writeAllPages())
            currentPdfReaderInstance = (PdfReaderInstance)iterator1.next();

        currentPdfReaderInstance = null;
        ColorDetails colordetails;
        for(iterator1 = documentColors.values().iterator(); iterator1.hasNext(); addToBody(colordetails.getSpotColor(this), colordetails.getIndirectReference()))
            colordetails = (ColorDetails)iterator1.next();

        PdfPatternPainter pdfpatternpainter;
        for(iterator1 = documentPatterns.keySet().iterator(); iterator1.hasNext(); addToBody(pdfpatternpainter.getPattern(compressionLevel), pdfpatternpainter.getIndirectReference()))
            pdfpatternpainter = (PdfPatternPainter)iterator1.next();

        PdfShadingPattern pdfshadingpattern;
        for(iterator1 = documentShadingPatterns.keySet().iterator(); iterator1.hasNext(); pdfshadingpattern.addToBody())
            pdfshadingpattern = (PdfShadingPattern)iterator1.next();

        PdfShading pdfshading;
        for(iterator1 = documentShadings.keySet().iterator(); iterator1.hasNext(); pdfshading.addToBody())
            pdfshading = (PdfShading)iterator1.next();

        PdfDictionary pdfdictionary;
        PdfObject apdfobject[];
        for(iterator1 = documentExtGState.entrySet().iterator(); iterator1.hasNext(); addToBody(pdfdictionary, (PdfIndirectReference)apdfobject[1]))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            pdfdictionary = (PdfDictionary)entry.getKey();
            apdfobject = (PdfObject[])entry.getValue();
        }

        iterator1 = documentProperties.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry1 = (java.util.Map.Entry)iterator1.next();
            Object obj = entry1.getKey();
            PdfObject apdfobject1[] = (PdfObject[])entry1.getValue();
            if(obj instanceof PdfLayerMembership)
            {
                PdfLayerMembership pdflayermembership = (PdfLayerMembership)obj;
                addToBody(pdflayermembership.getPdfObject(), pdflayermembership.getRef());
            } else
            if((obj instanceof PdfDictionary) && !(obj instanceof PdfLayer))
                addToBody((PdfDictionary)obj, (PdfIndirectReference)apdfobject1[1]);
        } while(true);
        PdfOCG pdfocg;
        for(Iterator iterator2 = documentOCG.iterator(); iterator2.hasNext(); addToBody(pdfocg.getPdfObject(), pdfocg.getRef()))
            pdfocg = (PdfOCG)iterator2.next();

    }

    public PdfOutline getRootOutline()
    {
        return directContent.getRootOutline();
    }

    public void setOutlines(List list)
    {
        newBookmarks = list;
    }

    protected void writeOutlines(PdfDictionary pdfdictionary, boolean flag)
        throws IOException
    {
        if(newBookmarks == null || newBookmarks.isEmpty())
        {
            return;
        } else
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            PdfIndirectReference pdfindirectreference = getPdfIndirectReference();
            Object aobj[] = SimpleBookmark.iterateOutlines(this, pdfindirectreference, newBookmarks, flag);
            pdfdictionary1.put(PdfName.FIRST, (PdfIndirectReference)aobj[0]);
            pdfdictionary1.put(PdfName.LAST, (PdfIndirectReference)aobj[1]);
            pdfdictionary1.put(PdfName.COUNT, new PdfNumber(((Integer)aobj[2]).intValue()));
            addToBody(pdfdictionary1, pdfindirectreference);
            pdfdictionary.put(PdfName.OUTLINES, pdfindirectreference);
            return;
        }
    }

    public void setPdfVersion(char c)
    {
        pdf_version.setPdfVersion(c);
    }

    public void setAtLeastPdfVersion(char c)
    {
        pdf_version.setAtLeastPdfVersion(c);
    }

    public void setPdfVersion(PdfName pdfname)
    {
        pdf_version.setPdfVersion(pdfname);
    }

    PdfVersionImp getPdfVersion()
    {
        return pdf_version;
    }

    public void setViewerPreferences(int i)
    {
        pdf.setViewerPreferences(i);
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        pdf.addViewerPreference(pdfname, pdfobject);
    }

    public void setPageLabels(PdfPageLabels pdfpagelabels)
    {
        pdf.setPageLabels(pdfpagelabels);
    }

    public void addJavaScript(PdfAction pdfaction)
    {
        pdf.addJavaScript(pdfaction);
    }

    public void addJavaScript(String s, boolean flag)
    {
        addJavaScript(PdfAction.javaScript(s, this, flag));
    }

    public void addJavaScript(String s)
    {
        addJavaScript(s, false);
    }

    public void addJavaScript(String s, PdfAction pdfaction)
    {
        pdf.addJavaScript(s, pdfaction);
    }

    public void addJavaScript(String s, String s1, boolean flag)
    {
        addJavaScript(s, PdfAction.javaScript(s1, this, flag));
    }

    public void addJavaScript(String s, String s1)
    {
        addJavaScript(s, s1, false);
    }

    public void addFileAttachment(String s, byte abyte0[], String s1, String s2)
        throws IOException
    {
        addFileAttachment(s, PdfFileSpecification.fileEmbedded(this, s1, s2, abyte0));
    }

    public void addFileAttachment(String s, PdfFileSpecification pdffilespecification)
        throws IOException
    {
        pdf.addFileAttachment(s, pdffilespecification);
    }

    public void addFileAttachment(PdfFileSpecification pdffilespecification)
        throws IOException
    {
        addFileAttachment(null, pdffilespecification);
    }

    public void setOpenAction(String s)
    {
        pdf.setOpenAction(s);
    }

    public void setOpenAction(PdfAction pdfaction)
    {
        pdf.setOpenAction(pdfaction);
    }

    public void setAdditionalAction(PdfName pdfname, PdfAction pdfaction)
        throws DocumentException
    {
        if(!pdfname.equals(DOCUMENT_CLOSE) && !pdfname.equals(WILL_SAVE) && !pdfname.equals(DID_SAVE) && !pdfname.equals(WILL_PRINT) && !pdfname.equals(DID_PRINT))
        {
            throw new DocumentException("Invalid additional action type: " + pdfname.toString());
        } else
        {
            pdf.addAdditionalAction(pdfname, pdfaction);
            return;
        }
    }

    public void setCollection(PdfCollection pdfcollection)
    {
        setAtLeastPdfVersion('7');
        pdf.setCollection(pdfcollection);
    }

    public PdfAcroForm getAcroForm()
    {
        return pdf.getAcroForm();
    }

    public void addAnnotation(PdfAnnotation pdfannotation)
    {
        pdf.addAnnotation(pdfannotation);
    }

    void addAnnotation(PdfAnnotation pdfannotation, int i)
    {
        addAnnotation(pdfannotation);
    }

    public void addCalculationOrder(PdfFormField pdfformfield)
    {
        pdf.addCalculationOrder(pdfformfield);
    }

    public void setSigFlags(int i)
    {
        pdf.setSigFlags(i);
    }

    public void setXmpMetadata(byte abyte0[])
    {
        xmpMetadata = abyte0;
    }

    public void setPageXmpMetadata(byte abyte0[])
    {
        pdf.setXmpMetadata(abyte0);
    }

    public void createXmpMetadata()
    {
        setXmpMetadata(createXmpMetadataBytes());
    }

    private byte[] createXmpMetadataBytes()
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            XmpWriter xmpwriter = new XmpWriter(bytearrayoutputstream, pdf.getInfo(), pdfxConformance.getPDFXConformance());
            xmpwriter.close();
        }
        catch(IOException ioexception)
        {
            ioexception.printStackTrace();
        }
        return bytearrayoutputstream.toByteArray();
    }

    public void setPDFXConformance(int i)
    {
        if(pdfxConformance.getPDFXConformance() == i)
            return;
        if(pdf.isOpen())
            throw new PdfXConformanceException("PDFX conformance can only be set before opening the document.");
        if(crypto != null)
            throw new PdfXConformanceException("A PDFX conforming document cannot be encrypted.");
        if(i == 3 || i == 4)
            setPdfVersion('4');
        else
        if(i != 0)
            setPdfVersion('3');
        pdfxConformance.setPDFXConformance(i);
    }

    public int getPDFXConformance()
    {
        return pdfxConformance.getPDFXConformance();
    }

    public boolean isPdfX()
    {
        return pdfxConformance.isPdfX();
    }

    public void setOutputIntents(String s, String s1, String s2, String s3, java.awt.color.ICC_Profile icc_profile)
        throws IOException
    {
        getExtraCatalog();
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.OUTPUTINTENT);
        if(s1 != null)
            pdfdictionary.put(PdfName.OUTPUTCONDITION, new PdfString(s1, "UnicodeBig"));
        if(s != null)
            pdfdictionary.put(PdfName.OUTPUTCONDITIONIDENTIFIER, new PdfString(s, "UnicodeBig"));
        if(s2 != null)
            pdfdictionary.put(PdfName.REGISTRYNAME, new PdfString(s2, "UnicodeBig"));
        if(s3 != null)
            pdfdictionary.put(PdfName.INFO, new PdfString(s3, "UnicodeBig"));
        if(icc_profile != null)
        {
            PdfICCBased pdficcbased = new PdfICCBased(icc_profile, compressionLevel);
            pdfdictionary.put(PdfName.DESTOUTPUTPROFILE, addToBody(pdficcbased).getIndirectReference());
        }
        PdfName pdfname;
        if(pdfxConformance.isPdfA1() || "PDFA/1".equals(s1))
            pdfname = PdfName.GTS_PDFA1;
        else
            pdfname = PdfName.GTS_PDFX;
        pdfdictionary.put(PdfName.S, pdfname);
        extraCatalog.put(PdfName.OUTPUTINTENTS, new PdfArray(pdfdictionary));
    }

    public void setOutputIntents(String s, String s1, String s2, String s3, byte abyte0[])
        throws IOException
    {
        java.awt.color.ICC_Profile icc_profile = abyte0 != null ? java.awt.color.ICC_Profile.getInstance(abyte0) : null;
        setOutputIntents(s, s1, s2, s3, icc_profile);
    }

    public boolean setOutputIntents(PdfReader pdfreader, boolean flag)
        throws IOException
    {
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.OUTPUTINTENTS);
        if(pdfarray == null)
            return false;
        if(pdfarray.isEmpty())
            return false;
        PdfDictionary pdfdictionary1 = pdfarray.getAsDict(0);
        PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary1.get(PdfName.S));
        if(pdfobject == null || !PdfName.GTS_PDFX.equals(pdfobject))
            return false;
        if(flag)
            return true;
        PRStream prstream = (PRStream)PdfReader.getPdfObject(pdfdictionary1.get(PdfName.DESTOUTPUTPROFILE));
        byte abyte0[] = null;
        if(prstream != null)
            abyte0 = PdfReader.getStreamBytes(prstream);
        setOutputIntents(getNameString(pdfdictionary1, PdfName.OUTPUTCONDITIONIDENTIFIER), getNameString(pdfdictionary1, PdfName.OUTPUTCONDITION), getNameString(pdfdictionary1, PdfName.REGISTRYNAME), getNameString(pdfdictionary1, PdfName.INFO), abyte0);
        return true;
    }

    private static String getNameString(PdfDictionary pdfdictionary, PdfName pdfname)
    {
        PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(pdfname));
        if(pdfobject == null || !pdfobject.isString())
            return null;
        else
            return ((PdfString)pdfobject).toUnicodeString();
    }

    PdfEncryption getEncryption()
    {
        return crypto;
    }

    public void setEncryption(byte abyte0[], byte abyte1[], int i, int j)
        throws DocumentException
    {
        if(pdf.isOpen())
        {
            throw new DocumentException("Encryption can only be added before opening the document.");
        } else
        {
            crypto = new PdfEncryption();
            crypto.setCryptoMode(j, 0);
            crypto.setupAllKeys(abyte0, abyte1, i);
            return;
        }
    }

    public void setEncryption(Certificate acertificate[], int ai[], int i)
        throws DocumentException
    {
        if(pdf.isOpen())
            throw new DocumentException("Encryption can only be added before opening the document.");
        crypto = new PdfEncryption();
        if(acertificate != null)
        {
            for(int j = 0; j < acertificate.length; j++)
                crypto.addRecipient(acertificate[j], ai[j]);

        }
        crypto.setCryptoMode(i, 0);
        crypto.getEncryptionDictionary();
    }

    /**
     * @deprecated Method setEncryption is deprecated
     */

    public void setEncryption(byte abyte0[], byte abyte1[], int i, boolean flag)
        throws DocumentException
    {
        setEncryption(abyte0, abyte1, i, flag ? 1 : 0);
    }

    /**
     * @deprecated Method setEncryption is deprecated
     */

    public void setEncryption(boolean flag, String s, String s1, int i)
        throws DocumentException
    {
        setEncryption(getISOBytes(s), getISOBytes(s1), i, flag ? 1 : 0);
    }

    /**
     * @deprecated Method setEncryption is deprecated
     */

    public void setEncryption(int i, String s, String s1, int j)
        throws DocumentException
    {
        setEncryption(getISOBytes(s), getISOBytes(s1), j, i);
    }

    public boolean isFullCompression()
    {
        return fullCompression;
    }

    public void setFullCompression()
    {
        fullCompression = true;
        setAtLeastPdfVersion('5');
    }

    public int getCompressionLevel()
    {
        return compressionLevel;
    }

    public void setCompressionLevel(int i)
    {
        if(i < 0 || i > 9)
            compressionLevel = -1;
        else
            compressionLevel = i;
    }

    FontDetails addSimple(BaseFont basefont)
    {
        if(basefont.getFontType() == 4)
            return new FontDetails(new PdfName("F" + fontNumber++), ((DocumentFont)basefont).getIndirectReference(), basefont);
        FontDetails fontdetails = (FontDetails)documentFonts.get(basefont);
        if(fontdetails == null)
        {
            PdfXConformanceImp.checkPDFXConformance(this, 4, basefont);
            fontdetails = new FontDetails(new PdfName("F" + fontNumber++), body.getPdfIndirectReference(), basefont);
            documentFonts.put(basefont, fontdetails);
        }
        return fontdetails;
    }

    void eliminateFontSubset(PdfDictionary pdfdictionary)
    {
        Iterator iterator = documentFonts.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            FontDetails fontdetails = (FontDetails)iterator.next();
            if(pdfdictionary.get(fontdetails.getFontName()) != null)
                fontdetails.setSubset(false);
        } while(true);
    }

    PdfName addDirectTemplateSimple(PdfTemplate pdftemplate, PdfName pdfname)
    {
        PdfIndirectReference pdfindirectreference = pdftemplate.getIndirectReference();
        Object aobj[] = (Object[])formXObjects.get(pdfindirectreference);
        PdfName pdfname1 = null;
        try
        {
            if(aobj == null)
            {
                if(pdfname == null)
                {
                    pdfname1 = new PdfName("Xf" + formXObjectsCounter);
                    formXObjectsCounter++;
                } else
                {
                    pdfname1 = pdfname;
                }
                if(pdftemplate.getType() == 2)
                {
                    PdfImportedPage pdfimportedpage = (PdfImportedPage)pdftemplate;
                    PdfReader pdfreader = pdfimportedpage.getPdfReaderInstance().getReader();
                    if(!importedPages.containsKey(pdfreader))
                        importedPages.put(pdfreader, pdfimportedpage.getPdfReaderInstance());
                    pdftemplate = null;
                }
                formXObjects.put(pdfindirectreference, ((Object) (new Object[] {
                    pdfname1, pdftemplate
                })));
            } else
            {
                pdfname1 = (PdfName)aobj[0];
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        return pdfname1;
    }

    public void releaseTemplate(PdfTemplate pdftemplate)
        throws IOException
    {
        PdfIndirectReference pdfindirectreference = pdftemplate.getIndirectReference();
        Object aobj[] = (Object[])formXObjects.get(pdfindirectreference);
        if(aobj == null || aobj[1] == null)
            return;
        PdfTemplate pdftemplate1 = (PdfTemplate)aobj[1];
        if(pdftemplate1.getIndirectReference() instanceof PRIndirectReference)
            return;
        if(pdftemplate1.getType() == 1)
        {
            addToBody(pdftemplate1.getFormXObject(compressionLevel), pdftemplate1.getIndirectReference());
            aobj[1] = null;
        }
    }

    public PdfImportedPage getImportedPage(PdfReader pdfreader, int i)
    {
        PdfReaderInstance pdfreaderinstance = (PdfReaderInstance)importedPages.get(pdfreader);
        if(pdfreaderinstance == null)
        {
            pdfreaderinstance = pdfreader.getPdfReaderInstance(this);
            importedPages.put(pdfreader, pdfreaderinstance);
        }
        return pdfreaderinstance.getImportedPage(i);
    }

    public void freeReader(PdfReader pdfreader)
        throws IOException
    {
        currentPdfReaderInstance = (PdfReaderInstance)importedPages.get(pdfreader);
        if(currentPdfReaderInstance == null)
        {
            return;
        } else
        {
            currentPdfReaderInstance.writeAllPages();
            currentPdfReaderInstance = null;
            importedPages.remove(pdfreader);
            return;
        }
    }

    public int getCurrentDocumentSize()
    {
        return body.offset() + body.size() * 20 + 72;
    }

    protected int getNewObjectNumber(PdfReader pdfreader, int i, int j)
    {
        return currentPdfReaderInstance.getNewObjectNumber(i, j);
    }

    RandomAccessFileOrArray getReaderFile(PdfReader pdfreader)
    {
        return currentPdfReaderInstance.getReaderFile();
    }

    PdfName getColorspaceName()
    {
        return new PdfName("CS" + colorNumber++);
    }

    ColorDetails addSimple(PdfSpotColor pdfspotcolor)
    {
        ColorDetails colordetails = (ColorDetails)documentColors.get(pdfspotcolor);
        if(colordetails == null)
        {
            colordetails = new ColorDetails(getColorspaceName(), body.getPdfIndirectReference(), pdfspotcolor);
            documentColors.put(pdfspotcolor, colordetails);
        }
        return colordetails;
    }

    PdfName addSimplePattern(PdfPatternPainter pdfpatternpainter)
    {
        PdfName pdfname = (PdfName)documentPatterns.get(pdfpatternpainter);
        try
        {
            if(pdfname == null)
            {
                pdfname = new PdfName("P" + patternNumber);
                patternNumber++;
                documentPatterns.put(pdfpatternpainter, pdfname);
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        return pdfname;
    }

    void addSimpleShadingPattern(PdfShadingPattern pdfshadingpattern)
    {
        if(!documentShadingPatterns.containsKey(pdfshadingpattern))
        {
            pdfshadingpattern.setName(patternNumber);
            patternNumber++;
            documentShadingPatterns.put(pdfshadingpattern, null);
            addSimpleShading(pdfshadingpattern.getShading());
        }
    }

    void addSimpleShading(PdfShading pdfshading)
    {
        if(!documentShadings.containsKey(pdfshading))
        {
            documentShadings.put(pdfshading, null);
            pdfshading.setName(documentShadings.size());
        }
    }

    PdfObject[] addSimpleExtGState(PdfDictionary pdfdictionary)
    {
        if(!documentExtGState.containsKey(pdfdictionary))
        {
            PdfXConformanceImp.checkPDFXConformance(this, 6, pdfdictionary);
            documentExtGState.put(pdfdictionary, new PdfObject[] {
                new PdfName("GS" + (documentExtGState.size() + 1)), getPdfIndirectReference()
            });
        }
        return (PdfObject[])documentExtGState.get(pdfdictionary);
    }

    PdfObject[] addSimpleProperty(Object obj, PdfIndirectReference pdfindirectreference)
    {
        if(!documentProperties.containsKey(obj))
        {
            if(obj instanceof PdfOCG)
                PdfXConformanceImp.checkPDFXConformance(this, 7, null);
            documentProperties.put(obj, new PdfObject[] {
                new PdfName("Pr" + (documentProperties.size() + 1)), pdfindirectreference
            });
        }
        return (PdfObject[])documentProperties.get(obj);
    }

    boolean propertyExists(Object obj)
    {
        return documentProperties.containsKey(obj);
    }

    public void setTagged()
    {
        if(open)
        {
            throw new IllegalArgumentException("Tagging must be set before opening the document.");
        } else
        {
            tagged = true;
            return;
        }
    }

    public boolean isTagged()
    {
        return tagged;
    }

    public PdfStructureTreeRoot getStructureTreeRoot()
    {
        if(tagged && structureTreeRoot == null)
            structureTreeRoot = new PdfStructureTreeRoot(this);
        return structureTreeRoot;
    }

    public PdfOCProperties getOCProperties()
    {
        fillOCProperties(true);
        return OCProperties;
    }

    public void addOCGRadioGroup(ArrayList arraylist)
    {
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < arraylist.size(); i++)
        {
            PdfLayer pdflayer = (PdfLayer)arraylist.get(i);
            if(pdflayer.getTitle() == null)
                pdfarray.add(pdflayer.getRef());
        }

        if(pdfarray.size() == 0)
        {
            return;
        } else
        {
            OCGRadioGroup.add(pdfarray);
            return;
        }
    }

    public void lockLayer(PdfLayer pdflayer)
    {
        OCGLocked.add(pdflayer.getRef());
    }

    private static void getOCGOrder(PdfArray pdfarray, PdfLayer pdflayer)
    {
        if(!pdflayer.isOnPanel())
            return;
        if(pdflayer.getTitle() == null)
            pdfarray.add(pdflayer.getRef());
        ArrayList arraylist = pdflayer.getChildren();
        if(arraylist == null)
            return;
        PdfArray pdfarray1 = new PdfArray();
        if(pdflayer.getTitle() != null)
            pdfarray1.add(new PdfString(pdflayer.getTitle(), "UnicodeBig"));
        for(int i = 0; i < arraylist.size(); i++)
            getOCGOrder(pdfarray1, (PdfLayer)arraylist.get(i));

        if(pdfarray1.size() > 0)
            pdfarray.add(pdfarray1);
    }

    private void addASEvent(PdfName pdfname, PdfName pdfname1)
    {
        PdfArray pdfarray = new PdfArray();
        Object obj = documentOCG.iterator();
        do
        {
            if(!((Iterator) (obj)).hasNext())
                break;
            PdfLayer pdflayer = (PdfLayer)((Iterator) (obj)).next();
            PdfDictionary pdfdictionary = (PdfDictionary)pdflayer.get(PdfName.USAGE);
            if(pdfdictionary != null && pdfdictionary.get(pdfname1) != null)
                pdfarray.add(pdflayer.getRef());
        } while(true);
        if(pdfarray.size() == 0)
            return;
        obj = (PdfDictionary)OCProperties.get(PdfName.D);
        PdfArray pdfarray1 = (PdfArray)((PdfDictionary) (obj)).get(PdfName.AS);
        if(pdfarray1 == null)
        {
            pdfarray1 = new PdfArray();
            ((PdfDictionary) (obj)).put(PdfName.AS, pdfarray1);
        }
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.EVENT, pdfname);
        pdfdictionary1.put(PdfName.CATEGORY, new PdfArray(pdfname1));
        pdfdictionary1.put(PdfName.OCGS, pdfarray);
        pdfarray1.add(pdfdictionary1);
    }

    protected void fillOCProperties(boolean flag)
    {
        if(OCProperties == null)
            OCProperties = new PdfOCProperties();
        if(flag)
        {
            OCProperties.remove(PdfName.OCGS);
            OCProperties.remove(PdfName.D);
        }
        if(OCProperties.get(PdfName.OCGS) == null)
        {
            PdfArray pdfarray = new PdfArray();
            PdfLayer pdflayer;
            for(Iterator iterator = documentOCG.iterator(); iterator.hasNext(); pdfarray.add(pdflayer.getRef()))
                pdflayer = (PdfLayer)iterator.next();

            OCProperties.put(PdfName.OCGS, pdfarray);
        }
        if(OCProperties.get(PdfName.D) != null)
            return;
        ArrayList arraylist = new ArrayList(documentOCGorder);
        Object obj = arraylist.iterator();
        do
        {
            if(!((Iterator) (obj)).hasNext())
                break;
            PdfLayer pdflayer1 = (PdfLayer)((Iterator) (obj)).next();
            if(pdflayer1.getParent() != null)
                ((Iterator) (obj)).remove();
        } while(true);
        obj = new PdfArray();
        PdfLayer pdflayer2;
        for(Iterator iterator1 = arraylist.iterator(); iterator1.hasNext(); getOCGOrder(((PdfArray) (obj)), pdflayer2))
            pdflayer2 = (PdfLayer)iterator1.next();

        PdfDictionary pdfdictionary = new PdfDictionary();
        OCProperties.put(PdfName.D, pdfdictionary);
        pdfdictionary.put(PdfName.ORDER, ((PdfObject) (obj)));
        PdfArray pdfarray1 = new PdfArray();
        Iterator iterator2 = documentOCG.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PdfLayer pdflayer3 = (PdfLayer)iterator2.next();
            if(!pdflayer3.isOn())
                pdfarray1.add(pdflayer3.getRef());
        } while(true);
        if(pdfarray1.size() > 0)
            pdfdictionary.put(PdfName.OFF, pdfarray1);
        if(OCGRadioGroup.size() > 0)
            pdfdictionary.put(PdfName.RBGROUPS, OCGRadioGroup);
        if(OCGLocked.size() > 0)
            pdfdictionary.put(PdfName.LOCKED, OCGLocked);
        addASEvent(PdfName.VIEW, PdfName.ZOOM);
        addASEvent(PdfName.VIEW, PdfName.VIEW);
        addASEvent(PdfName.PRINT, PdfName.PRINT);
        addASEvent(PdfName.EXPORT, PdfName.EXPORT);
        pdfdictionary.put(PdfName.LISTMODE, PdfName.VISIBLEPAGES);
    }

    void registerLayer(PdfOCG pdfocg)
    {
        PdfXConformanceImp.checkPDFXConformance(this, 7, null);
        if(pdfocg instanceof PdfLayer)
        {
            PdfLayer pdflayer = (PdfLayer)pdfocg;
            if(pdflayer.getTitle() == null)
            {
                if(!documentOCG.contains(pdfocg))
                {
                    documentOCG.add(pdfocg);
                    documentOCGorder.add(pdfocg);
                }
            } else
            {
                documentOCGorder.add(pdfocg);
            }
        } else
        {
            throw new IllegalArgumentException("Only PdfLayer is accepted.");
        }
    }

    public Rectangle getPageSize()
    {
        return pdf.getPageSize();
    }

    public void setCropBoxSize(Rectangle rectangle)
    {
        pdf.setCropBoxSize(rectangle);
    }

    public void setBoxSize(String s, Rectangle rectangle)
    {
        pdf.setBoxSize(s, rectangle);
    }

    public Rectangle getBoxSize(String s)
    {
        return pdf.getBoxSize(s);
    }

    public void setPageEmpty(boolean flag)
    {
        pdf.setPageEmpty(flag);
    }

    public void setPageAction(PdfName pdfname, PdfAction pdfaction)
        throws DocumentException
    {
        if(!pdfname.equals(PAGE_OPEN) && !pdfname.equals(PAGE_CLOSE))
        {
            throw new DocumentException("Invalid page additional action type: " + pdfname.toString());
        } else
        {
            pdf.setPageAction(pdfname, pdfaction);
            return;
        }
    }

    public void setDuration(int i)
    {
        pdf.setDuration(i);
    }

    public void setTransition(PdfTransition pdftransition)
    {
        pdf.setTransition(pdftransition);
    }

    public void setThumbnail(Image image)
        throws PdfException, DocumentException
    {
        pdf.setThumbnail(image);
    }

    public PdfDictionary getGroup()
    {
        return group;
    }

    public void setGroup(PdfDictionary pdfdictionary)
    {
        group = pdfdictionary;
    }

    public float getSpaceCharRatio()
    {
        return spaceCharRatio;
    }

    public void setSpaceCharRatio(float f)
    {
        if(f < 0.001F)
            spaceCharRatio = 0.001F;
        else
            spaceCharRatio = f;
    }

    public void setRunDirection(int i)
    {
        if(i < 1 || i > 3)
        {
            throw new RuntimeException("Invalid run direction: " + i);
        } else
        {
            runDirection = i;
            return;
        }
    }

    public int getRunDirection()
    {
        return runDirection;
    }

    public float getUserunit()
    {
        return userunit;
    }

    public void setUserunit(float f)
        throws DocumentException
    {
        if(f < 1.0F || f > 75000F)
        {
            throw new DocumentException("UserUnit should be a value between 1 and 75000.");
        } else
        {
            userunit = f;
            setAtLeastPdfVersion('6');
            return;
        }
    }

    public PdfDictionary getDefaultColorspace()
    {
        return defaultColorspace;
    }

    public void setDefaultColorspace(PdfName pdfname, PdfObject pdfobject)
    {
        if(pdfobject == null || pdfobject.isNull())
            defaultColorspace.remove(pdfname);
        defaultColorspace.put(pdfname, pdfobject);
    }

    ColorDetails addSimplePatternColorspace(java.awt.Color color)
    {
        int i;
        i = ExtendedColor.getType(color);
        if(i == 4 || i == 5)
            throw new RuntimeException("An uncolored tile pattern can not have another pattern or shading as color.");
        i;
        JVM INSTR tableswitch 0 3: default 356
    //                   0 56
    //                   1 190
    //                   2 123
    //                   3 257;
           goto _L1 _L2 _L3 _L4 _L5
_L2:
        if(patternColorspaceRGB == null)
        {
            patternColorspaceRGB = new ColorDetails(getColorspaceName(), body.getPdfIndirectReference(), null);
            PdfArray pdfarray = new PdfArray(PdfName.PATTERN);
            pdfarray.add(PdfName.DEVICERGB);
            addToBody(pdfarray, patternColorspaceRGB.getIndirectReference());
        }
        return patternColorspaceRGB;
_L4:
        try
        {
            if(patternColorspaceCMYK == null)
            {
                patternColorspaceCMYK = new ColorDetails(getColorspaceName(), body.getPdfIndirectReference(), null);
                PdfArray pdfarray1 = new PdfArray(PdfName.PATTERN);
                pdfarray1.add(PdfName.DEVICECMYK);
                addToBody(pdfarray1, patternColorspaceCMYK.getIndirectReference());
            }
            return patternColorspaceCMYK;
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.getMessage());
        }
_L3:
        if(patternColorspaceGRAY == null)
        {
            patternColorspaceGRAY = new ColorDetails(getColorspaceName(), body.getPdfIndirectReference(), null);
            PdfArray pdfarray2 = new PdfArray(PdfName.PATTERN);
            pdfarray2.add(PdfName.DEVICEGRAY);
            addToBody(pdfarray2, patternColorspaceGRAY.getIndirectReference());
        }
        return patternColorspaceGRAY;
_L5:
        ColorDetails colordetails = addSimple(((SpotColor)color).getPdfSpotColor());
        ColorDetails colordetails1 = (ColorDetails)documentSpotPatterns.get(colordetails);
        if(colordetails1 == null)
        {
            colordetails1 = new ColorDetails(getColorspaceName(), body.getPdfIndirectReference(), null);
            PdfArray pdfarray3 = new PdfArray(PdfName.PATTERN);
            pdfarray3.add(colordetails.getIndirectReference());
            addToBody(pdfarray3, colordetails1.getIndirectReference());
            documentSpotPatterns.put(colordetails, colordetails1);
        }
        return colordetails1;
_L1:
        throw new RuntimeException("Invalid color type in PdfWriter.addSimplePatternColorspace().");
    }

    public boolean isStrictImageSequence()
    {
        return pdf.isStrictImageSequence();
    }

    public void setStrictImageSequence(boolean flag)
    {
        pdf.setStrictImageSequence(flag);
    }

    public void clearTextWrap()
        throws DocumentException
    {
        pdf.clearTextWrap();
    }

    public PdfName addDirectImageSimple(Image image)
        throws PdfException, DocumentException
    {
        return addDirectImageSimple(image, null);
    }

    public PdfName addDirectImageSimple(Image image, PdfIndirectReference pdfindirectreference)
        throws PdfException, DocumentException
    {
        PdfName pdfname;
        if(images.containsKey(image.getMySerialId()))
        {
            pdfname = (PdfName)images.get(image.getMySerialId());
        } else
        {
            if(image.isImgTemplate())
            {
                pdfname = new PdfName("img" + images.size());
                if(image instanceof ImgWMF)
                    try
                    {
                        ImgWMF imgwmf = (ImgWMF)image;
                        imgwmf.readWMF(PdfTemplate.createTemplate(this, 0.0F, 0.0F));
                    }
                    catch(Exception exception)
                    {
                        throw new DocumentException(exception);
                    }
            } else
            {
                PdfIndirectReference pdfindirectreference1 = image.getDirectReference();
                if(pdfindirectreference1 != null)
                {
                    PdfName pdfname1 = new PdfName("img" + images.size());
                    images.put(image.getMySerialId(), pdfname1);
                    imageDictionary.put(pdfname1, pdfindirectreference1);
                    return pdfname1;
                }
                Image image1 = image.getImageMask();
                PdfIndirectReference pdfindirectreference2 = null;
                if(image1 != null)
                {
                    PdfName pdfname2 = (PdfName)images.get(image1.getMySerialId());
                    pdfindirectreference2 = getImageReference(pdfname2);
                }
                PdfImage pdfimage = new PdfImage(image, "img" + images.size(), pdfindirectreference2);
                if(image instanceof ImgJBIG2)
                {
                    byte abyte0[] = ((ImgJBIG2)image).getGlobalBytes();
                    if(abyte0 != null)
                    {
                        PdfDictionary pdfdictionary = new PdfDictionary();
                        pdfdictionary.put(PdfName.JBIG2GLOBALS, getReferenceJBIG2Globals(abyte0));
                        pdfimage.put(PdfName.DECODEPARMS, pdfdictionary);
                    }
                }
                if(image.hasICCProfile())
                {
                    PdfICCBased pdficcbased = new PdfICCBased(image.getICCProfile(), image.getCompressionLevel());
                    PdfIndirectReference pdfindirectreference3 = add(pdficcbased);
                    PdfArray pdfarray = new PdfArray();
                    pdfarray.add(PdfName.ICCBASED);
                    pdfarray.add(pdfindirectreference3);
                    PdfArray pdfarray1 = pdfimage.getAsArray(PdfName.COLORSPACE);
                    if(pdfarray1 != null)
                    {
                        if(pdfarray1.size() > 1 && PdfName.INDEXED.equals(pdfarray1.getPdfObject(0)))
                            pdfarray1.set(1, pdfarray);
                        else
                            pdfimage.put(PdfName.COLORSPACE, pdfarray);
                    } else
                    {
                        pdfimage.put(PdfName.COLORSPACE, pdfarray);
                    }
                }
                add(pdfimage, pdfindirectreference);
                pdfname = pdfimage.name();
            }
            images.put(image.getMySerialId(), pdfname);
        }
        return pdfname;
    }

    PdfIndirectReference add(PdfImage pdfimage, PdfIndirectReference pdfindirectreference)
        throws PdfException
    {
        if(!imageDictionary.contains(pdfimage.name()))
        {
            PdfXConformanceImp.checkPDFXConformance(this, 5, pdfimage);
            if(pdfindirectreference instanceof PRIndirectReference)
            {
                PRIndirectReference prindirectreference = (PRIndirectReference)pdfindirectreference;
                pdfindirectreference = new PdfIndirectReference(0, getNewObjectNumber(prindirectreference.getReader(), prindirectreference.getNumber(), prindirectreference.getGeneration()));
            }
            try
            {
                if(pdfindirectreference == null)
                    pdfindirectreference = addToBody(pdfimage).getIndirectReference();
                else
                    addToBody(pdfimage, pdfindirectreference);
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
            imageDictionary.put(pdfimage.name(), pdfindirectreference);
            return pdfindirectreference;
        } else
        {
            return (PdfIndirectReference)imageDictionary.get(pdfimage.name());
        }
    }

    PdfIndirectReference getImageReference(PdfName pdfname)
    {
        return (PdfIndirectReference)imageDictionary.get(pdfname);
    }

    protected PdfIndirectReference add(PdfICCBased pdficcbased)
    {
        PdfIndirectObject pdfindirectobject;
        try
        {
            pdfindirectobject = addToBody(pdficcbased);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        return pdfindirectobject.getIndirectReference();
    }

    protected PdfIndirectReference getReferenceJBIG2Globals(byte abyte0[])
    {
        if(abyte0 == null)
            return null;
        for(Iterator iterator = JBIG2Globals.keySet().iterator(); iterator.hasNext();)
        {
            PdfStream pdfstream = (PdfStream)iterator.next();
            if(Arrays.equals(abyte0, pdfstream.getBytes()))
                return (PdfIndirectReference)JBIG2Globals.get(pdfstream);
        }

        PdfStream pdfstream1 = new PdfStream(abyte0);
        PdfIndirectObject pdfindirectobject;
        try
        {
            pdfindirectobject = addToBody(pdfstream1);
        }
        catch(IOException ioexception)
        {
            return null;
        }
        JBIG2Globals.put(pdfstream1, pdfindirectobject.getIndirectReference());
        return pdfindirectobject.getIndirectReference();
    }

    public boolean fitsPage(Table table, float f)
    {
        return pdf.bottom(table) > pdf.indentBottom() + f;
    }

    public boolean fitsPage(Table table)
    {
        return fitsPage(table, 0.0F);
    }

    public boolean isUserProperties()
    {
        return userProperties;
    }

    public void setUserProperties(boolean flag)
    {
        userProperties = flag;
    }

    public boolean isRgbTransparencyBlending()
    {
        return rgbTransparencyBlending;
    }

    public void setRgbTransparencyBlending(boolean flag)
    {
        rgbTransparencyBlending = flag;
    }

    protected PdfDocument pdf;
    protected PdfContentByte directContent;
    protected PdfContentByte directContentUnder;
    protected PdfBody body;
    protected PdfDictionary extraCatalog;
    protected PdfPages root;
    protected ArrayList pageReferences;
    protected int currentPageNumber;
    protected PdfName tabs;
    private PdfPageEvent pageEvent;
    protected int prevxref;
    protected List newBookmarks;
    public static final char VERSION_1_2 = 50;
    public static final char VERSION_1_3 = 51;
    public static final char VERSION_1_4 = 52;
    public static final char VERSION_1_5 = 53;
    public static final char VERSION_1_6 = 54;
    public static final char VERSION_1_7 = 55;
    public static final PdfName PDF_VERSION_1_2 = new PdfName("1.2");
    public static final PdfName PDF_VERSION_1_3 = new PdfName("1.3");
    public static final PdfName PDF_VERSION_1_4 = new PdfName("1.4");
    public static final PdfName PDF_VERSION_1_5 = new PdfName("1.5");
    public static final PdfName PDF_VERSION_1_6 = new PdfName("1.6");
    public static final PdfName PDF_VERSION_1_7 = new PdfName("1.7");
    protected PdfVersionImp pdf_version;
    public static final int PageLayoutSinglePage = 1;
    public static final int PageLayoutOneColumn = 2;
    public static final int PageLayoutTwoColumnLeft = 4;
    public static final int PageLayoutTwoColumnRight = 8;
    public static final int PageLayoutTwoPageLeft = 16;
    public static final int PageLayoutTwoPageRight = 32;
    public static final int PageModeUseNone = 64;
    public static final int PageModeUseOutlines = 128;
    public static final int PageModeUseThumbs = 256;
    public static final int PageModeFullScreen = 512;
    public static final int PageModeUseOC = 1024;
    public static final int PageModeUseAttachments = 2048;
    public static final int HideToolbar = 4096;
    public static final int HideMenubar = 8192;
    public static final int HideWindowUI = 16384;
    public static final int FitWindow = 32768;
    public static final int CenterWindow = 0x10000;
    public static final int DisplayDocTitle = 0x20000;
    public static final int NonFullScreenPageModeUseNone = 0x40000;
    public static final int NonFullScreenPageModeUseOutlines = 0x80000;
    public static final int NonFullScreenPageModeUseThumbs = 0x100000;
    public static final int NonFullScreenPageModeUseOC = 0x200000;
    public static final int DirectionL2R = 0x400000;
    public static final int DirectionR2L = 0x800000;
    public static final int PrintScalingNone = 0x1000000;
    public static final PdfName DOCUMENT_CLOSE;
    public static final PdfName WILL_SAVE;
    public static final PdfName DID_SAVE;
    public static final PdfName WILL_PRINT;
    public static final PdfName DID_PRINT;
    public static final int SIGNATURE_EXISTS = 1;
    public static final int SIGNATURE_APPEND_ONLY = 2;
    protected byte xmpMetadata[];
    public static final int PDFXNONE = 0;
    public static final int PDFX1A2001 = 1;
    public static final int PDFX32002 = 2;
    public static final int PDFA1A = 3;
    public static final int PDFA1B = 4;
    private PdfXConformanceImp pdfxConformance;
    public static final int STANDARD_ENCRYPTION_40 = 0;
    public static final int STANDARD_ENCRYPTION_128 = 1;
    public static final int ENCRYPTION_AES_128 = 2;
    static final int ENCRYPTION_MASK = 7;
    public static final int DO_NOT_ENCRYPT_METADATA = 8;
    public static final int EMBEDDED_FILES_ONLY = 24;
    public static final int ALLOW_PRINTING = 2052;
    public static final int ALLOW_MODIFY_CONTENTS = 8;
    public static final int ALLOW_COPY = 16;
    public static final int ALLOW_MODIFY_ANNOTATIONS = 32;
    public static final int ALLOW_FILL_IN = 256;
    public static final int ALLOW_SCREENREADERS = 512;
    public static final int ALLOW_ASSEMBLY = 1024;
    public static final int ALLOW_DEGRADED_PRINTING = 4;
    /**
     * @deprecated Field AllowPrinting is deprecated
     */
    public static final int AllowPrinting = 2052;
    /**
     * @deprecated Field AllowModifyContents is deprecated
     */
    public static final int AllowModifyContents = 8;
    /**
     * @deprecated Field AllowCopy is deprecated
     */
    public static final int AllowCopy = 16;
    /**
     * @deprecated Field AllowModifyAnnotations is deprecated
     */
    public static final int AllowModifyAnnotations = 32;
    /**
     * @deprecated Field AllowFillIn is deprecated
     */
    public static final int AllowFillIn = 256;
    /**
     * @deprecated Field AllowScreenReaders is deprecated
     */
    public static final int AllowScreenReaders = 512;
    /**
     * @deprecated Field AllowAssembly is deprecated
     */
    public static final int AllowAssembly = 1024;
    /**
     * @deprecated Field AllowDegradedPrinting is deprecated
     */
    public static final int AllowDegradedPrinting = 4;
    /**
     * @deprecated Field STRENGTH40BITS is deprecated
     */
    public static final boolean STRENGTH40BITS = false;
    /**
     * @deprecated Field STRENGTH128BITS is deprecated
     */
    public static final boolean STRENGTH128BITS = true;
    protected PdfEncryption crypto;
    protected boolean fullCompression;
    protected int compressionLevel;
    protected LinkedHashMap documentFonts;
    protected int fontNumber;
    protected HashMap formXObjects;
    protected int formXObjectsCounter;
    protected HashMap importedPages;
    protected PdfReaderInstance currentPdfReaderInstance;
    protected HashMap documentColors;
    protected int colorNumber;
    protected HashMap documentPatterns;
    protected int patternNumber;
    protected HashMap documentShadingPatterns;
    protected HashMap documentShadings;
    protected HashMap documentExtGState;
    protected HashMap documentProperties;
    protected boolean tagged;
    protected PdfStructureTreeRoot structureTreeRoot;
    protected HashSet documentOCG;
    protected ArrayList documentOCGorder;
    protected PdfOCProperties OCProperties;
    protected PdfArray OCGRadioGroup;
    protected PdfArray OCGLocked;
    public static final PdfName PAGE_OPEN;
    public static final PdfName PAGE_CLOSE;
    protected PdfDictionary group;
    public static final float SPACE_CHAR_RATIO_DEFAULT = 2.5F;
    public static final float NO_SPACE_CHAR_RATIO = 1E+007F;
    private float spaceCharRatio;
    public static final int RUN_DIRECTION_DEFAULT = 0;
    public static final int RUN_DIRECTION_NO_BIDI = 1;
    public static final int RUN_DIRECTION_LTR = 2;
    public static final int RUN_DIRECTION_RTL = 3;
    protected int runDirection;
    protected float userunit;
    protected PdfDictionary defaultColorspace;
    protected HashMap documentSpotPatterns;
    protected ColorDetails patternColorspaceRGB;
    protected ColorDetails patternColorspaceGRAY;
    protected ColorDetails patternColorspaceCMYK;
    protected PdfDictionary imageDictionary;
    private HashMap images;
    protected HashMap JBIG2Globals;
    private boolean userProperties;
    private boolean rgbTransparencyBlending;

    static 
    {
        DOCUMENT_CLOSE = PdfName.WC;
        WILL_SAVE = PdfName.WS;
        DID_SAVE = PdfName.DS;
        WILL_PRINT = PdfName.WP;
        DID_PRINT = PdfName.DP;
        PAGE_OPEN = PdfName.O;
        PAGE_CLOSE = PdfName.C;
    }
}

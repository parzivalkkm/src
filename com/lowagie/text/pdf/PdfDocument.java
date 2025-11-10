// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Anchor;
import com.lowagie.text.Annotation;
import com.lowagie.text.BadElementException;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.List;
import com.lowagie.text.ListItem;
import com.lowagie.text.MarkedObject;
import com.lowagie.text.MarkedSection;
import com.lowagie.text.Meta;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Section;
import com.lowagie.text.SimpleTable;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.collection.PdfCollection;
import com.lowagie.text.pdf.draw.DrawInterface;
import com.lowagie.text.pdf.internal.PdfAnnotationsImp;
import com.lowagie.text.pdf.internal.PdfVersionImp;
import com.lowagie.text.pdf.internal.PdfViewerPreferencesImp;
import java.awt.Color;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfChunk, PdfAction, PdfPTable, PdfPCell, 
//            PdfDestination, PdfOutline, MultiColumnText, PdfLine, 
//            PdfXConformanceException, PdfRectangle, PdfDictionary, PdfPage, 
//            PdfStream, PdfArray, PdfNumber, PdfContents, 
//            PageResources, PdfContentByte, PdfFont, PdfAnnotation, 
//            PdfTextArray, PdfIndirectReference, PdfString, ColumnText, 
//            PdfTable, PdfCell, PdfException, PdfWriter, 
//            PdfPageEvent, PdfName, PdfEncryption, PdfIndirectObject, 
//            PdfTransition, BaseFont, PdfFormField, PdfPageLabels, 
//            PdfFileSpecification, PdfEncodings, PdfObject, PdfAcroForm, 
//            PdfNameTree, PdfDate

public class PdfDocument extends Document
{
    protected static class RenderingContext
    {

        public int consumeRowspan(PdfCell pdfcell)
        {
            if(pdfcell.rowspan() == 1)
                return 1;
            Integer integer = (Integer)rowspanMap.get(pdfcell);
            if(integer == null)
                integer = new Integer(pdfcell.rowspan());
            integer = new Integer(integer.intValue() - 1);
            rowspanMap.put(pdfcell, integer);
            if(integer.intValue() < 1)
                return 1;
            else
                return integer.intValue();
        }

        public int currentRowspan(PdfCell pdfcell)
        {
            Integer integer = (Integer)rowspanMap.get(pdfcell);
            if(integer == null)
                return pdfcell.rowspan();
            else
                return integer.intValue();
        }

        public int cellRendered(PdfCell pdfcell, int i)
        {
            Integer integer = (Integer)pageMap.get(pdfcell);
            if(integer == null)
                integer = new Integer(1);
            else
                integer = new Integer(integer.intValue() + 1);
            pageMap.put(pdfcell, integer);
            Integer integer1 = new Integer(i);
            Object obj = (Set)pageMap.get(integer1);
            if(obj == null)
            {
                obj = new HashSet();
                pageMap.put(integer1, obj);
            }
            ((Set) (obj)).add(pdfcell);
            return integer.intValue();
        }

        public int numCellRendered(PdfCell pdfcell)
        {
            Integer integer = (Integer)pageMap.get(pdfcell);
            if(integer == null)
                integer = new Integer(0);
            return integer.intValue();
        }

        public boolean isCellRenderedOnPage(PdfCell pdfcell, int i)
        {
            Integer integer = new Integer(i);
            Set set = (Set)pageMap.get(integer);
            if(set != null)
                return set.contains(pdfcell);
            else
                return false;
        }

        float pagetop;
        float oldHeight;
        PdfContentByte cellGraphics;
        float lostTableBottom;
        float maxCellBottom;
        float maxCellHeight;
        Map rowspanMap;
        Map pageMap;
        public PdfTable table;

        protected RenderingContext()
        {
            pagetop = -1F;
            oldHeight = -1F;
            cellGraphics = null;
            pageMap = new HashMap();
        }
    }

    public static class Indentation
    {

        float indentLeft;
        float sectionIndentLeft;
        float listIndentLeft;
        float imageIndentLeft;
        float indentRight;
        float sectionIndentRight;
        float imageIndentRight;
        float indentTop;
        float indentBottom;

        public Indentation()
        {
            indentLeft = 0.0F;
            sectionIndentLeft = 0.0F;
            listIndentLeft = 0.0F;
            imageIndentLeft = 0.0F;
            indentRight = 0.0F;
            sectionIndentRight = 0.0F;
            imageIndentRight = 0.0F;
            indentTop = 0.0F;
            indentBottom = 0.0F;
        }
    }

    static class PdfCatalog extends PdfDictionary
    {

        void addNames(TreeMap treemap, HashMap hashmap, HashMap hashmap1, PdfWriter pdfwriter)
        {
            if(treemap.isEmpty() && hashmap.isEmpty() && hashmap1.isEmpty())
                return;
            try
            {
                PdfDictionary pdfdictionary = new PdfDictionary();
                if(!treemap.isEmpty())
                {
                    PdfArray pdfarray = new PdfArray();
                    Iterator iterator = treemap.entrySet().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                        String s = (String)entry.getKey();
                        Object aobj[] = (Object[])entry.getValue();
                        if(aobj[2] != null)
                        {
                            PdfIndirectReference pdfindirectreference = (PdfIndirectReference)aobj[1];
                            pdfarray.add(new PdfString(s, null));
                            pdfarray.add(pdfindirectreference);
                        }
                    } while(true);
                    if(pdfarray.size() > 0)
                    {
                        PdfDictionary pdfdictionary2 = new PdfDictionary();
                        pdfdictionary2.put(PdfName.NAMES, pdfarray);
                        pdfdictionary.put(PdfName.DESTS, pdfwriter.addToBody(pdfdictionary2).getIndirectReference());
                    }
                }
                if(!hashmap.isEmpty())
                {
                    PdfDictionary pdfdictionary1 = PdfNameTree.writeTree(hashmap, pdfwriter);
                    pdfdictionary.put(PdfName.JAVASCRIPT, pdfwriter.addToBody(pdfdictionary1).getIndirectReference());
                }
                if(!hashmap1.isEmpty())
                    pdfdictionary.put(PdfName.EMBEDDEDFILES, pdfwriter.addToBody(PdfNameTree.writeTree(hashmap1, pdfwriter)).getIndirectReference());
                if(pdfdictionary.size() > 0)
                    put(PdfName.NAMES, pdfwriter.addToBody(pdfdictionary).getIndirectReference());
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
        }

        void setOpenAction(PdfAction pdfaction)
        {
            put(PdfName.OPENACTION, pdfaction);
        }

        void setAdditionalActions(PdfDictionary pdfdictionary)
        {
            try
            {
                put(PdfName.AA, writer.addToBody(pdfdictionary).getIndirectReference());
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        }

        PdfWriter writer;

        PdfCatalog(PdfIndirectReference pdfindirectreference, PdfWriter pdfwriter)
        {
            super(CATALOG);
            writer = pdfwriter;
            put(PdfName.PAGES, pdfindirectreference);
        }
    }

    public static class PdfInfo extends PdfDictionary
    {

        void addTitle(String s)
        {
            put(PdfName.TITLE, new PdfString(s, "UnicodeBig"));
        }

        void addSubject(String s)
        {
            put(PdfName.SUBJECT, new PdfString(s, "UnicodeBig"));
        }

        void addKeywords(String s)
        {
            put(PdfName.KEYWORDS, new PdfString(s, "UnicodeBig"));
        }

        void addAuthor(String s)
        {
            put(PdfName.AUTHOR, new PdfString(s, "UnicodeBig"));
        }

        void addCreator(String s)
        {
            put(PdfName.CREATOR, new PdfString(s, "UnicodeBig"));
        }

        void addProducer()
        {
            put(PdfName.PRODUCER, new PdfString(Document.getVersion()));
        }

        void addCreationDate()
        {
            PdfDate pdfdate = new PdfDate();
            put(PdfName.CREATIONDATE, pdfdate);
            put(PdfName.MODDATE, pdfdate);
        }

        void addkey(String s, String s1)
        {
            if(s.equals("Producer") || s.equals("CreationDate"))
            {
                return;
            } else
            {
                put(new PdfName(s), new PdfString(s1, "UnicodeBig"));
                return;
            }
        }

        PdfInfo()
        {
            addProducer();
            addCreationDate();
        }

        PdfInfo(String s, String s1, String s2)
        {
            this();
            addTitle(s1);
            addSubject(s2);
            addAuthor(s);
        }
    }


    public PdfDocument()
    {
        leading = 0.0F;
        alignment = 0;
        currentHeight = 0.0F;
        isSectionTitle = false;
        leadingCount = 0;
        anchorAction = null;
        xmpMetadata = null;
        firstPageEvent = true;
        line = null;
        lines = new ArrayList();
        lastElementType = -1;
        indentation = new Indentation();
        info = new PdfInfo();
        viewerPreferences = new PdfViewerPreferencesImp();
        localDestinations = new TreeMap();
        documentLevelJS = new HashMap();
        documentFileAttachment = new HashMap();
        nextPageSize = null;
        thisBoxSize = new HashMap();
        boxSize = new HashMap();
        pageEmpty = true;
        duration = -1;
        transition = null;
        pageAA = null;
        strictImageSequence = false;
        imageEnd = -1F;
        imageWait = null;
        addProducer();
        addCreationDate();
    }

    public void addWriter(PdfWriter pdfwriter)
        throws DocumentException
    {
        if(writer == null)
        {
            writer = pdfwriter;
            annotationsImp = new PdfAnnotationsImp(pdfwriter);
            return;
        } else
        {
            throw new DocumentException("You can only add a writer to a PdfDocument once.");
        }
    }

    public float getLeading()
    {
        return leading;
    }

    public boolean add(Element element)
        throws DocumentException
    {
        if(writer != null && writer.isPaused())
            return false;
        element.type();
        JVM INSTR tableswitch 0 55: default 2273
    //                   0 264
    //                   1 288
    //                   2 305
    //                   3 322
    //                   4 339
    //                   5 373
    //                   6 383
    //                   7 356
    //                   8 2273
    //                   9 2273
    //                   10 393
    //                   11 672
    //                   12 714
    //                   13 1135
    //                   14 1573
    //                   15 1668
    //                   16 1135
    //                   17 469
    //                   18 2273
    //                   19 2273
    //                   20 2273
    //                   21 2273
    //                   22 1981
    //                   23 1870
    //                   24 2273
    //                   25 2273
    //                   26 2273
    //                   27 2273
    //                   28 2273
    //                   29 539
    //                   30 1849
    //                   31 2273
    //                   32 2159
    //                   33 2159
    //                   34 2159
    //                   35 2159
    //                   36 2159
    //                   37 2273
    //                   38 2273
    //                   39 2273
    //                   40 1915
    //                   41 2273
    //                   42 2273
    //                   43 2273
    //                   44 2273
    //                   45 2273
    //                   46 2273
    //                   47 2273
    //                   48 2273
    //                   49 2273
    //                   50 2234
    //                   51 2273
    //                   52 2273
    //                   53 2273
    //                   54 2273
    //                   55 2170;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L8 _L9 _L1 _L1 _L10 _L11 _L12 _L13 _L14 _L15 _L13 _L16 _L1 _L1 _L1 _L1 _L17 _L18 _L1 _L1 _L1 _L1 _L1 _L19 _L20 _L1 _L21 _L21 _L21 _L21 _L21 _L1 _L1 _L1 _L22 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L23 _L1 _L1 _L1 _L1 _L24
_L2:
        info.addkey(((Meta)element).getName(), ((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L3:
        info.addTitle(((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L4:
        info.addSubject(((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L5:
        info.addKeywords(((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L6:
        info.addAuthor(((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L9:
        info.addCreator(((Meta)element).getContent());
        break; /* Loop/switch isn't completed */
_L7:
        info.addProducer();
        break; /* Loop/switch isn't completed */
_L8:
        info.addCreationDate();
        break; /* Loop/switch isn't completed */
_L10:
        if(line == null)
            carriageReturn();
        PdfChunk pdfchunk = new PdfChunk((Chunk)element, anchorAction);
        PdfChunk pdfchunk1;
        while((pdfchunk1 = line.add(pdfchunk)) != null) 
        {
            carriageReturn();
            pdfchunk = pdfchunk1;
            pdfchunk.trimFirstSpace();
        }
        pageEmpty = false;
        if(pdfchunk.isAttribute("NEWPAGE"))
            newPage();
        break; /* Loop/switch isn't completed */
_L16:
        leadingCount++;
        Anchor anchor = (Anchor)element;
        String s = anchor.getReference();
        leading = anchor.getLeading();
        if(s != null)
            anchorAction = new PdfAction(s);
        element.process(this);
        anchorAction = null;
        leadingCount--;
        break; /* Loop/switch isn't completed */
_L19:
        if(line == null)
            carriageReturn();
        Annotation annotation = (Annotation)element;
        Rectangle rectangle1 = new Rectangle(0.0F, 0.0F);
        if(line != null)
            rectangle1 = new Rectangle(annotation.llx(indentRight() - line.widthLeft()), annotation.lly(indentTop() - currentHeight), annotation.urx((indentRight() - line.widthLeft()) + 20F), annotation.ury(indentTop() - currentHeight - 20F));
        PdfAnnotation pdfannotation = PdfAnnotationsImp.convertAnnotation(writer, annotation, rectangle1);
        annotationsImp.addPlainAnnotation(pdfannotation);
        pageEmpty = false;
        break; /* Loop/switch isn't completed */
_L11:
        leadingCount++;
        leading = ((Phrase)element).getLeading();
        element.process(this);
        leadingCount--;
        break; /* Loop/switch isn't completed */
_L12:
        leadingCount++;
        Paragraph paragraph = (Paragraph)element;
        addSpacing(paragraph.getSpacingBefore(), leading, paragraph.getFont());
        alignment = paragraph.getAlignment();
        leading = paragraph.getTotalLeading();
        carriageReturn();
        if(currentHeight + line.height() + leading > indentTop() - indentBottom())
            newPage();
        indentation.indentLeft += paragraph.getIndentationLeft();
        indentation.indentRight += paragraph.getIndentationRight();
        carriageReturn();
        PdfPageEvent pdfpageevent = writer.getPageEvent();
        if(pdfpageevent != null && !isSectionTitle)
            pdfpageevent.onParagraph(writer, this, indentTop() - currentHeight);
        if(paragraph.getKeepTogether())
        {
            carriageReturn();
            PdfPTable pdfptable3 = new PdfPTable(1);
            pdfptable3.setWidthPercentage(100F);
            PdfPCell pdfpcell = new PdfPCell();
            pdfpcell.addElement(paragraph);
            pdfpcell.setBorder(0);
            pdfpcell.setPadding(0.0F);
            pdfptable3.addCell(pdfpcell);
            indentation.indentLeft -= paragraph.getIndentationLeft();
            indentation.indentRight -= paragraph.getIndentationRight();
            add(((Element) (pdfptable3)));
            indentation.indentLeft += paragraph.getIndentationLeft();
            indentation.indentRight += paragraph.getIndentationRight();
        } else
        {
            line.setExtraIndent(paragraph.getFirstLineIndent());
            element.process(this);
            carriageReturn();
            addSpacing(paragraph.getSpacingAfter(), paragraph.getTotalLeading(), paragraph.getFont());
        }
        if(pdfpageevent != null && !isSectionTitle)
            pdfpageevent.onParagraphEnd(writer, this, indentTop() - currentHeight);
        alignment = 0;
        indentation.indentLeft -= paragraph.getIndentationLeft();
        indentation.indentRight -= paragraph.getIndentationRight();
        carriageReturn();
        leadingCount--;
        break; /* Loop/switch isn't completed */
_L13:
        Section section = (Section)element;
        PdfPageEvent pdfpageevent1 = writer.getPageEvent();
        boolean flag = section.isNotAddedYet() && section.getTitle() != null;
        if(section.isTriggerNewPage())
            newPage();
        if(flag)
        {
            float f2 = indentTop() - currentHeight;
            int i = pageSize.getRotation();
            if(i == 90 || i == 180)
                f2 = pageSize.getHeight() - f2;
            PdfDestination pdfdestination = new PdfDestination(2, f2);
            for(; currentOutline.level() >= section.getDepth(); currentOutline = currentOutline.parent());
            PdfOutline pdfoutline = new PdfOutline(currentOutline, pdfdestination, section.getBookmarkTitle(), section.isBookmarkOpen());
            currentOutline = pdfoutline;
        }
        carriageReturn();
        indentation.sectionIndentLeft += section.getIndentationLeft();
        indentation.sectionIndentRight += section.getIndentationRight();
        if(section.isNotAddedYet() && pdfpageevent1 != null)
            if(element.type() == 16)
                pdfpageevent1.onChapter(writer, this, indentTop() - currentHeight, section.getTitle());
            else
                pdfpageevent1.onSection(writer, this, indentTop() - currentHeight, section.getDepth(), section.getTitle());
        if(flag)
        {
            isSectionTitle = true;
            add(((Element) (section.getTitle())));
            isSectionTitle = false;
        }
        indentation.sectionIndentLeft += section.getIndentation();
        element.process(this);
        flushLines();
        indentation.sectionIndentLeft -= section.getIndentationLeft() + section.getIndentation();
        indentation.sectionIndentRight -= section.getIndentationRight();
        if(!section.isComplete() || pdfpageevent1 == null)
            break; /* Loop/switch isn't completed */
        if(element.type() == 16)
            pdfpageevent1.onChapterEnd(writer, this, indentTop() - currentHeight);
        else
            pdfpageevent1.onSectionEnd(writer, this, indentTop() - currentHeight);
        break; /* Loop/switch isn't completed */
_L14:
        List list = (List)element;
        if(list.isAlignindent())
            list.normalizeIndentation();
        indentation.listIndentLeft += list.getIndentationLeft();
        indentation.indentRight += list.getIndentationRight();
        element.process(this);
        indentation.listIndentLeft -= list.getIndentationLeft();
        indentation.indentRight -= list.getIndentationRight();
        carriageReturn();
        break; /* Loop/switch isn't completed */
_L15:
        leadingCount++;
        ListItem listitem = (ListItem)element;
        addSpacing(listitem.getSpacingBefore(), leading, listitem.getFont());
        alignment = listitem.getAlignment();
        indentation.listIndentLeft += listitem.getIndentationLeft();
        indentation.indentRight += listitem.getIndentationRight();
        leading = listitem.getTotalLeading();
        carriageReturn();
        line.setListItem(listitem);
        element.process(this);
        addSpacing(listitem.getSpacingAfter(), listitem.getTotalLeading(), listitem.getFont());
        if(line.hasToBeJustified())
            line.resetAlignment();
        carriageReturn();
        indentation.listIndentLeft -= listitem.getIndentationLeft();
        indentation.indentRight -= listitem.getIndentationRight();
        leadingCount--;
        break; /* Loop/switch isn't completed */
_L20:
        Rectangle rectangle = (Rectangle)element;
        graphics.rectangle(rectangle);
        pageEmpty = false;
        break; /* Loop/switch isn't completed */
_L18:
        PdfPTable pdfptable = (PdfPTable)element;
        if(pdfptable.size() > pdfptable.getHeaderRows())
        {
            ensureNewLine();
            flushLines();
            addPTable(pdfptable);
            pageEmpty = false;
            newLine();
        }
        break; /* Loop/switch isn't completed */
_L22:
        ensureNewLine();
        flushLines();
        MultiColumnText multicolumntext = (MultiColumnText)element;
        float f = multicolumntext.write(writer.getDirectContent(), this, indentTop() - currentHeight);
        currentHeight += f;
        text.moveText(0.0F, -1F * f);
        pageEmpty = false;
        break; /* Loop/switch isn't completed */
_L17:
        if(element instanceof SimpleTable)
        {
            PdfPTable pdfptable1 = ((SimpleTable)element).createPdfPTable();
            if(pdfptable1.size() > pdfptable1.getHeaderRows())
            {
                ensureNewLine();
                flushLines();
                addPTable(pdfptable1);
                pageEmpty = false;
            }
            break; /* Loop/switch isn't completed */
        }
        if(!(element instanceof Table)) goto _L26; else goto _L25
_L25:
        PdfPTable pdfptable2 = ((Table)element).createPdfPTable();
        if(pdfptable2.size() <= pdfptable2.getHeaderRows())
            break; /* Loop/switch isn't completed */
        float f1;
        try
        {
            ensureNewLine();
            flushLines();
            addPTable(pdfptable2);
            pageEmpty = false;
            break; /* Loop/switch isn't completed */
        }
        catch(BadElementException badelementexception)
        {
            f1 = ((Table)element).getOffset();
        }
        if(Float.isNaN(f1))
            f1 = leading;
        carriageReturn();
        lines.add(new PdfLine(indentLeft(), indentRight(), alignment, f1));
        currentHeight += f1;
        addPdfTable((Table)element);
        break; /* Loop/switch isn't completed */
_L26:
        return false;
_L21:
        add((Image)element);
        break; /* Loop/switch isn't completed */
_L24:
        DrawInterface drawinterface = (DrawInterface)element;
        drawinterface.draw(graphics, indentLeft(), indentBottom(), indentRight(), indentTop(), indentTop() - currentHeight - (leadingCount <= 0 ? 0.0F : leading));
        pageEmpty = false;
        break; /* Loop/switch isn't completed */
_L23:
        if(element instanceof MarkedSection)
        {
            MarkedObject markedobject = ((MarkedSection)element).getTitle();
            if(markedobject != null)
                markedobject.process(this);
        }
        MarkedObject markedobject1 = (MarkedObject)element;
        markedobject1.process(this);
        break; /* Loop/switch isn't completed */
_L1:
        return false;
        try
        {
            lastElementType = element.type();
            return true;
        }
        catch(Exception exception)
        {
            throw new DocumentException(exception);
        }
    }

    public void open()
    {
        if(!open)
        {
            super.open();
            writer.open();
            rootOutline = new PdfOutline(writer);
            currentOutline = rootOutline;
        }
        try
        {
            initPage();
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    public void close()
    {
        if(close)
            return;
        try
        {
            boolean flag = imageWait != null;
            newPage();
            if(imageWait != null || flag)
                newPage();
            if(annotationsImp.hasUnusedAnnotations())
                throw new RuntimeException("Not all annotations could be added to the document (the document doesn't have enough pages).");
            PdfPageEvent pdfpageevent = writer.getPageEvent();
            if(pdfpageevent != null)
                pdfpageevent.onCloseDocument(writer, this);
            super.close();
            writer.addLocalDestinations(localDestinations);
            calculateOutlineCount();
            writeOutlines();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        writer.close();
    }

    public void setXmpMetadata(byte abyte0[])
    {
        xmpMetadata = abyte0;
    }

    public boolean newPage()
    {
        lastElementType = -1;
        if(writer == null || writer.getDirectContent().size() == 0 && writer.getDirectContentUnder().size() == 0 && (pageEmpty || writer.isPaused()))
        {
            setNewPageSizeAndMargins();
            return false;
        }
        if(!open || close)
            throw new RuntimeException("The document isn't open.");
        PdfPageEvent pdfpageevent = writer.getPageEvent();
        if(pdfpageevent != null)
            pdfpageevent.onEndPage(writer, this);
        super.newPage();
        indentation.imageIndentLeft = 0.0F;
        indentation.imageIndentRight = 0.0F;
        try
        {
            flushLines();
            int i = pageSize.getRotation();
            if(writer.isPdfX())
            {
                if(thisBoxSize.containsKey("art") && thisBoxSize.containsKey("trim"))
                    throw new PdfXConformanceException("Only one of ArtBox or TrimBox can exist in the page.");
                if(!thisBoxSize.containsKey("art") && !thisBoxSize.containsKey("trim"))
                    if(thisBoxSize.containsKey("crop"))
                        thisBoxSize.put("trim", thisBoxSize.get("crop"));
                    else
                        thisBoxSize.put("trim", new PdfRectangle(pageSize, pageSize.getRotation()));
            }
            pageResources.addDefaultColorDiff(writer.getDefaultColorspace());
            if(writer.isRgbTransparencyBlending())
            {
                PdfDictionary pdfdictionary = new PdfDictionary();
                pdfdictionary.put(PdfName.CS, PdfName.DEVICERGB);
                pageResources.addDefaultColorDiff(pdfdictionary);
            }
            PdfDictionary pdfdictionary1 = pageResources.getResources();
            PdfPage pdfpage = new PdfPage(new PdfRectangle(pageSize, i), thisBoxSize, pdfdictionary1, i);
            pdfpage.put(PdfName.TABS, writer.getTabs());
            if(xmpMetadata != null)
            {
                PdfStream pdfstream = new PdfStream(xmpMetadata);
                pdfstream.put(PdfName.TYPE, PdfName.METADATA);
                pdfstream.put(PdfName.SUBTYPE, PdfName.XML);
                PdfEncryption pdfencryption = writer.getEncryption();
                if(pdfencryption != null && !pdfencryption.isMetadataEncrypted())
                {
                    PdfArray pdfarray1 = new PdfArray();
                    pdfarray1.add(PdfName.CRYPT);
                    pdfstream.put(PdfName.FILTER, pdfarray1);
                }
                pdfpage.put(PdfName.METADATA, writer.addToBody(pdfstream).getIndirectReference());
            }
            if(transition != null)
            {
                pdfpage.put(PdfName.TRANS, transition.getTransitionDictionary());
                transition = null;
            }
            if(duration > 0)
            {
                pdfpage.put(PdfName.DUR, new PdfNumber(duration));
                duration = 0;
            }
            if(pageAA != null)
            {
                pdfpage.put(PdfName.AA, writer.addToBody(pageAA).getIndirectReference());
                pageAA = null;
            }
            if(thumb != null)
            {
                pdfpage.put(PdfName.THUMB, thumb);
                thumb = null;
            }
            if(writer.getUserunit() > 0.0F)
                pdfpage.put(PdfName.USERUNIT, new PdfNumber(writer.getUserunit()));
            if(annotationsImp.hasUnusedAnnotations())
            {
                PdfArray pdfarray = annotationsImp.rotateAnnotations(writer, pageSize);
                if(pdfarray.size() != 0)
                    pdfpage.put(PdfName.ANNOTS, pdfarray);
            }
            if(writer.isTagged())
                pdfpage.put(PdfName.STRUCTPARENTS, new PdfNumber(writer.getCurrentPageNumber() - 1));
            if(text.size() > textEmptySize)
                text.endText();
            else
                text = null;
            writer.add(pdfpage, new PdfContents(writer.getDirectContentUnder(), graphics, text, writer.getDirectContent(), pageSize));
            initPage();
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        return true;
    }

    public boolean setPageSize(Rectangle rectangle)
    {
        if(writer != null && writer.isPaused())
        {
            return false;
        } else
        {
            nextPageSize = new Rectangle(rectangle);
            return true;
        }
    }

    public boolean setMargins(float f, float f1, float f2, float f3)
    {
        if(writer != null && writer.isPaused())
        {
            return false;
        } else
        {
            nextMarginLeft = f;
            nextMarginRight = f1;
            nextMarginTop = f2;
            nextMarginBottom = f3;
            return true;
        }
    }

    public boolean setMarginMirroring(boolean flag)
    {
        if(writer != null && writer.isPaused())
            return false;
        else
            return super.setMarginMirroring(flag);
    }

    public void setPageCount(int i)
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.setPageCount(i);
            return;
        }
    }

    public void resetPageCount()
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.resetPageCount();
            return;
        }
    }

    public void setHeader(HeaderFooter headerfooter)
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.setHeader(headerfooter);
            return;
        }
    }

    public void resetHeader()
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.resetHeader();
            return;
        }
    }

    public void setFooter(HeaderFooter headerfooter)
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.setFooter(headerfooter);
            return;
        }
    }

    public void resetFooter()
    {
        if(writer != null && writer.isPaused())
        {
            return;
        } else
        {
            super.resetFooter();
            return;
        }
    }

    protected void initPage()
        throws DocumentException
    {
        pageN++;
        annotationsImp.resetAnnotations();
        pageResources = new PageResources();
        writer.resetContent();
        graphics = new PdfContentByte(writer);
        text = new PdfContentByte(writer);
        text.reset();
        text.beginText();
        textEmptySize = text.size();
        markPoint = 0;
        setNewPageSizeAndMargins();
        imageEnd = -1F;
        indentation.imageIndentRight = 0.0F;
        indentation.imageIndentLeft = 0.0F;
        indentation.indentBottom = 0.0F;
        indentation.indentTop = 0.0F;
        currentHeight = 0.0F;
        thisBoxSize = new HashMap(boxSize);
        if(pageSize.getBackgroundColor() != null || pageSize.hasBorders() || pageSize.getBorderColor() != null)
            add(pageSize);
        float f = leading;
        int i = alignment;
        doFooter();
        text.moveText(left(), top());
        doHeader();
        pageEmpty = true;
        try
        {
            if(imageWait != null)
            {
                add(imageWait);
                imageWait = null;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        leading = f;
        alignment = i;
        carriageReturn();
        PdfPageEvent pdfpageevent = writer.getPageEvent();
        if(pdfpageevent != null)
        {
            if(firstPageEvent)
                pdfpageevent.onOpenDocument(writer, this);
            pdfpageevent.onStartPage(writer, this);
        }
        firstPageEvent = false;
    }

    protected void newLine()
        throws DocumentException
    {
        lastElementType = -1;
        carriageReturn();
        if(lines != null && !lines.isEmpty())
        {
            lines.add(line);
            currentHeight += line.height();
        }
        line = new PdfLine(indentLeft(), indentRight(), alignment, leading);
    }

    protected void carriageReturn()
    {
        if(lines == null)
            lines = new ArrayList();
        if(line != null)
            if(currentHeight + line.height() + leading < indentTop() - indentBottom())
            {
                if(line.size() > 0)
                {
                    currentHeight += line.height();
                    lines.add(line);
                    pageEmpty = false;
                }
            } else
            {
                newPage();
            }
        if(imageEnd > -1F && currentHeight > imageEnd)
        {
            imageEnd = -1F;
            indentation.imageIndentRight = 0.0F;
            indentation.imageIndentLeft = 0.0F;
        }
        line = new PdfLine(indentLeft(), indentRight(), alignment, leading);
    }

    public float getVerticalPosition(boolean flag)
    {
        if(flag)
            ensureNewLine();
        return top() - currentHeight - indentation.indentTop;
    }

    protected void ensureNewLine()
    {
        try
        {
            if(lastElementType == 11 || lastElementType == 10)
            {
                newLine();
                flushLines();
            }
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
    }

    protected float flushLines()
        throws DocumentException
    {
        if(lines == null)
            return 0.0F;
        if(line != null && line.size() > 0)
        {
            lines.add(line);
            line = new PdfLine(indentLeft(), indentRight(), alignment, leading);
        }
        if(lines.isEmpty())
            return 0.0F;
        Object aobj[] = new Object[2];
        Object obj = null;
        float f = 0.0F;
        Float float1 = new Float(0.0F);
        aobj[1] = float1;
        float f1;
        for(Iterator iterator = lines.iterator(); iterator.hasNext(); text.moveText(-f1, 0.0F))
        {
            PdfLine pdfline = (PdfLine)iterator.next();
            f1 = (pdfline.indentLeft() - indentLeft()) + indentation.indentLeft + indentation.listIndentLeft + indentation.sectionIndentLeft;
            text.moveText(f1, -pdfline.height());
            if(pdfline.listSymbol() != null)
                ColumnText.showTextAligned(graphics, 0, new Phrase(pdfline.listSymbol()), text.getXTLM() - pdfline.listIndent(), text.getYTLM(), 0.0F);
            aobj[0] = obj;
            writeLineToContent(pdfline, text, graphics, aobj, writer.getSpaceCharRatio());
            obj = (PdfFont)aobj[0];
            f += pdfline.height();
        }

        lines = new ArrayList();
        return f;
    }

    void writeLineToContent(PdfLine pdfline, PdfContentByte pdfcontentbyte, PdfContentByte pdfcontentbyte1, Object aobj[], float f)
        throws DocumentException
    {
        PdfFont pdffont = (PdfFont)aobj[0];
        float f1 = ((Float)aobj[1]).floatValue();
        float f2 = 0.0F;
        float f3 = 1.0F;
        float f5 = (0.0F / 0.0F);
        float f6 = 0.0F;
        float f7 = 0.0F;
        float f8 = 0.0F;
        int i = pdfline.numberOfSpaces();
        int j = pdfline.GetLineLengthUtf32();
        boolean flag = pdfline.hasToBeJustified() && (i != 0 || j > 1);
        int k = pdfline.getSeparatorCount();
        if(k > 0)
            f8 = pdfline.widthLeft() / (float)k;
        else
        if(flag)
            if(pdfline.isNewlineSplit() && pdfline.widthLeft() >= f1 * ((f * (float)i + (float)j) - 1.0F))
            {
                if(pdfline.isRTL())
                    pdfcontentbyte.moveText(pdfline.widthLeft() - f1 * ((f * (float)i + (float)j) - 1.0F), 0.0F);
                f6 = f * f1;
                f7 = f1;
            } else
            {
                float f9 = pdfline.widthLeft();
                PdfChunk pdfchunk1 = pdfline.getChunk(pdfline.size() - 1);
                if(pdfchunk1 != null)
                {
                    String s = pdfchunk1.toString();
                    char c;
                    if(s.length() > 0 && ".,;:'".indexOf(c = s.charAt(s.length() - 1)) >= 0)
                    {
                        float f13 = f9;
                        f9 += pdfchunk1.font().width(c) * 0.4F;
                        f2 = f9 - f13;
                    }
                }
                float f10 = f9 / ((f * (float)i + (float)j) - 1.0F);
                f6 = f * f10;
                f7 = f10;
                f1 = f10;
            }
        int l = pdfline.getLastStrokeChunk();
        int i1 = 0;
        float f11 = pdfcontentbyte.getXTLM();
        float f12 = f11;
        float f14 = pdfcontentbyte.getYTLM();
        boolean flag1 = false;
        float f15 = 0.0F;
        Iterator iterator = pdfline.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfChunk pdfchunk = (PdfChunk)iterator.next();
            Color color = pdfchunk.color();
            float f4 = 1.0F;
            if(i1 <= l)
            {
                float f16;
                if(flag)
                    f16 = pdfchunk.getWidthCorrected(f7, f6);
                else
                    f16 = pdfchunk.width();
                if(pdfchunk.isStroked())
                {
                    PdfChunk pdfchunk2 = pdfline.getChunk(i1 + 1);
                    if(pdfchunk.isSeparator())
                    {
                        f16 = f8;
                        Object aobj2[] = (Object[])pdfchunk.getAttribute("SEPARATOR");
                        DrawInterface drawinterface = (DrawInterface)aobj2[0];
                        Boolean boolean1 = (Boolean)aobj2[1];
                        float f33 = pdfchunk.font().size();
                        float f38 = pdfchunk.font().getFont().getFontDescriptor(1, f33);
                        float f40 = pdfchunk.font().getFont().getFontDescriptor(3, f33);
                        if(boolean1.booleanValue())
                            drawinterface.draw(pdfcontentbyte1, f12, f14 + f40, f12 + pdfline.getOriginalWidth(), f38 - f40, f14);
                        else
                            drawinterface.draw(pdfcontentbyte1, f11, f14 + f40, f11 + f16, f38 - f40, f14);
                    }
                    if(pdfchunk.isTab())
                    {
                        Object aobj3[] = (Object[])pdfchunk.getAttribute("TAB");
                        DrawInterface drawinterface1 = (DrawInterface)aobj3[0];
                        f15 = ((Float)aobj3[1]).floatValue() + ((Float)aobj3[3]).floatValue();
                        float f29 = pdfchunk.font().size();
                        float f34 = pdfchunk.font().getFont().getFontDescriptor(1, f29);
                        float f39 = pdfchunk.font().getFont().getFontDescriptor(3, f29);
                        if(f15 > f11)
                            drawinterface1.draw(pdfcontentbyte1, f11, f14 + f39, f15, f34 - f39, f14);
                        float f41 = f11;
                        f11 = f15;
                        f15 = f41;
                    }
                    if(pdfchunk.isAttribute("BACKGROUND"))
                    {
                        float f18 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("BACKGROUND"))
                            f18 = 0.0F;
                        if(pdfchunk2 == null)
                            f18 += f2;
                        float f26 = pdfchunk.font().size();
                        float f30 = pdfchunk.font().getFont().getFontDescriptor(1, f26);
                        float f35 = pdfchunk.font().getFont().getFontDescriptor(3, f26);
                        Object aobj6[] = (Object[])pdfchunk.getAttribute("BACKGROUND");
                        pdfcontentbyte1.setColorFill((Color)aobj6[0]);
                        float af2[] = (float[])aobj6[1];
                        pdfcontentbyte1.rectangle(f11 - af2[0], ((f14 + f35) - af2[1]) + pdfchunk.getTextRise(), (f16 - f18) + af2[0] + af2[2], (f30 - f35) + af2[1] + af2[3]);
                        pdfcontentbyte1.fill();
                        pdfcontentbyte1.setGrayFill(0.0F);
                    }
                    if(pdfchunk.isAttribute("UNDERLINE"))
                    {
                        float f19 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("UNDERLINE"))
                            f19 = 0.0F;
                        if(pdfchunk2 == null)
                            f19 += f2;
                        Object aobj4[][] = (Object[][])pdfchunk.getAttribute("UNDERLINE");
                        Object obj = null;
                        for(int k1 = 0; k1 < aobj4.length; k1++)
                        {
                            Object aobj7[] = aobj4[k1];
                            Color color1 = (Color)aobj7[0];
                            float af3[] = (float[])aobj7[1];
                            if(color1 == null)
                                color1 = color;
                            if(color1 != null)
                                pdfcontentbyte1.setColorStroke(color1);
                            float f42 = pdfchunk.font().size();
                            pdfcontentbyte1.setLineWidth(af3[0] + f42 * af3[1]);
                            float f44 = af3[2] + f42 * af3[3];
                            int i2 = (int)af3[4];
                            if(i2 != 0)
                                pdfcontentbyte1.setLineCap(i2);
                            pdfcontentbyte1.moveTo(f11, f14 + f44);
                            pdfcontentbyte1.lineTo((f11 + f16) - f19, f14 + f44);
                            pdfcontentbyte1.stroke();
                            if(color1 != null)
                                pdfcontentbyte1.resetGrayStroke();
                            if(i2 != 0)
                                pdfcontentbyte1.setLineCap(0);
                        }

                        pdfcontentbyte1.setLineWidth(1.0F);
                    }
                    if(pdfchunk.isAttribute("ACTION"))
                    {
                        float f20 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("ACTION"))
                            f20 = 0.0F;
                        if(pdfchunk2 == null)
                            f20 += f2;
                        pdfcontentbyte.addAnnotation(new PdfAnnotation(writer, f11, f14, (f11 + f16) - f20, f14 + pdfchunk.font().size(), (PdfAction)pdfchunk.getAttribute("ACTION")));
                    }
                    if(pdfchunk.isAttribute("REMOTEGOTO"))
                    {
                        float f21 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("REMOTEGOTO"))
                            f21 = 0.0F;
                        if(pdfchunk2 == null)
                            f21 += f2;
                        Object aobj5[] = (Object[])pdfchunk.getAttribute("REMOTEGOTO");
                        String s1 = (String)aobj5[0];
                        if(aobj5[1] instanceof String)
                            remoteGoto(s1, (String)aobj5[1], f11, f14, (f11 + f16) - f21, f14 + pdfchunk.font().size());
                        else
                            remoteGoto(s1, ((Integer)aobj5[1]).intValue(), f11, f14, (f11 + f16) - f21, f14 + pdfchunk.font().size());
                    }
                    if(pdfchunk.isAttribute("LOCALGOTO"))
                    {
                        float f22 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("LOCALGOTO"))
                            f22 = 0.0F;
                        if(pdfchunk2 == null)
                            f22 += f2;
                        localGoto((String)pdfchunk.getAttribute("LOCALGOTO"), f11, f14, (f11 + f16) - f22, f14 + pdfchunk.font().size());
                    }
                    if(pdfchunk.isAttribute("LOCALDESTINATION"))
                    {
                        float f23 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("LOCALDESTINATION"))
                            f23 = 0.0F;
                        if(pdfchunk2 == null)
                            f23 += f2;
                        localDestination((String)pdfchunk.getAttribute("LOCALDESTINATION"), new PdfDestination(0, f11, f14 + pdfchunk.font().size(), 0.0F));
                    }
                    if(pdfchunk.isAttribute("GENERICTAG"))
                    {
                        float f24 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("GENERICTAG"))
                            f24 = 0.0F;
                        if(pdfchunk2 == null)
                            f24 += f2;
                        Rectangle rectangle = new Rectangle(f11, f14, (f11 + f16) - f24, f14 + pdfchunk.font().size());
                        PdfPageEvent pdfpageevent = writer.getPageEvent();
                        if(pdfpageevent != null)
                            pdfpageevent.onGenericTag(writer, this, rectangle, (String)pdfchunk.getAttribute("GENERICTAG"));
                    }
                    if(pdfchunk.isAttribute("PDFANNOTATION"))
                    {
                        float f25 = f1;
                        if(pdfchunk2 != null && pdfchunk2.isAttribute("PDFANNOTATION"))
                            f25 = 0.0F;
                        if(pdfchunk2 == null)
                            f25 += f2;
                        float f27 = pdfchunk.font().size();
                        float f31 = pdfchunk.font().getFont().getFontDescriptor(1, f27);
                        float f36 = pdfchunk.font().getFont().getFontDescriptor(3, f27);
                        PdfAnnotation pdfannotation = PdfFormField.shallowDuplicate((PdfAnnotation)pdfchunk.getAttribute("PDFANNOTATION"));
                        pdfannotation.put(PdfName.RECT, new PdfRectangle(f11, f14 + f36, (f11 + f16) - f25, f14 + f31));
                        pdfcontentbyte.addAnnotation(pdfannotation);
                    }
                    float af[] = (float[])pdfchunk.getAttribute("SKEW");
                    Float float1 = (Float)pdfchunk.getAttribute("HSCALE");
                    if(af != null || float1 != null)
                    {
                        float f32 = 0.0F;
                        float f37 = 0.0F;
                        if(af != null)
                        {
                            f32 = af[0];
                            f37 = af[1];
                        }
                        if(float1 != null)
                            f4 = float1.floatValue();
                        pdfcontentbyte.setTextMatrix(f4, f32, f37, 1.0F, f11, f14);
                    }
                    if(pdfchunk.isImage())
                    {
                        Image image = pdfchunk.getImage();
                        float af1[] = image.matrix();
                        af1[4] = (f11 + pdfchunk.getImageOffsetX()) - af1[4];
                        af1[5] = (f14 + pdfchunk.getImageOffsetY()) - af1[5];
                        pdfcontentbyte1.addImage(image, af1[0], af1[1], af1[2], af1[3], af1[4], af1[5]);
                        pdfcontentbyte.moveText((f11 + f1 + image.getScaledWidth()) - pdfcontentbyte.getXTLM(), 0.0F);
                    }
                }
                f11 += f16;
                i1++;
            }
            if(pdfchunk.font().compareTo(pdffont) != 0)
            {
                pdffont = pdfchunk.font();
                pdfcontentbyte.setFontAndSize(pdffont.getFont(), pdffont.size());
            }
            float f17 = 0.0F;
            Object aobj1[] = (Object[])pdfchunk.getAttribute("TEXTRENDERMODE");
            int j1 = 0;
            float f28 = 1.0F;
            Color color2 = null;
            Float float2 = (Float)pdfchunk.getAttribute("SUBSUPSCRIPT");
            if(aobj1 != null)
            {
                j1 = ((Integer)aobj1[0]).intValue() & 3;
                if(j1 != 0)
                    pdfcontentbyte.setTextRenderingMode(j1);
                if(j1 == 1 || j1 == 2)
                {
                    f28 = ((Float)aobj1[1]).floatValue();
                    if(f28 != 1.0F)
                        pdfcontentbyte.setLineWidth(f28);
                    color2 = (Color)aobj1[2];
                    if(color2 == null)
                        color2 = color;
                    if(color2 != null)
                        pdfcontentbyte.setColorStroke(color2);
                }
            }
            if(float2 != null)
                f17 = float2.floatValue();
            if(color != null)
                pdfcontentbyte.setColorFill(color);
            if(f17 != 0.0F)
                pdfcontentbyte.setTextRise(f17);
            if(pdfchunk.isImage())
                flag1 = true;
            else
            if(pdfchunk.isHorizontalSeparator())
            {
                PdfTextArray pdftextarray = new PdfTextArray();
                pdftextarray.add((-f8 * 1000F) / pdfchunk.font.size() / f4);
                pdfcontentbyte.showText(pdftextarray);
            } else
            if(pdfchunk.isTab())
            {
                PdfTextArray pdftextarray1 = new PdfTextArray();
                pdftextarray1.add(((f15 - f11) * 1000F) / pdfchunk.font.size() / f4);
                pdfcontentbyte.showText(pdftextarray1);
            } else
            if(flag && i > 0 && pdfchunk.isSpecialEncoding())
            {
                if(f4 != f5)
                {
                    f5 = f4;
                    pdfcontentbyte.setWordSpacing(f6 / f4);
                    pdfcontentbyte.setCharacterSpacing(f7 / f4);
                }
                String s2 = pdfchunk.toString();
                int l1 = s2.indexOf(' ');
                if(l1 < 0)
                {
                    pdfcontentbyte.showText(s2);
                } else
                {
                    float f43 = (-f6 * 1000F) / pdfchunk.font.size() / f4;
                    PdfTextArray pdftextarray2 = new PdfTextArray(s2.substring(0, l1));
                    int j2;
                    for(j2 = l1; (l1 = s2.indexOf(' ', j2 + 1)) >= 0; j2 = l1)
                    {
                        pdftextarray2.add(f43);
                        pdftextarray2.add(s2.substring(j2, l1));
                    }

                    pdftextarray2.add(f43);
                    pdftextarray2.add(s2.substring(j2));
                    pdfcontentbyte.showText(pdftextarray2);
                }
            } else
            {
                if(flag && f4 != f5)
                {
                    f5 = f4;
                    pdfcontentbyte.setWordSpacing(f6 / f4);
                    pdfcontentbyte.setCharacterSpacing(f7 / f4);
                }
                pdfcontentbyte.showText(pdfchunk.toString());
            }
            if(f17 != 0.0F)
                pdfcontentbyte.setTextRise(0.0F);
            if(color != null)
                pdfcontentbyte.resetRGBColorFill();
            if(j1 != 0)
                pdfcontentbyte.setTextRenderingMode(0);
            if(color2 != null)
                pdfcontentbyte.resetRGBColorStroke();
            if(f28 != 1.0F)
                pdfcontentbyte.setLineWidth(1.0F);
            if(pdfchunk.isAttribute("SKEW") || pdfchunk.isAttribute("HSCALE"))
            {
                flag1 = true;
                pdfcontentbyte.setTextMatrix(f11, f14);
            }
        } while(true);
        if(flag)
        {
            pdfcontentbyte.setWordSpacing(0.0F);
            pdfcontentbyte.setCharacterSpacing(0.0F);
            if(pdfline.isNewlineSplit())
                f1 = 0.0F;
        }
        if(flag1)
            pdfcontentbyte.moveText(f12 - pdfcontentbyte.getXTLM(), 0.0F);
        aobj[0] = pdffont;
        aobj[1] = new Float(f1);
    }

    protected float indentLeft()
    {
        return left(indentation.indentLeft + indentation.listIndentLeft + indentation.imageIndentLeft + indentation.sectionIndentLeft);
    }

    protected float indentRight()
    {
        return right(indentation.indentRight + indentation.sectionIndentRight + indentation.imageIndentRight);
    }

    protected float indentTop()
    {
        return top(indentation.indentTop);
    }

    float indentBottom()
    {
        return bottom(indentation.indentBottom);
    }

    protected void addSpacing(float f, float f1, Font font)
    {
        if(f == 0.0F)
            return;
        if(pageEmpty)
            return;
        if(currentHeight + line.height() + leading > indentTop() - indentBottom())
            return;
        leading = f;
        carriageReturn();
        if(font.isUnderlined() || font.isStrikethru())
        {
            font = new Font(font);
            int i = font.getStyle();
            i &= -5;
            i &= -9;
            font.setStyle(i);
        }
        Chunk chunk = new Chunk(" ", font);
        chunk.process(this);
        carriageReturn();
        leading = f1;
    }

    PdfInfo getInfo()
    {
        return info;
    }

    PdfCatalog getCatalog(PdfIndirectReference pdfindirectreference)
    {
        PdfCatalog pdfcatalog = new PdfCatalog(pdfindirectreference, writer);
        if(rootOutline.getKids().size() > 0)
        {
            pdfcatalog.put(PdfName.PAGEMODE, PdfName.USEOUTLINES);
            pdfcatalog.put(PdfName.OUTLINES, rootOutline.indirectReference());
        }
        writer.getPdfVersion().addToCatalog(pdfcatalog);
        viewerPreferences.addToCatalog(pdfcatalog);
        if(pageLabels != null)
            pdfcatalog.put(PdfName.PAGELABELS, pageLabels.getDictionary(writer));
        pdfcatalog.addNames(localDestinations, getDocumentLevelJS(), documentFileAttachment, writer);
        if(openActionName != null)
        {
            PdfAction pdfaction = getLocalGotoAction(openActionName);
            pdfcatalog.setOpenAction(pdfaction);
        } else
        if(openActionAction != null)
            pdfcatalog.setOpenAction(openActionAction);
        if(additionalActions != null)
            pdfcatalog.setAdditionalActions(additionalActions);
        if(collection != null)
            pdfcatalog.put(PdfName.COLLECTION, collection);
        if(annotationsImp.hasValidAcroForm())
            try
            {
                pdfcatalog.put(PdfName.ACROFORM, writer.addToBody(annotationsImp.getAcroForm()).getIndirectReference());
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
        return pdfcatalog;
    }

    void addOutline(PdfOutline pdfoutline, String s)
    {
        localDestination(s, pdfoutline.getPdfDestination());
    }

    public PdfOutline getRootOutline()
    {
        return rootOutline;
    }

    void calculateOutlineCount()
    {
        if(rootOutline.getKids().size() == 0)
        {
            return;
        } else
        {
            traverseOutlineCount(rootOutline);
            return;
        }
    }

    void traverseOutlineCount(PdfOutline pdfoutline)
    {
        ArrayList arraylist = pdfoutline.getKids();
        PdfOutline pdfoutline1 = pdfoutline.parent();
        if(arraylist.isEmpty())
        {
            if(pdfoutline1 != null)
                pdfoutline1.setCount(pdfoutline1.getCount() + 1);
        } else
        {
            for(int i = 0; i < arraylist.size(); i++)
                traverseOutlineCount((PdfOutline)arraylist.get(i));

            if(pdfoutline1 != null)
                if(pdfoutline.isOpen())
                {
                    pdfoutline1.setCount(pdfoutline.getCount() + pdfoutline1.getCount() + 1);
                } else
                {
                    pdfoutline1.setCount(pdfoutline1.getCount() + 1);
                    pdfoutline.setCount(-pdfoutline.getCount());
                }
        }
    }

    void writeOutlines()
        throws IOException
    {
        if(rootOutline.getKids().size() == 0)
        {
            return;
        } else
        {
            outlineTree(rootOutline);
            writer.addToBody(rootOutline, rootOutline.indirectReference());
            return;
        }
    }

    void outlineTree(PdfOutline pdfoutline)
        throws IOException
    {
        pdfoutline.setIndirectReference(writer.getPdfIndirectReference());
        if(pdfoutline.parent() != null)
            pdfoutline.put(PdfName.PARENT, pdfoutline.parent().indirectReference());
        ArrayList arraylist = pdfoutline.getKids();
        int i = arraylist.size();
        for(int j = 0; j < i; j++)
            outlineTree((PdfOutline)arraylist.get(j));

        for(int k = 0; k < i; k++)
        {
            if(k > 0)
                ((PdfOutline)arraylist.get(k)).put(PdfName.PREV, ((PdfOutline)arraylist.get(k - 1)).indirectReference());
            if(k < i - 1)
                ((PdfOutline)arraylist.get(k)).put(PdfName.NEXT, ((PdfOutline)arraylist.get(k + 1)).indirectReference());
        }

        if(i > 0)
        {
            pdfoutline.put(PdfName.FIRST, ((PdfOutline)arraylist.get(0)).indirectReference());
            pdfoutline.put(PdfName.LAST, ((PdfOutline)arraylist.get(i - 1)).indirectReference());
        }
        for(int l = 0; l < i; l++)
        {
            PdfOutline pdfoutline1 = (PdfOutline)arraylist.get(l);
            writer.addToBody(pdfoutline1, pdfoutline1.indirectReference());
        }

    }

    void setViewerPreferences(int i)
    {
        viewerPreferences.setViewerPreferences(i);
    }

    void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        viewerPreferences.addViewerPreference(pdfname, pdfobject);
    }

    void setPageLabels(PdfPageLabels pdfpagelabels)
    {
        pageLabels = pdfpagelabels;
    }

    void localGoto(String s, float f, float f1, float f2, float f3)
    {
        PdfAction pdfaction = getLocalGotoAction(s);
        annotationsImp.addPlainAnnotation(new PdfAnnotation(writer, f, f1, f2, f3, pdfaction));
    }

    void remoteGoto(String s, String s1, float f, float f1, float f2, float f3)
    {
        annotationsImp.addPlainAnnotation(new PdfAnnotation(writer, f, f1, f2, f3, new PdfAction(s, s1)));
    }

    void remoteGoto(String s, int i, float f, float f1, float f2, float f3)
    {
        addAnnotation(new PdfAnnotation(writer, f, f1, f2, f3, new PdfAction(s, i)));
    }

    void setAction(PdfAction pdfaction, float f, float f1, float f2, float f3)
    {
        addAnnotation(new PdfAnnotation(writer, f, f1, f2, f3, pdfaction));
    }

    PdfAction getLocalGotoAction(String s)
    {
        Object aobj[] = (Object[])localDestinations.get(s);
        if(aobj == null)
            aobj = new Object[3];
        PdfAction pdfaction;
        if(aobj[0] == null)
        {
            if(aobj[1] == null)
                aobj[1] = writer.getPdfIndirectReference();
            pdfaction = new PdfAction((PdfIndirectReference)aobj[1]);
            aobj[0] = pdfaction;
            localDestinations.put(s, ((Object) (aobj)));
        } else
        {
            pdfaction = (PdfAction)aobj[0];
        }
        return pdfaction;
    }

    boolean localDestination(String s, PdfDestination pdfdestination)
    {
        Object aobj[] = (Object[])localDestinations.get(s);
        if(aobj == null)
            aobj = new Object[3];
        if(aobj[2] != null)
        {
            return false;
        } else
        {
            aobj[2] = pdfdestination;
            localDestinations.put(s, ((Object) (aobj)));
            pdfdestination.addPage(writer.getCurrentPage());
            return true;
        }
    }

    void addJavaScript(PdfAction pdfaction)
    {
        if(pdfaction.get(PdfName.JS) == null)
            throw new RuntimeException("Only JavaScript actions are allowed.");
        try
        {
            documentLevelJS.put(SIXTEEN_DIGITS.format(jsCounter++), writer.addToBody(pdfaction).getIndirectReference());
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    void addJavaScript(String s, PdfAction pdfaction)
    {
        if(pdfaction.get(PdfName.JS) == null)
            throw new RuntimeException("Only JavaScript actions are allowed.");
        try
        {
            documentLevelJS.put(s, writer.addToBody(pdfaction).getIndirectReference());
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    HashMap getDocumentLevelJS()
    {
        return documentLevelJS;
    }

    void addFileAttachment(String s, PdfFileSpecification pdffilespecification)
        throws IOException
    {
        if(s == null)
        {
            PdfString pdfstring = (PdfString)pdffilespecification.get(PdfName.DESC);
            if(pdfstring == null)
                s = "";
            else
                s = PdfEncodings.convertToString(pdfstring.getBytes(), null);
        }
        pdffilespecification.addDescription(s, true);
        if(s.length() == 0)
            s = "Unnamed";
        String s1 = PdfEncodings.convertToString((new PdfString(s, "UnicodeBig")).getBytes(), null);
        int i = 0;
        for(; documentFileAttachment.containsKey(s1); s1 = PdfEncodings.convertToString((new PdfString(s + " " + i, "UnicodeBig")).getBytes(), null))
            i++;

        documentFileAttachment.put(s1, pdffilespecification.getReference());
    }

    HashMap getDocumentFileAttachment()
    {
        return documentFileAttachment;
    }

    void setOpenAction(String s)
    {
        openActionName = s;
        openActionAction = null;
    }

    void setOpenAction(PdfAction pdfaction)
    {
        openActionAction = pdfaction;
        openActionName = null;
    }

    void addAdditionalAction(PdfName pdfname, PdfAction pdfaction)
    {
        if(additionalActions == null)
            additionalActions = new PdfDictionary();
        if(pdfaction == null)
            additionalActions.remove(pdfname);
        else
            additionalActions.put(pdfname, pdfaction);
        if(additionalActions.size() == 0)
            additionalActions = null;
    }

    public void setCollection(PdfCollection pdfcollection)
    {
        collection = pdfcollection;
    }

    PdfAcroForm getAcroForm()
    {
        return annotationsImp.getAcroForm();
    }

    void setSigFlags(int i)
    {
        annotationsImp.setSigFlags(i);
    }

    void addCalculationOrder(PdfFormField pdfformfield)
    {
        annotationsImp.addCalculationOrder(pdfformfield);
    }

    void addAnnotation(PdfAnnotation pdfannotation)
    {
        pageEmpty = false;
        annotationsImp.addAnnotation(pdfannotation);
    }

    int getMarkPoint()
    {
        return markPoint;
    }

    void incMarkPoint()
    {
        markPoint++;
    }

    void setCropBoxSize(Rectangle rectangle)
    {
        setBoxSize("crop", rectangle);
    }

    void setBoxSize(String s, Rectangle rectangle)
    {
        if(rectangle == null)
            boxSize.remove(s);
        else
            boxSize.put(s, new PdfRectangle(rectangle));
    }

    protected void setNewPageSizeAndMargins()
    {
        pageSize = nextPageSize;
        if(marginMirroring && (getPageNumber() & 1) == 0)
        {
            marginRight = nextMarginLeft;
            marginLeft = nextMarginRight;
        } else
        {
            marginLeft = nextMarginLeft;
            marginRight = nextMarginRight;
        }
        marginTop = nextMarginTop;
        marginBottom = nextMarginBottom;
    }

    Rectangle getBoxSize(String s)
    {
        PdfRectangle pdfrectangle = (PdfRectangle)thisBoxSize.get(s);
        if(pdfrectangle != null)
            return pdfrectangle.getRectangle();
        else
            return null;
    }

    void setPageEmpty(boolean flag)
    {
        pageEmpty = flag;
    }

    void setDuration(int i)
    {
        if(i > 0)
            duration = i;
        else
            duration = -1;
    }

    void setTransition(PdfTransition pdftransition)
    {
        transition = pdftransition;
    }

    void setPageAction(PdfName pdfname, PdfAction pdfaction)
    {
        if(pageAA == null)
            pageAA = new PdfDictionary();
        pageAA.put(pdfname, pdfaction);
    }

    void setThumbnail(Image image)
        throws PdfException, DocumentException
    {
        thumb = writer.getImageReference(writer.addDirectImageSimple(image));
    }

    PageResources getPageResources()
    {
        return pageResources;
    }

    boolean isStrictImageSequence()
    {
        return strictImageSequence;
    }

    void setStrictImageSequence(boolean flag)
    {
        strictImageSequence = flag;
    }

    public void clearTextWrap()
    {
        float f = imageEnd - currentHeight;
        if(line != null)
            f += line.height();
        if(imageEnd > -1F && f > 0.0F)
        {
            carriageReturn();
            currentHeight += f;
        }
    }

    protected void add(Image image)
        throws PdfException, DocumentException
    {
        if(image.hasAbsoluteY())
        {
            graphics.addImage(image);
            pageEmpty = false;
            return;
        }
        if(currentHeight != 0.0F && indentTop() - currentHeight - image.getScaledHeight() < indentBottom())
        {
            if(!strictImageSequence && imageWait == null)
            {
                imageWait = image;
                return;
            }
            newPage();
            if(currentHeight != 0.0F && indentTop() - currentHeight - image.getScaledHeight() < indentBottom())
            {
                imageWait = image;
                return;
            }
        }
        pageEmpty = false;
        if(image == imageWait)
            imageWait = null;
        boolean flag = (image.getAlignment() & 4) == 4 && (image.getAlignment() & 1) != 1;
        boolean flag1 = (image.getAlignment() & 8) == 8;
        float f = leading / 2.0F;
        if(flag)
            f += leading;
        float f1 = indentTop() - currentHeight - image.getScaledHeight() - f;
        float af[] = image.matrix();
        float f2 = indentLeft() - af[4];
        if((image.getAlignment() & 2) == 2)
            f2 = indentRight() - image.getScaledWidth() - af[4];
        if((image.getAlignment() & 1) == 1)
            f2 = (indentLeft() + (indentRight() - indentLeft() - image.getScaledWidth()) / 2.0F) - af[4];
        if(image.hasAbsoluteX())
            f2 = image.getAbsoluteX();
        if(flag)
        {
            if(imageEnd < 0.0F || imageEnd < currentHeight + image.getScaledHeight() + f)
                imageEnd = currentHeight + image.getScaledHeight() + f;
            if((image.getAlignment() & 2) == 2)
                indentation.imageIndentRight += image.getScaledWidth() + image.getIndentationLeft();
            else
                indentation.imageIndentLeft += image.getScaledWidth() + image.getIndentationRight();
        } else
        if((image.getAlignment() & 2) == 2)
            f2 -= image.getIndentationRight();
        else
        if((image.getAlignment() & 1) == 1)
            f2 += image.getIndentationLeft() - image.getIndentationRight();
        else
            f2 += image.getIndentationLeft();
        graphics.addImage(image, af[0], af[1], af[2], af[3], f2, f1 - af[5]);
        if(!flag && !flag1)
        {
            currentHeight += image.getScaledHeight() + f;
            flushLines();
            text.moveText(0.0F, -(image.getScaledHeight() + f));
            newLine();
        }
    }

    void addPTable(PdfPTable pdfptable)
        throws DocumentException
    {
        ColumnText columntext = new ColumnText(writer.getDirectContent());
        if(currentHeight > 0.0F)
        {
            Paragraph paragraph = new Paragraph();
            paragraph.setLeading(0.0F);
            columntext.addElement(paragraph);
            if(pdfptable.getKeepTogether() && !fitsPage(pdfptable, 0.0F))
                newPage();
        }
        columntext.addElement(pdfptable);
        boolean flag = pdfptable.isHeadersInEvent();
        pdfptable.setHeadersInEvent(true);
        int i = 0;
        do
        {
            columntext.setSimpleColumn(indentLeft(), indentBottom(), indentRight(), indentTop() - currentHeight);
            int j = columntext.go();
            if((j & 1) != 0)
            {
                text.moveText(0.0F, (columntext.getYLine() - indentTop()) + currentHeight);
                currentHeight = indentTop() - columntext.getYLine();
                break;
            }
            if(indentTop() - currentHeight == columntext.getYLine())
                i++;
            else
                i = 0;
            if(i == 3)
            {
                add(new Paragraph("ERROR: Infinite table loop"));
                break;
            }
            newPage();
        } while(true);
        pdfptable.setHeadersInEvent(flag);
    }

    boolean fitsPage(PdfPTable pdfptable, float f)
    {
        if(!pdfptable.isLockedWidth())
        {
            float f1 = ((indentRight() - indentLeft()) * pdfptable.getWidthPercentage()) / 100F;
            pdfptable.setTotalWidth(f1);
        }
        ensureNewLine();
        return pdfptable.getTotalHeight() <= indentTop() - currentHeight - indentBottom() - f;
    }

    private void addPdfTable(Table table)
        throws DocumentException
    {
        flushLines();
        PdfTable pdftable = new PdfTable(table, indentLeft(), indentRight(), indentTop() - currentHeight);
        RenderingContext renderingcontext = new RenderingContext();
        renderingcontext.pagetop = indentTop();
        renderingcontext.oldHeight = currentHeight;
        renderingcontext.cellGraphics = new PdfContentByte(writer);
        renderingcontext.rowspanMap = new HashMap();
        renderingcontext.table = pdftable;
        ArrayList arraylist = pdftable.getHeaderCells();
        ArrayList arraylist1 = pdftable.getCells();
        ArrayList arraylist2 = extractRows(arraylist1, renderingcontext);
        boolean flag = false;
        do
        {
            if(arraylist1.isEmpty())
                break;
            renderingcontext.lostTableBottom = 0.0F;
            boolean flag1 = false;
            Iterator iterator = arraylist2.iterator();
            boolean flag3 = false;
            do
            {
                if(!iterator.hasNext())
                    break;
                ArrayList arraylist3 = (ArrayList)iterator.next();
                analyzeRow(arraylist2, renderingcontext);
                renderCells(renderingcontext, arraylist3, pdftable.hasToFitPageCells() & flag3);
                if(!mayBeRemoved(arraylist3))
                    break;
                consumeRowspan(arraylist3, renderingcontext);
                iterator.remove();
                flag3 = true;
            } while(true);
            arraylist1.clear();
            HashSet hashset = new HashSet();
            for(Iterator iterator1 = arraylist2.iterator(); iterator1.hasNext();)
            {
                ArrayList arraylist4 = (ArrayList)iterator1.next();
                Iterator iterator2 = arraylist4.iterator();
                while(iterator2.hasNext()) 
                {
                    PdfCell pdfcell = (PdfCell)iterator2.next();
                    if(!hashset.contains(pdfcell))
                    {
                        arraylist1.add(pdfcell);
                        hashset.add(pdfcell);
                    }
                }
            }

            Rectangle rectangle = new Rectangle(pdftable);
            rectangle.setBorder(pdftable.getBorder());
            rectangle.setBorderWidth(pdftable.getBorderWidth());
            rectangle.setBorderColor(pdftable.getBorderColor());
            rectangle.setBackgroundColor(pdftable.getBackgroundColor());
            PdfContentByte pdfcontentbyte = writer.getDirectContentUnder();
            pdfcontentbyte.rectangle(rectangle.rectangle(top(), indentBottom()));
            pdfcontentbyte.add(renderingcontext.cellGraphics);
            rectangle.setBackgroundColor(null);
            rectangle = rectangle.rectangle(top(), indentBottom());
            rectangle.setBorder(pdftable.getBorder());
            pdfcontentbyte.rectangle(rectangle);
            renderingcontext.cellGraphics = new PdfContentByte(null);
            if(!arraylist2.isEmpty())
            {
                flag = true;
                graphics.setLineWidth(pdftable.getBorderWidth());
                if(flag1 && (pdftable.getBorder() & 2) == 2)
                {
                    Color color = pdftable.getBorderColor();
                    if(color != null)
                        graphics.setColorStroke(color);
                    graphics.moveTo(pdftable.getLeft(), Math.max(pdftable.getBottom(), indentBottom()));
                    graphics.lineTo(pdftable.getRight(), Math.max(pdftable.getBottom(), indentBottom()));
                    graphics.stroke();
                    if(color != null)
                        graphics.resetRGBColorStroke();
                }
                pageEmpty = false;
                float f1 = renderingcontext.lostTableBottom;
                newPage();
                float f2 = 0.0F;
                boolean flag4 = false;
                if(currentHeight > 0.0F)
                {
                    f2 = 6F;
                    currentHeight += f2;
                    flag4 = true;
                    newLine();
                    flushLines();
                    indentation.indentTop = currentHeight - leading;
                    currentHeight = 0.0F;
                } else
                {
                    flushLines();
                }
                int i = arraylist.size();
                if(i > 0)
                {
                    PdfCell pdfcell1 = (PdfCell)arraylist.get(0);
                    float f3 = pdfcell1.getTop(0.0F);
                    for(int l = 0; l < i; l++)
                    {
                        PdfCell pdfcell2 = (PdfCell)arraylist.get(l);
                        pdfcell2.setTop((indentTop() - f3) + pdfcell2.getTop(0.0F));
                        pdfcell2.setBottom((indentTop() - f3) + pdfcell2.getBottom(0.0F));
                        renderingcontext.pagetop = pdfcell2.getBottom();
                        renderingcontext.cellGraphics.rectangle(pdfcell2.rectangle(indentTop(), indentBottom()));
                        ArrayList arraylist5 = pdfcell2.getImages(indentTop(), indentBottom());
                        Image image;
                        for(Iterator iterator3 = arraylist5.iterator(); iterator3.hasNext(); graphics.addImage(image))
                        {
                            boolean flag2 = true;
                            image = (Image)iterator3.next();
                        }

                        lines = pdfcell2.getLines(indentTop(), indentBottom());
                        float f8 = pdfcell2.getTop(indentTop());
                        text.moveText(0.0F, f8 - f2);
                        float f9 = (flushLines() - f8) + f2;
                        text.moveText(0.0F, f9);
                    }

                    currentHeight = (indentTop() - renderingcontext.pagetop) + pdftable.cellspacing();
                    text.moveText(0.0F, renderingcontext.pagetop - indentTop() - currentHeight);
                } else
                if(flag4)
                {
                    renderingcontext.pagetop = indentTop();
                    text.moveText(0.0F, -pdftable.cellspacing());
                }
                renderingcontext.oldHeight = currentHeight - f2;
                i = Math.min(arraylist1.size(), pdftable.columns());
                for(int j = 0; j < i; j++)
                {
                    PdfCell pdfcell3 = (PdfCell)arraylist1.get(j);
                    if(pdfcell3.getTop(-pdftable.cellspacing()) <= renderingcontext.lostTableBottom)
                        continue;
                    float f4 = (renderingcontext.pagetop - f1) + pdfcell3.getBottom();
                    float f6 = pdfcell3.remainingHeight();
                    if(f4 > renderingcontext.pagetop - f6)
                        f1 += f4 - (renderingcontext.pagetop - f6);
                }

                i = arraylist1.size();
                pdftable.setTop(indentTop());
                pdftable.setBottom((renderingcontext.pagetop - f1) + pdftable.getBottom(pdftable.cellspacing()));
                int k = 0;
                while(k < i) 
                {
                    PdfCell pdfcell4 = (PdfCell)arraylist1.get(k);
                    float f5 = (renderingcontext.pagetop - f1) + pdfcell4.getBottom();
                    float f7 = (renderingcontext.pagetop - f1) + pdfcell4.getTop(-pdftable.cellspacing());
                    if(f7 > indentTop() - currentHeight)
                        f7 = indentTop() - currentHeight;
                    pdfcell4.setTop(f7);
                    pdfcell4.setBottom(f5);
                    k++;
                }
            }
        } while(true);
        float f = pdftable.getTop() - pdftable.getBottom();
        if(flag)
        {
            currentHeight = f;
            text.moveText(0.0F, -(f - renderingcontext.oldHeight * 2.0F));
        } else
        {
            currentHeight = renderingcontext.oldHeight + f;
            text.moveText(0.0F, -f);
        }
        pageEmpty = false;
    }

    protected void analyzeRow(ArrayList arraylist, RenderingContext renderingcontext)
    {
        renderingcontext.maxCellBottom = indentBottom();
        int i = 0;
        ArrayList arraylist1 = (ArrayList)arraylist.get(i);
        int j = 1;
        for(Iterator iterator = arraylist1.iterator(); iterator.hasNext();)
        {
            PdfCell pdfcell = (PdfCell)iterator.next();
            j = Math.max(renderingcontext.currentRowspan(pdfcell), j);
        }

        i += j;
        boolean flag = true;
        if(i == arraylist.size())
        {
            i = arraylist.size() - 1;
            flag = false;
        }
        if(i < 0 || i >= arraylist.size())
            return;
        arraylist1 = (ArrayList)arraylist.get(i);
        Iterator iterator1 = arraylist1.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            PdfCell pdfcell1 = (PdfCell)iterator1.next();
            Rectangle rectangle = pdfcell1.rectangle(renderingcontext.pagetop, indentBottom());
            if(flag)
                renderingcontext.maxCellBottom = Math.max(renderingcontext.maxCellBottom, rectangle.getTop());
            else
            if(renderingcontext.currentRowspan(pdfcell1) == 1)
                renderingcontext.maxCellBottom = Math.max(renderingcontext.maxCellBottom, rectangle.getBottom());
        } while(true);
    }

    protected boolean mayBeRemoved(ArrayList arraylist)
    {
        Iterator iterator = arraylist.iterator();
        boolean flag;
        PdfCell pdfcell;
        for(flag = true; iterator.hasNext(); flag &= pdfcell.mayBeRemoved())
            pdfcell = (PdfCell)iterator.next();

        return flag;
    }

    protected void consumeRowspan(ArrayList arraylist, RenderingContext renderingcontext)
    {
        PdfCell pdfcell;
        for(Iterator iterator = arraylist.iterator(); iterator.hasNext(); renderingcontext.consumeRowspan(pdfcell))
            pdfcell = (PdfCell)iterator.next();

    }

    protected ArrayList extractRows(ArrayList arraylist, RenderingContext renderingcontext)
    {
        PdfCell pdfcell1 = null;
        ArrayList arraylist1 = new ArrayList();
        ArrayList arraylist2 = new ArrayList();
        for(Iterator iterator = arraylist.iterator(); iterator.hasNext();)
        {
            PdfCell pdfcell = (PdfCell)iterator.next();
            boolean flag = false;
            boolean flag1 = !iterator.hasNext();
            boolean flag2 = !iterator.hasNext();
            if(pdfcell1 != null && pdfcell.getLeft() <= pdfcell1.getLeft())
            {
                flag1 = true;
                flag2 = false;
            }
            if(flag2)
            {
                arraylist2.add(pdfcell);
                flag = true;
            }
            if(flag1)
            {
                if(!arraylist2.isEmpty())
                    arraylist1.add(arraylist2);
                arraylist2 = new ArrayList();
            }
            if(!flag)
                arraylist2.add(pdfcell);
            pdfcell1 = pdfcell;
        }

        if(!arraylist2.isEmpty())
            arraylist1.add(arraylist2);
        for(int i = arraylist1.size() - 1; i >= 0; i--)
        {
            ArrayList arraylist3 = (ArrayList)arraylist1.get(i);
            for(int j = 0; j < arraylist3.size(); j++)
            {
                PdfCell pdfcell2 = (PdfCell)arraylist3.get(j);
                int k = pdfcell2.rowspan();
                for(int l = 1; l < k && arraylist1.size() < i + l; l++)
                {
                    ArrayList arraylist4 = (ArrayList)arraylist1.get(i + l);
                    if(arraylist4.size() > j)
                        arraylist4.add(j, pdfcell2);
                }

            }

        }

        return arraylist1;
    }

    protected void renderCells(RenderingContext renderingcontext, java.util.List list, boolean flag)
        throws DocumentException
    {
label0:
        {
            if(!flag)
                break label0;
            Iterator iterator = list.iterator();
            PdfCell pdfcell;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                pdfcell = (PdfCell)iterator.next();
            } while(pdfcell.isHeader() || pdfcell.getBottom() >= indentBottom());
            return;
        }
        Iterator iterator1 = list.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            PdfCell pdfcell1 = (PdfCell)iterator1.next();
            if(!renderingcontext.isCellRenderedOnPage(pdfcell1, getPageNumber()))
            {
                float f = 0.0F;
                if(renderingcontext.numCellRendered(pdfcell1) >= 1)
                    f = 1.0F;
                lines = pdfcell1.getLines(renderingcontext.pagetop, indentBottom() - f);
                if(lines != null && !lines.isEmpty())
                {
                    float f1 = pdfcell1.getTop(renderingcontext.pagetop - renderingcontext.oldHeight);
                    text.moveText(0.0F, f1);
                    float f3 = flushLines() - f1;
                    text.moveText(0.0F, f3);
                    if(renderingcontext.oldHeight + f3 > currentHeight)
                        currentHeight = renderingcontext.oldHeight + f3;
                    renderingcontext.cellRendered(pdfcell1, getPageNumber());
                }
                float f2 = Math.max(pdfcell1.getBottom(), indentBottom());
                Rectangle rectangle = renderingcontext.table.rectangle(renderingcontext.pagetop, indentBottom());
                f2 = Math.max(rectangle.getBottom(), f2);
                Rectangle rectangle1 = pdfcell1.rectangle(rectangle.getTop(), f2);
                if(rectangle1.getHeight() > 0.0F)
                {
                    renderingcontext.lostTableBottom = f2;
                    renderingcontext.cellGraphics.rectangle(rectangle1);
                }
                ArrayList arraylist = pdfcell1.getImages(renderingcontext.pagetop, indentBottom());
                Iterator iterator2 = arraylist.iterator();
                while(iterator2.hasNext()) 
                {
                    Image image = (Image)iterator2.next();
                    graphics.addImage(image);
                }
            }
        } while(true);
    }

    float bottom(Table table)
    {
        PdfTable pdftable = new PdfTable(table, indentLeft(), indentRight(), indentTop() - currentHeight);
        return pdftable.getBottom();
    }

    protected void doFooter()
        throws DocumentException
    {
        if(footer == null)
        {
            return;
        } else
        {
            float f = indentation.indentLeft;
            float f1 = indentation.indentRight;
            float f2 = indentation.listIndentLeft;
            float f3 = indentation.imageIndentLeft;
            float f4 = indentation.imageIndentRight;
            indentation.indentLeft = indentation.indentRight = 0.0F;
            indentation.listIndentLeft = 0.0F;
            indentation.imageIndentLeft = 0.0F;
            indentation.imageIndentRight = 0.0F;
            footer.setPageNumber(pageN);
            leading = footer.paragraph().getTotalLeading();
            add(footer.paragraph());
            indentation.indentBottom = currentHeight;
            text.moveText(left(), indentBottom());
            flushLines();
            text.moveText(-left(), -bottom());
            footer.setTop(bottom(currentHeight));
            footer.setBottom(bottom() - 0.75F * leading);
            footer.setLeft(left());
            footer.setRight(right());
            graphics.rectangle(footer);
            indentation.indentBottom = currentHeight + leading * 2.0F;
            currentHeight = 0.0F;
            indentation.indentLeft = f;
            indentation.indentRight = f1;
            indentation.listIndentLeft = f2;
            indentation.imageIndentLeft = f3;
            indentation.imageIndentRight = f4;
            return;
        }
    }

    protected void doHeader()
        throws DocumentException
    {
        if(header == null)
        {
            return;
        } else
        {
            float f = indentation.indentLeft;
            float f1 = indentation.indentRight;
            float f2 = indentation.listIndentLeft;
            float f3 = indentation.imageIndentLeft;
            float f4 = indentation.imageIndentRight;
            indentation.indentLeft = indentation.indentRight = 0.0F;
            indentation.listIndentLeft = 0.0F;
            indentation.imageIndentLeft = 0.0F;
            indentation.imageIndentRight = 0.0F;
            header.setPageNumber(pageN);
            leading = header.paragraph().getTotalLeading();
            text.moveText(0.0F, leading);
            add(header.paragraph());
            newLine();
            indentation.indentTop = currentHeight - leading;
            header.setTop(top() + leading);
            header.setBottom(indentTop() + (leading * 2.0F) / 3F);
            header.setLeft(left());
            header.setRight(right());
            graphics.rectangle(header);
            flushLines();
            currentHeight = 0.0F;
            indentation.indentLeft = f;
            indentation.indentRight = f1;
            indentation.listIndentLeft = f2;
            indentation.imageIndentLeft = f3;
            indentation.imageIndentRight = f4;
            return;
        }
    }

    protected PdfWriter writer;
    protected PdfContentByte text;
    protected PdfContentByte graphics;
    protected float leading;
    protected int alignment;
    protected float currentHeight;
    protected boolean isSectionTitle;
    protected int leadingCount;
    protected PdfAction anchorAction;
    protected int textEmptySize;
    protected byte xmpMetadata[];
    protected float nextMarginLeft;
    protected float nextMarginRight;
    protected float nextMarginTop;
    protected float nextMarginBottom;
    protected boolean firstPageEvent;
    protected PdfLine line;
    protected ArrayList lines;
    protected int lastElementType;
    static final String hangingPunctuation = ".,;:'";
    protected Indentation indentation;
    protected PdfInfo info;
    protected PdfOutline rootOutline;
    protected PdfOutline currentOutline;
    protected PdfViewerPreferencesImp viewerPreferences;
    protected PdfPageLabels pageLabels;
    protected TreeMap localDestinations;
    int jsCounter;
    protected HashMap documentLevelJS;
    protected static final DecimalFormat SIXTEEN_DIGITS = new DecimalFormat("0000000000000000");
    protected HashMap documentFileAttachment;
    protected String openActionName;
    protected PdfAction openActionAction;
    protected PdfDictionary additionalActions;
    protected PdfCollection collection;
    PdfAnnotationsImp annotationsImp;
    protected int markPoint;
    protected Rectangle nextPageSize;
    protected HashMap thisBoxSize;
    protected HashMap boxSize;
    protected boolean pageEmpty;
    protected int duration;
    protected PdfTransition transition;
    protected PdfDictionary pageAA;
    protected PdfIndirectReference thumb;
    protected PageResources pageResources;
    protected boolean strictImageSequence;
    protected float imageEnd;
    protected Image imageWait;

}

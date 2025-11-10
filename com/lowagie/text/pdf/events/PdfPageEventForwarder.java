// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.events;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPageEvent;
import com.lowagie.text.pdf.PdfWriter;
import java.util.ArrayList;
import java.util.Iterator;

public class PdfPageEventForwarder
    implements PdfPageEvent
{

    public PdfPageEventForwarder()
    {
        events = new ArrayList();
    }

    public void addPageEvent(PdfPageEvent pdfpageevent)
    {
        events.add(pdfpageevent);
    }

    public void onOpenDocument(PdfWriter pdfwriter, Document document)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onOpenDocument(pdfwriter, document))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onStartPage(PdfWriter pdfwriter, Document document)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onStartPage(pdfwriter, document))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onEndPage(PdfWriter pdfwriter, Document document)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onEndPage(pdfwriter, document))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onCloseDocument(PdfWriter pdfwriter, Document document)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onCloseDocument(pdfwriter, document))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onParagraph(PdfWriter pdfwriter, Document document, float f)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onParagraph(pdfwriter, document, f))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onParagraphEnd(PdfWriter pdfwriter, Document document, float f)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onParagraphEnd(pdfwriter, document, f))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onChapter(PdfWriter pdfwriter, Document document, float f, Paragraph paragraph)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onChapter(pdfwriter, document, f, paragraph))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onChapterEnd(PdfWriter pdfwriter, Document document, float f)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onChapterEnd(pdfwriter, document, f))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onSection(PdfWriter pdfwriter, Document document, float f, int i, Paragraph paragraph)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onSection(pdfwriter, document, f, i, paragraph))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onSectionEnd(PdfWriter pdfwriter, Document document, float f)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onSectionEnd(pdfwriter, document, f))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    public void onGenericTag(PdfWriter pdfwriter, Document document, Rectangle rectangle, String s)
    {
        PdfPageEvent pdfpageevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpageevent.onGenericTag(pdfwriter, document, rectangle, s))
            pdfpageevent = (PdfPageEvent)iterator.next();

    }

    protected ArrayList events;
}

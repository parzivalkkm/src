// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.events;

import com.lowagie.text.pdf.*;
import java.util.ArrayList;
import java.util.Iterator;

public class PdfPTableEventForwarder
    implements PdfPTableEvent
{

    public PdfPTableEventForwarder()
    {
        events = new ArrayList();
    }

    public void addTableEvent(PdfPTableEvent pdfptableevent)
    {
        events.add(pdfptableevent);
    }

    public void tableLayout(PdfPTable pdfptable, float af[][], float af1[], int i, int j, PdfContentByte apdfcontentbyte[])
    {
        PdfPTableEvent pdfptableevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfptableevent.tableLayout(pdfptable, af, af1, i, j, apdfcontentbyte))
            pdfptableevent = (PdfPTableEvent)iterator.next();

    }

    protected ArrayList events;
}

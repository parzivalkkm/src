// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.events;

import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.*;
import java.util.ArrayList;
import java.util.Iterator;

public class PdfPCellEventForwarder
    implements PdfPCellEvent
{

    public PdfPCellEventForwarder()
    {
        events = new ArrayList();
    }

    public void addCellEvent(PdfPCellEvent pdfpcellevent)
    {
        events.add(pdfpcellevent);
    }

    public void cellLayout(PdfPCell pdfpcell, Rectangle rectangle, PdfContentByte apdfcontentbyte[])
    {
        PdfPCellEvent pdfpcellevent;
        for(Iterator iterator = events.iterator(); iterator.hasNext(); pdfpcellevent.cellLayout(pdfpcell, rectangle, apdfcontentbyte))
            pdfpcellevent = (PdfPCellEvent)iterator.next();

    }

    protected ArrayList events;
}

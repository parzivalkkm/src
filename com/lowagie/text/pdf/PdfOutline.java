// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Chunk;
import com.lowagie.text.Paragraph;
import java.awt.Color;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfString, PdfArray, PdfNumber, 
//            PdfName, PdfDestination, PdfWriter, PdfIndirectReference, 
//            PdfAction

public class PdfOutline extends PdfDictionary
{

    PdfOutline(PdfWriter pdfwriter)
    {
        super(OUTLINES);
        count = 0;
        kids = new ArrayList();
        style = 0;
        open = true;
        parent = null;
        writer = pdfwriter;
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, String s)
    {
        this(pdfoutline, pdfaction, s, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, String s, boolean flag)
    {
        count = 0;
        kids = new ArrayList();
        style = 0;
        action = pdfaction;
        initOutline(pdfoutline, s, flag);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, String s)
    {
        this(pdfoutline, pdfdestination, s, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, String s, boolean flag)
    {
        count = 0;
        kids = new ArrayList();
        style = 0;
        destination = pdfdestination;
        initOutline(pdfoutline, s, flag);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, PdfString pdfstring)
    {
        this(pdfoutline, pdfaction, pdfstring, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, PdfString pdfstring, boolean flag)
    {
        this(pdfoutline, pdfaction, pdfstring.toString(), flag);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, PdfString pdfstring)
    {
        this(pdfoutline, pdfdestination, pdfstring, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, PdfString pdfstring, boolean flag)
    {
        this(pdfoutline, pdfdestination, pdfstring.toString(), true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, Paragraph paragraph)
    {
        this(pdfoutline, pdfaction, paragraph, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfAction pdfaction, Paragraph paragraph, boolean flag)
    {
        count = 0;
        kids = new ArrayList();
        style = 0;
        StringBuffer stringbuffer = new StringBuffer();
        Chunk chunk;
        for(Iterator iterator = paragraph.getChunks().iterator(); iterator.hasNext(); stringbuffer.append(chunk.getContent()))
            chunk = (Chunk)iterator.next();

        action = pdfaction;
        initOutline(pdfoutline, stringbuffer.toString(), flag);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, Paragraph paragraph)
    {
        this(pdfoutline, pdfdestination, paragraph, true);
    }

    public PdfOutline(PdfOutline pdfoutline, PdfDestination pdfdestination, Paragraph paragraph, boolean flag)
    {
        count = 0;
        kids = new ArrayList();
        style = 0;
        StringBuffer stringbuffer = new StringBuffer();
        Chunk chunk;
        for(Iterator iterator = paragraph.getChunks().iterator(); iterator.hasNext(); stringbuffer.append(chunk.getContent()))
            chunk = (Chunk)iterator.next();

        destination = pdfdestination;
        initOutline(pdfoutline, stringbuffer.toString(), flag);
    }

    void initOutline(PdfOutline pdfoutline, String s, boolean flag)
    {
        open = flag;
        parent = pdfoutline;
        writer = pdfoutline.writer;
        put(PdfName.TITLE, new PdfString(s, "UnicodeBig"));
        pdfoutline.addKid(this);
        if(destination != null && !destination.hasPage())
            setDestinationPage(writer.getCurrentPage());
    }

    public void setIndirectReference(PdfIndirectReference pdfindirectreference)
    {
        reference = pdfindirectreference;
    }

    public PdfIndirectReference indirectReference()
    {
        return reference;
    }

    public PdfOutline parent()
    {
        return parent;
    }

    public boolean setDestinationPage(PdfIndirectReference pdfindirectreference)
    {
        if(destination == null)
            return false;
        else
            return destination.addPage(pdfindirectreference);
    }

    public PdfDestination getPdfDestination()
    {
        return destination;
    }

    int getCount()
    {
        return count;
    }

    void setCount(int i)
    {
        count = i;
    }

    public int level()
    {
        if(parent == null)
            return 0;
        else
            return parent.level() + 1;
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        if(color != null && !color.equals(Color.black))
            put(PdfName.C, new PdfArray(new float[] {
                (float)color.getRed() / 255F, (float)color.getGreen() / 255F, (float)color.getBlue() / 255F
            }));
        int i = 0;
        if((style & 1) != 0)
            i |= 2;
        if((style & 2) != 0)
            i |= 1;
        if(i != 0)
            put(PdfName.F, new PdfNumber(i));
        if(parent != null)
            put(PdfName.PARENT, parent.indirectReference());
        if(destination != null && destination.hasPage())
            put(PdfName.DEST, destination);
        if(action != null)
            put(PdfName.A, action);
        if(count != 0)
            put(PdfName.COUNT, new PdfNumber(count));
        super.toPdf(pdfwriter, outputstream);
    }

    public void addKid(PdfOutline pdfoutline)
    {
        kids.add(pdfoutline);
    }

    public ArrayList getKids()
    {
        return kids;
    }

    public void setKids(ArrayList arraylist)
    {
        kids = arraylist;
    }

    public String getTag()
    {
        return tag;
    }

    public void setTag(String s)
    {
        tag = s;
    }

    public String getTitle()
    {
        PdfString pdfstring = (PdfString)get(PdfName.TITLE);
        return pdfstring.toString();
    }

    public void setTitle(String s)
    {
        put(PdfName.TITLE, new PdfString(s, "UnicodeBig"));
    }

    public boolean isOpen()
    {
        return open;
    }

    public void setOpen(boolean flag)
    {
        open = flag;
    }

    public Color getColor()
    {
        return color;
    }

    public void setColor(Color color1)
    {
        color = color1;
    }

    public int getStyle()
    {
        return style;
    }

    public void setStyle(int i)
    {
        style = i;
    }

    private PdfIndirectReference reference;
    private int count;
    private PdfOutline parent;
    private PdfDestination destination;
    private PdfAction action;
    protected ArrayList kids;
    protected PdfWriter writer;
    private String tag;
    private boolean open;
    private Color color;
    private int style;
}

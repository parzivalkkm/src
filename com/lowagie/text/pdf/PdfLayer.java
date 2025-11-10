// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfString, PdfName, PdfNumber, 
//            PdfOCG, PdfWriter, PdfIndirectReference, PdfObject

public class PdfLayer extends PdfDictionary
    implements PdfOCG
{

    PdfLayer(String s)
    {
        on = true;
        onPanel = true;
        title = s;
    }

    public static PdfLayer createTitle(String s, PdfWriter pdfwriter)
    {
        if(s == null)
        {
            throw new NullPointerException("Title cannot be null.");
        } else
        {
            PdfLayer pdflayer = new PdfLayer(s);
            pdfwriter.registerLayer(pdflayer);
            return pdflayer;
        }
    }

    public PdfLayer(String s, PdfWriter pdfwriter)
    {
        super(PdfName.OCG);
        on = true;
        onPanel = true;
        setName(s);
        ref = pdfwriter.getPdfIndirectReference();
        pdfwriter.registerLayer(this);
    }

    String getTitle()
    {
        return title;
    }

    public void addChild(PdfLayer pdflayer)
    {
        if(pdflayer.parent != null)
            throw new IllegalArgumentException("The layer '" + ((PdfString)pdflayer.get(PdfName.NAME)).toUnicodeString() + "' already has a parent.");
        pdflayer.parent = this;
        if(children == null)
            children = new ArrayList();
        children.add(pdflayer);
    }

    public PdfLayer getParent()
    {
        return parent;
    }

    public ArrayList getChildren()
    {
        return children;
    }

    public PdfIndirectReference getRef()
    {
        return ref;
    }

    void setRef(PdfIndirectReference pdfindirectreference)
    {
        ref = pdfindirectreference;
    }

    public void setName(String s)
    {
        put(PdfName.NAME, new PdfString(s, "UnicodeBig"));
    }

    public PdfObject getPdfObject()
    {
        return this;
    }

    public boolean isOn()
    {
        return on;
    }

    public void setOn(boolean flag)
    {
        on = flag;
    }

    private PdfDictionary getUsage()
    {
        PdfDictionary pdfdictionary = (PdfDictionary)get(PdfName.USAGE);
        if(pdfdictionary == null)
        {
            pdfdictionary = new PdfDictionary();
            put(PdfName.USAGE, pdfdictionary);
        }
        return pdfdictionary;
    }

    public void setCreatorInfo(String s, String s1)
    {
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.CREATOR, new PdfString(s, "UnicodeBig"));
        pdfdictionary1.put(PdfName.SUBTYPE, new PdfName(s1));
        pdfdictionary.put(PdfName.CREATORINFO, pdfdictionary1);
    }

    public void setLanguage(String s, boolean flag)
    {
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.LANG, new PdfString(s, "UnicodeBig"));
        if(flag)
            pdfdictionary1.put(PdfName.PREFERRED, PdfName.ON);
        pdfdictionary.put(PdfName.LANGUAGE, pdfdictionary1);
    }

    public void setExport(boolean flag)
    {
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.EXPORTSTATE, flag ? ((PdfObject) (PdfName.ON)) : ((PdfObject) (PdfName.OFF)));
        pdfdictionary.put(PdfName.EXPORT, pdfdictionary1);
    }

    public void setZoom(float f, float f1)
    {
        if(f <= 0.0F && f1 < 0.0F)
            return;
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        if(f > 0.0F)
            pdfdictionary1.put(PdfName.MIN, new PdfNumber(f));
        if(f1 >= 0.0F)
            pdfdictionary1.put(PdfName.MAX, new PdfNumber(f1));
        pdfdictionary.put(PdfName.ZOOM, pdfdictionary1);
    }

    public void setPrint(String s, boolean flag)
    {
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.SUBTYPE, new PdfName(s));
        pdfdictionary1.put(PdfName.PRINTSTATE, flag ? ((PdfObject) (PdfName.ON)) : ((PdfObject) (PdfName.OFF)));
        pdfdictionary.put(PdfName.PRINT, pdfdictionary1);
    }

    public void setView(boolean flag)
    {
        PdfDictionary pdfdictionary = getUsage();
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.VIEWSTATE, flag ? ((PdfObject) (PdfName.ON)) : ((PdfObject) (PdfName.OFF)));
        pdfdictionary.put(PdfName.VIEW, pdfdictionary1);
    }

    public boolean isOnPanel()
    {
        return onPanel;
    }

    public void setOnPanel(boolean flag)
    {
        onPanel = flag;
    }

    protected PdfIndirectReference ref;
    protected ArrayList children;
    protected PdfLayer parent;
    protected String title;
    private boolean on;
    private boolean onPanel;
}

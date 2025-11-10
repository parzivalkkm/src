// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PdfWriter, PdfName, 
//            PdfIndirectReference, PdfStructureElement

abstract class PdfStructureBase extends PdfDictionary
{

    public PdfStructureBase(PdfName pdfname)
    {
        super(pdfname);
    }

    public PdfStructureBase()
    {
    }

    protected abstract PdfWriter getWriter();

    public PdfIndirectReference getIndRef()
    {
        if(super.getIndRef() == null)
            setIndRef(getWriter().getPdfIndirectReference());
        return super.getIndRef();
    }

    public void addKid(PdfStructureElement pdfstructureelement)
        throws IllegalArgumentException
    {
        if(kids == null)
        {
            if(contains(PdfName.K))
                throw new IllegalArgumentException("this structure object already has a 'K' value");
            kids = new PdfArray();
            put(PdfName.K, kids);
        }
        kids.add(pdfstructureelement);
    }

    protected PdfArray kids;
}

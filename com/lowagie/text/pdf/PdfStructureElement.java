// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfStructureBase, PdfArray, PdfNumber, PdfName, 
//            PdfStructureTreeRoot, PdfWriter, PdfObject, PdfIndirectReference, 
//            PdfDictionary

public class PdfStructureElement extends PdfStructureBase
{
    class PdfStructureObj extends PdfDictionary
    {

        public PdfStructureObj(PdfIndirectReference pdfindirectreference, PdfIndirectReference pdfindirectreference1)
        {
            super(PdfName.OBJR);
            put(PdfName.OBJ, pdfindirectreference);
            if(pdfindirectreference1 != null)
                put(PdfName.PG, pdfindirectreference1);
        }
    }

    class PdfStructureMC extends PdfDictionary
    {

        public PdfStructureMC(int i, PdfIndirectReference pdfindirectreference)
        {
            super(PdfName.MCR);
            put(PdfName.MCID, new PdfNumber(i));
            if(pdfindirectreference != null)
                put(PdfName.PG, pdfindirectreference);
        }
    }


    public PdfStructureElement(PdfStructureElement pdfstructureelement, PdfName pdfname)
    {
        hasPageMark = false;
        top = pdfstructureelement.top;
        init(pdfstructureelement, pdfname);
        parent = pdfstructureelement;
        put(PdfName.P, pdfstructureelement.getIndRef());
    }

    public PdfStructureElement(PdfStructureElement pdfstructureelement, PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        hasPageMark = false;
        top = pdfstructureelement.top;
        init(pdfstructureelement, pdfname, pdfindirectreference);
        parent = pdfstructureelement;
        put(PdfName.P, pdfstructureelement.getIndRef());
    }

    public PdfStructureElement(PdfStructureTreeRoot pdfstructuretreeroot, PdfName pdfname)
    {
        hasPageMark = false;
        top = pdfstructuretreeroot;
        init(pdfstructuretreeroot, pdfname);
        put(PdfName.P, pdfstructuretreeroot.getIndRef());
    }

    public static PdfStructureElement createNextElement(PdfStructureElement pdfstructureelement, PdfName pdfname)
    {
        PdfStructureElement pdfstructureelement1 = new PdfStructureElement(pdfstructureelement, pdfname);
        pdfstructureelement1.getMCID();
        return pdfstructureelement1;
    }

    public PdfWriter getWriter()
    {
        return top.getWriter();
    }

    private void init(PdfStructureBase pdfstructurebase, PdfName pdfname)
    {
        init(pdfstructurebase, pdfname, getWriter().getPdfIndirectReference());
    }

    private void init(PdfStructureBase pdfstructurebase, PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfstructurebase.addKid(this);
        if(pdfname != null)
            put(PdfName.S, pdfname);
        setIndRef(pdfindirectreference);
    }

    public PdfDictionary getParent()
    {
        return parent;
    }

    public int getMCID()
    {
        checkKids();
        if(mcid == null)
            mcid = new Integer(top.getNextMCID());
        return mcid.intValue();
    }

    public void setMCID(int i)
    {
        checkKids();
        if(mcid != null)
        {
            throw new RuntimeException("this element already has an MCID");
        } else
        {
            mcid = new Integer(i);
            return;
        }
    }

    public void setMarkedContent(PdfIndirectReference pdfindirectreference)
    {
        checkKids();
        if(contains(PdfName.K))
        {
            PdfArray pdfarray = null;
            PdfObject pdfobject = get(PdfName.K);
            if(pdfobject == null || pdfobject.isNumber())
            {
                pdfarray = new PdfArray();
                if(pdfobject != null)
                    pdfarray.add(pdfobject);
                put(PdfName.K, pdfarray);
            } else
            if(pdfobject.isArray())
                pdfarray = (PdfArray)pdfobject;
            else
                throw new IllegalArgumentException("Unknown object at /K " + pdfobject.getClass().toString());
            pdfarray.add(new PdfStructureMC(getMCID(), pdfindirectreference));
        } else
        {
            put(PdfName.K, new PdfNumber(getMCID()));
            put(PdfName.PG, pdfindirectreference);
        }
    }

    public void setMarkedObject(PdfIndirectReference pdfindirectreference, PdfIndirectReference pdfindirectreference1)
    {
        checkKids();
        if(pdfindirectreference == null)
        {
            throw new NullPointerException("object reference must be valid");
        } else
        {
            PdfStructureObj pdfstructureobj = new PdfStructureObj(pdfindirectreference, pdfindirectreference1);
            put(PdfName.K, pdfstructureobj);
            setObjMark();
            return;
        }
    }

    void setPageMark(int i)
    {
        checkKids();
        if(!hasPageMark)
        {
            mcid = new Integer(top.setPageMark(i, getIndRef()));
            hasPageMark = true;
        }
    }

    private void setObjMark()
    {
        top.setObjMark(getMCID(), getIndRef());
    }

    private void checkKids()
    {
        if(kids != null)
            throw new IllegalArgumentException("This structure element already has children");
        else
            return;
    }

    private PdfStructureElement parent;
    private PdfStructureTreeRoot top;
    private Integer mcid;
    private boolean hasPageMark;
}

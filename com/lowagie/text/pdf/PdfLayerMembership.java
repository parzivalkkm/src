// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.Collection;
import java.util.HashSet;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PdfName, PdfOCG, 
//            PdfWriter, PdfLayer, PdfIndirectReference, PdfObject

public class PdfLayerMembership extends PdfDictionary
    implements PdfOCG
{

    public PdfLayerMembership(PdfWriter pdfwriter)
    {
        super(PdfName.OCMD);
        members = new PdfArray();
        layers = new HashSet();
        put(PdfName.OCGS, members);
        ref = pdfwriter.getPdfIndirectReference();
    }

    public PdfIndirectReference getRef()
    {
        return ref;
    }

    public void addMember(PdfLayer pdflayer)
    {
        if(!layers.contains(pdflayer))
        {
            members.add(pdflayer.getRef());
            layers.add(pdflayer);
        }
    }

    public Collection getLayers()
    {
        return layers;
    }

    public void setVisibilityPolicy(PdfName pdfname)
    {
        put(PdfName.P, pdfname);
    }

    public PdfObject getPdfObject()
    {
        return this;
    }

    public static final PdfName ALLON = new PdfName("AllOn");
    public static final PdfName ANYON = new PdfName("AnyOn");
    public static final PdfName ANYOFF = new PdfName("AnyOff");
    public static final PdfName ALLOFF = new PdfName("AllOff");
    PdfIndirectReference ref;
    PdfArray members;
    HashSet layers;

}

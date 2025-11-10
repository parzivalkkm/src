// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfObject, PdfName, 
//            PdfRectangle, PdfIndirectReference

public class PdfPage extends PdfDictionary
{

    PdfPage(PdfRectangle pdfrectangle, HashMap hashmap, PdfDictionary pdfdictionary, int i)
    {
        super(PAGE);
        mediaBox = pdfrectangle;
        put(PdfName.MEDIABOX, pdfrectangle);
        put(PdfName.RESOURCES, pdfdictionary);
        if(i != 0)
            put(PdfName.ROTATE, new PdfNumber(i));
        for(int j = 0; j < boxStrings.length; j++)
        {
            PdfObject pdfobject = (PdfObject)hashmap.get(boxStrings[j]);
            if(pdfobject != null)
                put(boxNames[j], pdfobject);
        }

    }

    PdfPage(PdfRectangle pdfrectangle, HashMap hashmap, PdfDictionary pdfdictionary)
    {
        this(pdfrectangle, hashmap, pdfdictionary, 0);
    }

    public boolean isParent()
    {
        return false;
    }

    void add(PdfIndirectReference pdfindirectreference)
    {
        put(PdfName.CONTENTS, pdfindirectreference);
    }

    PdfRectangle rotateMediaBox()
    {
        mediaBox = mediaBox.rotate();
        put(PdfName.MEDIABOX, mediaBox);
        return mediaBox;
    }

    PdfRectangle getMediaBox()
    {
        return mediaBox;
    }

    private static final String boxStrings[] = {
        "crop", "trim", "art", "bleed"
    };
    private static final PdfName boxNames[];
    public static final PdfNumber PORTRAIT = new PdfNumber(0);
    public static final PdfNumber LANDSCAPE = new PdfNumber(90);
    public static final PdfNumber INVERTEDPORTRAIT = new PdfNumber(180);
    public static final PdfNumber SEASCAPE = new PdfNumber(270);
    PdfRectangle mediaBox;

    static 
    {
        boxNames = (new PdfName[] {
            PdfName.CROPBOX, PdfName.TRIMBOX, PdfName.ARTBOX, PdfName.BLEEDBOX
        });
    }
}

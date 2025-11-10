// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, BadPdfFormatException

public class PdfBoolean extends PdfObject
{

    public PdfBoolean(boolean flag)
    {
        super(1);
        if(flag)
            setContent("true");
        else
            setContent("false");
        value = flag;
    }

    public PdfBoolean(String s)
        throws BadPdfFormatException
    {
        super(1, s);
        if(s.equals("true"))
            value = true;
        else
        if(s.equals("false"))
            value = false;
        else
            throw new BadPdfFormatException("The value has to be 'true' of 'false', instead of '" + s + "'.");
    }

    public boolean booleanValue()
    {
        return value;
    }

    public String toString()
    {
        return value ? "true" : "false";
    }

    public static final PdfBoolean PDFTRUE = new PdfBoolean(true);
    public static final PdfBoolean PDFFALSE = new PdfBoolean(false);
    public static final String TRUE = "true";
    public static final String FALSE = "false";
    private boolean value;

}

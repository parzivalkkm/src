// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, ByteBuffer

public class PdfNumber extends PdfObject
{

    public PdfNumber(String s)
    {
        super(2);
        try
        {
            value = Double.parseDouble(s.trim());
            setContent(s);
        }
        catch(NumberFormatException numberformatexception)
        {
            throw new RuntimeException(s + " is not a valid number - " + numberformatexception.toString());
        }
    }

    public PdfNumber(int i)
    {
        super(2);
        value = i;
        setContent(String.valueOf(i));
    }

    public PdfNumber(double d)
    {
        super(2);
        value = d;
        setContent(ByteBuffer.formatDouble(d));
    }

    public PdfNumber(float f)
    {
        this(f);
    }

    public int intValue()
    {
        return (int)value;
    }

    public double doubleValue()
    {
        return value;
    }

    public float floatValue()
    {
        return (float)value;
    }

    public void increment()
    {
        value++;
        setContent(ByteBuffer.formatDouble(value));
    }

    private double value;
}

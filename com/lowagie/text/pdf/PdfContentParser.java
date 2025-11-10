// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName, PdfArray, PdfString, 
//            PdfNumber, PdfLiteral, PdfObject, PRTokeniser

public class PdfContentParser
{

    public PdfContentParser(PRTokeniser prtokeniser)
    {
        tokeniser = prtokeniser;
    }

    public ArrayList parse(ArrayList arraylist)
        throws IOException
    {
        if(arraylist == null)
            arraylist = new ArrayList();
        else
            arraylist.clear();
        PdfObject pdfobject = null;
        do
        {
            if((pdfobject = readPRObject()) == null)
                break;
            arraylist.add(pdfobject);
        } while(pdfobject.type() != 200);
        return arraylist;
    }

    public PRTokeniser getTokeniser()
    {
        return tokeniser;
    }

    public void setTokeniser(PRTokeniser prtokeniser)
    {
        tokeniser = prtokeniser;
    }

    public PdfDictionary readDictionary()
        throws IOException
    {
        PdfDictionary pdfdictionary = new PdfDictionary();
        do
        {
            if(!nextValidToken())
                throw new IOException("Unexpected end of file.");
            if(tokeniser.getTokenType() != 8)
            {
                if(tokeniser.getTokenType() != 3)
                    throw new IOException("Dictionary key is not a name.");
                PdfName pdfname = new PdfName(tokeniser.getStringValue(), false);
                PdfObject pdfobject = readPRObject();
                int i = pdfobject.type();
                if(-i == 8)
                    throw new IOException("Unexpected '>>'");
                if(-i == 6)
                    throw new IOException("Unexpected ']'");
                pdfdictionary.put(pdfname, pdfobject);
            } else
            {
                return pdfdictionary;
            }
        } while(true);
    }

    public PdfArray readArray()
        throws IOException
    {
        PdfArray pdfarray = new PdfArray();
        do
        {
            PdfObject pdfobject = readPRObject();
            int i = pdfobject.type();
            if(-i != 6)
            {
                if(-i == 8)
                    throw new IOException("Unexpected '>>'");
                pdfarray.add(pdfobject);
            } else
            {
                return pdfarray;
            }
        } while(true);
    }

    public PdfObject readPRObject()
        throws IOException
    {
        if(!nextValidToken())
            return null;
        int i = tokeniser.getTokenType();
        switch(i)
        {
        case 7: // '\007'
            PdfDictionary pdfdictionary = readDictionary();
            return pdfdictionary;

        case 5: // '\005'
            return readArray();

        case 2: // '\002'
            PdfString pdfstring = (new PdfString(tokeniser.getStringValue(), null)).setHexWriting(tokeniser.isHexString());
            return pdfstring;

        case 3: // '\003'
            return new PdfName(tokeniser.getStringValue(), false);

        case 1: // '\001'
            return new PdfNumber(tokeniser.getStringValue());

        case 10: // '\n'
            return new PdfLiteral(200, tokeniser.getStringValue());

        case 4: // '\004'
        case 6: // '\006'
        case 8: // '\b'
        case 9: // '\t'
        default:
            return new PdfLiteral(-i, tokeniser.getStringValue());
        }
    }

    public boolean nextValidToken()
        throws IOException
    {
        while(tokeniser.nextToken()) 
            if(tokeniser.getTokenType() != 4)
                return true;
        return false;
    }

    public static final int COMMAND_TYPE = 200;
    private PRTokeniser tokeniser;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfTemplate;
import com.lowagie.text.pdf.codec.wmf.InputMeta;
import com.lowagie.text.pdf.codec.wmf.MetaDo;
import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Image, BadElementException, DocumentException, Utilities

public class ImgWMF extends Image
{

    ImgWMF(Image image)
    {
        super(image);
    }

    public ImgWMF(URL url)
        throws BadElementException, IOException
    {
        super(url);
        processParameters();
    }

    public ImgWMF(String s)
        throws BadElementException, MalformedURLException, IOException
    {
        this(Utilities.toURL(s));
    }

    public ImgWMF(byte abyte0[])
        throws BadElementException, IOException
    {
        super((URL)null);
        rawData = abyte0;
        originalData = abyte0;
        processParameters();
    }

    private void processParameters()
        throws BadElementException, IOException
    {
        type = 35;
        originalType = 6;
        Object obj = null;
        try
        {
            String s;
            if(rawData == null)
            {
                obj = url.openStream();
                s = url.toString();
            } else
            {
                obj = new ByteArrayInputStream(rawData);
                s = "Byte array";
            }
            InputMeta inputmeta = new InputMeta(((InputStream) (obj)));
            if(inputmeta.readInt() != 0x9ac6cdd7)
                throw new BadElementException(s + " is not a valid placeable windows metafile.");
            inputmeta.readWord();
            int i = inputmeta.readShort();
            int j = inputmeta.readShort();
            int k = inputmeta.readShort();
            int l = inputmeta.readShort();
            int i1 = inputmeta.readWord();
            dpiX = 72;
            dpiY = 72;
            scaledHeight = ((float)(l - j) / (float)i1) * 72F;
            setTop(scaledHeight);
            scaledWidth = ((float)(k - i) / (float)i1) * 72F;
            setRight(scaledWidth);
        }
        finally
        {
            if(obj != null)
                ((InputStream) (obj)).close();
            plainWidth = getWidth();
            plainHeight = getHeight();
        }
    }

    public void readWMF(PdfTemplate pdftemplate)
        throws IOException, DocumentException
    {
        Object obj;
        setTemplateData(pdftemplate);
        pdftemplate.setWidth(getWidth());
        pdftemplate.setHeight(getHeight());
        obj = null;
        if(rawData == null)
            obj = url.openStream();
        else
            obj = new ByteArrayInputStream(rawData);
        MetaDo metado = new MetaDo(((InputStream) (obj)), pdftemplate);
        metado.readAll();
        if(obj != null)
            ((InputStream) (obj)).close();
        break MISSING_BLOCK_LABEL_91;
        Exception exception;
        exception;
        if(obj != null)
            ((InputStream) (obj)).close();
        throw exception;
    }
}

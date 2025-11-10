// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfCopy, PRStream, PdfIndirectReference, PdfDictionary, 
//            BadPdfFormatException, PdfReader, PdfObject, PdfName, 
//            PdfWriter, PRIndirectReference, PdfArray, ByteBuffer

public class PdfSmartCopy extends PdfCopy
{
    static class ByteStore
    {

        private void serObject(PdfObject pdfobject, int i, ByteBuffer bytebuffer)
            throws IOException
        {
            if(i <= 0)
                return;
            if(pdfobject == null)
            {
                bytebuffer.append("$Lnull");
                return;
            }
            pdfobject = PdfReader.getPdfObject(pdfobject);
            if(pdfobject.isStream())
            {
                bytebuffer.append("$B");
                serDic((PdfDictionary)pdfobject, i - 1, bytebuffer);
                if(i > 0)
                {
                    md5.reset();
                    bytebuffer.append(md5.digest(PdfReader.getStreamBytesRaw((PRStream)pdfobject)));
                }
            } else
            if(pdfobject.isDictionary())
                serDic((PdfDictionary)pdfobject, i - 1, bytebuffer);
            else
            if(pdfobject.isArray())
                serArray((PdfArray)pdfobject, i - 1, bytebuffer);
            else
            if(pdfobject.isString())
                bytebuffer.append("$S").append(pdfobject.toString());
            else
            if(pdfobject.isName())
                bytebuffer.append("$N").append(pdfobject.toString());
            else
                bytebuffer.append("$L").append(pdfobject.toString());
        }

        private void serDic(PdfDictionary pdfdictionary, int i, ByteBuffer bytebuffer)
            throws IOException
        {
            bytebuffer.append("$D");
            if(i <= 0)
                return;
            Object aobj[] = pdfdictionary.getKeys().toArray();
            Arrays.sort(aobj);
            for(int j = 0; j < aobj.length; j++)
            {
                serObject((PdfObject)aobj[j], i, bytebuffer);
                serObject(pdfdictionary.get((PdfName)aobj[j]), i, bytebuffer);
            }

        }

        private void serArray(PdfArray pdfarray, int i, ByteBuffer bytebuffer)
            throws IOException
        {
            bytebuffer.append("$A");
            if(i <= 0)
                return;
            for(int j = 0; j < pdfarray.size(); j++)
                serObject(pdfarray.getPdfObject(j), i, bytebuffer);

        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof ByteStore))
                return false;
            if(hashCode() != obj.hashCode())
                return false;
            else
                return Arrays.equals(b, ((ByteStore)obj).b);
        }

        public int hashCode()
        {
            if(hash == 0)
            {
                int i = b.length;
                for(int j = 0; j < i; j++)
                    hash = hash * 31 + (b[j] & 0xff);

            }
            return hash;
        }

        private byte b[];
        private int hash;
        private MessageDigest md5;

        ByteStore(PRStream prstream)
            throws IOException
        {
            try
            {
                md5 = MessageDigest.getInstance("MD5");
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            ByteBuffer bytebuffer = new ByteBuffer();
            byte byte0 = 10;
            serObject(prstream, byte0, bytebuffer);
            b = bytebuffer.toByteArray();
            md5 = null;
        }
    }


    public PdfSmartCopy(Document document, OutputStream outputstream)
        throws DocumentException
    {
        super(document, outputstream);
        streamMap = null;
        streamMap = new HashMap();
    }

    protected PdfIndirectReference copyIndirect(PRIndirectReference prindirectreference)
        throws IOException, BadPdfFormatException
    {
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(prindirectreference);
        ByteStore bytestore = null;
        boolean flag = false;
        if(pdfobject.isStream())
        {
            bytestore = new ByteStore((PRStream)pdfobject);
            flag = true;
            PdfIndirectReference pdfindirectreference = (PdfIndirectReference)streamMap.get(bytestore);
            if(pdfindirectreference != null)
                return pdfindirectreference;
        }
        PdfCopy.RefKey refkey = new PdfCopy.RefKey(prindirectreference);
        PdfCopy.IndirectReferences indirectreferences = (PdfCopy.IndirectReferences)indirects.get(refkey);
        PdfIndirectReference pdfindirectreference1;
        if(indirectreferences != null)
        {
            pdfindirectreference1 = indirectreferences.getRef();
            if(indirectreferences.getCopied())
                return pdfindirectreference1;
        } else
        {
            pdfindirectreference1 = body.getPdfIndirectReference();
            indirectreferences = new PdfCopy.IndirectReferences(pdfindirectreference1);
            indirects.put(refkey, indirectreferences);
        }
        if(pdfobject.isDictionary())
        {
            PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(((PdfDictionary)pdfobject).get(PdfName.TYPE));
            if(pdfobject1 != null && PdfName.PAGE.equals(pdfobject1))
                return pdfindirectreference1;
        }
        indirectreferences.setCopied();
        if(flag)
            streamMap.put(bytestore, pdfindirectreference1);
        PdfObject pdfobject2 = copyObject(pdfobject);
        addToBody(pdfobject2, pdfindirectreference1);
        return pdfindirectreference1;
    }

    private HashMap streamMap;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PdfNumber, PdfObject, 
//            PdfIndirectReference, PdfName, PdfWriter, PdfIndirectObject, 
//            PdfReader

public class PdfNumberTree
{

    public PdfNumberTree()
    {
    }

    public static PdfDictionary writeTree(HashMap hashmap, PdfWriter pdfwriter)
        throws IOException
    {
        if(hashmap.isEmpty())
            return null;
        Integer ainteger[] = new Integer[hashmap.size()];
        ainteger = (Integer[])hashmap.keySet().toArray(ainteger);
        Arrays.sort(ainteger);
        if(ainteger.length <= 64)
        {
            PdfDictionary pdfdictionary = new PdfDictionary();
            PdfArray pdfarray = new PdfArray();
            for(int j = 0; j < ainteger.length; j++)
            {
                pdfarray.add(new PdfNumber(ainteger[j].intValue()));
                pdfarray.add((PdfObject)hashmap.get(ainteger[j]));
            }

            pdfdictionary.put(PdfName.NUMS, pdfarray);
            return pdfdictionary;
        }
        int i = 64;
        PdfIndirectReference apdfindirectreference[] = new PdfIndirectReference[((ainteger.length + 64) - 1) / 64];
        for(int k = 0; k < apdfindirectreference.length; k++)
        {
            int i1 = k * 64;
            int k1 = Math.min(i1 + 64, ainteger.length);
            PdfDictionary pdfdictionary2 = new PdfDictionary();
            PdfArray pdfarray2 = new PdfArray();
            pdfarray2.add(new PdfNumber(ainteger[i1].intValue()));
            pdfarray2.add(new PdfNumber(ainteger[k1 - 1].intValue()));
            pdfdictionary2.put(PdfName.LIMITS, pdfarray2);
            pdfarray2 = new PdfArray();
            for(; i1 < k1; i1++)
            {
                pdfarray2.add(new PdfNumber(ainteger[i1].intValue()));
                pdfarray2.add((PdfObject)hashmap.get(ainteger[i1]));
            }

            pdfdictionary2.put(PdfName.NUMS, pdfarray2);
            apdfindirectreference[k] = pdfwriter.addToBody(pdfdictionary2).getIndirectReference();
        }

        int l = apdfindirectreference.length;
        do
        {
            if(l <= 64)
            {
                PdfArray pdfarray1 = new PdfArray();
                for(int l1 = 0; l1 < l; l1++)
                    pdfarray1.add(apdfindirectreference[l1]);

                PdfDictionary pdfdictionary1 = new PdfDictionary();
                pdfdictionary1.put(PdfName.KIDS, pdfarray1);
                return pdfdictionary1;
            }
            i *= 64;
            int j1 = ((ainteger.length + i) - 1) / i;
            for(int i2 = 0; i2 < j1; i2++)
            {
                int j2 = i2 * 64;
                int k2 = Math.min(j2 + 64, l);
                PdfDictionary pdfdictionary3 = new PdfDictionary();
                PdfArray pdfarray3 = new PdfArray();
                pdfarray3.add(new PdfNumber(ainteger[i2 * i].intValue()));
                pdfarray3.add(new PdfNumber(ainteger[Math.min((i2 + 1) * i, ainteger.length) - 1].intValue()));
                pdfdictionary3.put(PdfName.LIMITS, pdfarray3);
                pdfarray3 = new PdfArray();
                for(; j2 < k2; j2++)
                    pdfarray3.add(apdfindirectreference[j2]);

                pdfdictionary3.put(PdfName.KIDS, pdfarray3);
                apdfindirectreference[i2] = pdfwriter.addToBody(pdfdictionary3).getIndirectReference();
            }

            l = j1;
        } while(true);
    }

    private static void iterateItems(PdfDictionary pdfdictionary, HashMap hashmap)
    {
        PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.NUMS));
        if(pdfarray != null)
        {
            for(int i = 0; i < pdfarray.size(); i++)
            {
                PdfNumber pdfnumber = (PdfNumber)PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(i++));
                hashmap.put(new Integer(pdfnumber.intValue()), pdfarray.getPdfObject(i));
            }

        } else
        if((pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.KIDS))) != null)
        {
            for(int j = 0; j < pdfarray.size(); j++)
            {
                PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(j));
                iterateItems(pdfdictionary1, hashmap);
            }

        }
    }

    public static HashMap readTree(PdfDictionary pdfdictionary)
    {
        HashMap hashmap = new HashMap();
        if(pdfdictionary != null)
            iterateItems(pdfdictionary, hashmap);
        return hashmap;
    }

    private static final int leafSize = 64;
}

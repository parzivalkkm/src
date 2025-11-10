// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, PdfName, PdfArray, PdfStream, 
//            PdfString, PdfNumber, PdfBoolean, PdfIndirectReference, 
//            PdfReader, PdfWriter

public class PdfDictionary extends PdfObject
{

    public PdfDictionary()
    {
        super(6);
        dictionaryType = null;
        hashMap = new HashMap();
    }

    public PdfDictionary(PdfName pdfname)
    {
        this();
        dictionaryType = pdfname;
        put(PdfName.TYPE, dictionaryType);
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(60);
        outputstream.write(60);
        boolean flag = false;
        PdfObject pdfobject;
        for(Iterator iterator = hashMap.keySet().iterator(); iterator.hasNext(); pdfobject.toPdf(pdfwriter, outputstream))
        {
            PdfName pdfname = (PdfName)iterator.next();
            pdfobject = (PdfObject)hashMap.get(pdfname);
            pdfname.toPdf(pdfwriter, outputstream);
            int i = pdfobject.type();
            if(i != 5 && i != 6 && i != 4 && i != 3)
                outputstream.write(32);
        }

        outputstream.write(62);
        outputstream.write(62);
    }

    public String toString()
    {
        if(get(PdfName.TYPE) == null)
            return "Dictionary";
        else
            return "Dictionary of type: " + get(PdfName.TYPE);
    }

    public void put(PdfName pdfname, PdfObject pdfobject)
    {
        if(pdfobject == null || pdfobject.isNull())
            hashMap.remove(pdfname);
        else
            hashMap.put(pdfname, pdfobject);
    }

    public void putEx(PdfName pdfname, PdfObject pdfobject)
    {
        if(pdfobject == null)
        {
            return;
        } else
        {
            put(pdfname, pdfobject);
            return;
        }
    }

    public void putAll(PdfDictionary pdfdictionary)
    {
        hashMap.putAll(pdfdictionary.hashMap);
    }

    public void remove(PdfName pdfname)
    {
        hashMap.remove(pdfname);
    }

    public PdfObject get(PdfName pdfname)
    {
        return (PdfObject)hashMap.get(pdfname);
    }

    public PdfObject getDirectObject(PdfName pdfname)
    {
        return PdfReader.getPdfObject(get(pdfname));
    }

    public Set getKeys()
    {
        return hashMap.keySet();
    }

    public int size()
    {
        return hashMap.size();
    }

    public boolean contains(PdfName pdfname)
    {
        return hashMap.containsKey(pdfname);
    }

    public boolean isFont()
    {
        return FONT.equals(dictionaryType);
    }

    public boolean isPage()
    {
        return PAGE.equals(dictionaryType);
    }

    public boolean isPages()
    {
        return PAGES.equals(dictionaryType);
    }

    public boolean isCatalog()
    {
        return CATALOG.equals(dictionaryType);
    }

    public boolean isOutlineTree()
    {
        return OUTLINES.equals(dictionaryType);
    }

    public void merge(PdfDictionary pdfdictionary)
    {
        hashMap.putAll(pdfdictionary.hashMap);
    }

    public void mergeDifferent(PdfDictionary pdfdictionary)
    {
        Iterator iterator = pdfdictionary.hashMap.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object obj = iterator.next();
            if(!hashMap.containsKey(obj))
                hashMap.put(obj, pdfdictionary.hashMap.get(obj));
        } while(true);
    }

    public PdfDictionary getAsDict(PdfName pdfname)
    {
        PdfDictionary pdfdictionary = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isDictionary())
            pdfdictionary = (PdfDictionary)pdfobject;
        return pdfdictionary;
    }

    public PdfArray getAsArray(PdfName pdfname)
    {
        PdfArray pdfarray = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isArray())
            pdfarray = (PdfArray)pdfobject;
        return pdfarray;
    }

    public PdfStream getAsStream(PdfName pdfname)
    {
        PdfStream pdfstream = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isStream())
            pdfstream = (PdfStream)pdfobject;
        return pdfstream;
    }

    public PdfString getAsString(PdfName pdfname)
    {
        PdfString pdfstring = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isString())
            pdfstring = (PdfString)pdfobject;
        return pdfstring;
    }

    public PdfNumber getAsNumber(PdfName pdfname)
    {
        PdfNumber pdfnumber = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isNumber())
            pdfnumber = (PdfNumber)pdfobject;
        return pdfnumber;
    }

    public PdfName getAsName(PdfName pdfname)
    {
        PdfName pdfname1 = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isName())
            pdfname1 = (PdfName)pdfobject;
        return pdfname1;
    }

    public PdfBoolean getAsBoolean(PdfName pdfname)
    {
        PdfBoolean pdfboolean = null;
        PdfObject pdfobject = getDirectObject(pdfname);
        if(pdfobject != null && pdfobject.isBoolean())
            pdfboolean = (PdfBoolean)pdfobject;
        return pdfboolean;
    }

    public PdfIndirectReference getAsIndirectObject(PdfName pdfname)
    {
        PdfIndirectReference pdfindirectreference = null;
        PdfObject pdfobject = get(pdfname);
        if(pdfobject != null && pdfobject.isIndirect())
            pdfindirectreference = (PdfIndirectReference)pdfobject;
        return pdfindirectreference;
    }

    public static final PdfName FONT;
    public static final PdfName OUTLINES;
    public static final PdfName PAGE;
    public static final PdfName PAGES;
    public static final PdfName CATALOG;
    private PdfName dictionaryType;
    protected HashMap hashMap;

    static 
    {
        FONT = PdfName.FONT;
        OUTLINES = PdfName.OUTLINES;
        PAGE = PdfName.PAGE;
        PAGES = PdfName.PAGES;
        CATALOG = PdfName.CATALOG;
    }
}

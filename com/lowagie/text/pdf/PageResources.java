// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfName, PdfResources, PdfLiteral, 
//            PdfReader, PdfObject, PdfIndirectReference

class PageResources
{

    PageResources()
    {
        fontDictionary = new PdfDictionary();
        xObjectDictionary = new PdfDictionary();
        colorDictionary = new PdfDictionary();
        patternDictionary = new PdfDictionary();
        shadingDictionary = new PdfDictionary();
        extGStateDictionary = new PdfDictionary();
        propertyDictionary = new PdfDictionary();
    }

    void setOriginalResources(PdfDictionary pdfdictionary, int ai[])
    {
        if(ai != null)
            namePtr = ai;
        forbiddenNames = new HashMap();
        usedNames = new HashMap();
        if(pdfdictionary == null)
            return;
        originalResources = new PdfDictionary();
        originalResources.merge(pdfdictionary);
        Iterator iterator = pdfdictionary.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(pdfname));
            if(pdfobject != null && pdfobject.isDictionary())
            {
                PdfDictionary pdfdictionary1 = (PdfDictionary)pdfobject;
                for(Iterator iterator1 = pdfdictionary1.getKeys().iterator(); iterator1.hasNext(); forbiddenNames.put(iterator1.next(), null));
                PdfDictionary pdfdictionary2 = new PdfDictionary();
                pdfdictionary2.merge(pdfdictionary1);
                originalResources.put(pdfname, pdfdictionary2);
            }
        } while(true);
    }

    PdfName translateName(PdfName pdfname)
    {
        PdfName pdfname1 = pdfname;
        if(forbiddenNames != null)
        {
            pdfname1 = (PdfName)usedNames.get(pdfname);
            if(pdfname1 == null)
            {
                do
                    pdfname1 = new PdfName("Xi" + namePtr[0]++);
                while(forbiddenNames.containsKey(pdfname1));
                usedNames.put(pdfname, pdfname1);
            }
        }
        return pdfname1;
    }

    PdfName addFont(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        fontDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfName addXObject(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        xObjectDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfName addColor(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        colorDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    void addDefaultColor(PdfName pdfname, PdfObject pdfobject)
    {
        if(pdfobject == null || pdfobject.isNull())
            colorDictionary.remove(pdfname);
        else
            colorDictionary.put(pdfname, pdfobject);
    }

    void addDefaultColor(PdfDictionary pdfdictionary)
    {
        colorDictionary.merge(pdfdictionary);
    }

    void addDefaultColorDiff(PdfDictionary pdfdictionary)
    {
        colorDictionary.mergeDifferent(pdfdictionary);
    }

    PdfName addShading(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        shadingDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfName addPattern(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        patternDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfName addExtGState(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        extGStateDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfName addProperty(PdfName pdfname, PdfIndirectReference pdfindirectreference)
    {
        pdfname = translateName(pdfname);
        propertyDictionary.put(pdfname, pdfindirectreference);
        return pdfname;
    }

    PdfDictionary getResources()
    {
        PdfResources pdfresources = new PdfResources();
        if(originalResources != null)
            pdfresources.putAll(originalResources);
        pdfresources.put(PdfName.PROCSET, new PdfLiteral("[/PDF /Text /ImageB /ImageC /ImageI]"));
        pdfresources.add(PdfName.FONT, fontDictionary);
        pdfresources.add(PdfName.XOBJECT, xObjectDictionary);
        pdfresources.add(PdfName.COLORSPACE, colorDictionary);
        pdfresources.add(PdfName.PATTERN, patternDictionary);
        pdfresources.add(PdfName.SHADING, shadingDictionary);
        pdfresources.add(PdfName.EXTGSTATE, extGStateDictionary);
        pdfresources.add(PdfName.PROPERTIES, propertyDictionary);
        return pdfresources;
    }

    boolean hasResources()
    {
        return fontDictionary.size() > 0 || xObjectDictionary.size() > 0 || colorDictionary.size() > 0 || patternDictionary.size() > 0 || shadingDictionary.size() > 0 || extGStateDictionary.size() > 0 || propertyDictionary.size() > 0;
    }

    protected PdfDictionary fontDictionary;
    protected PdfDictionary xObjectDictionary;
    protected PdfDictionary colorDictionary;
    protected PdfDictionary patternDictionary;
    protected PdfDictionary shadingDictionary;
    protected PdfDictionary extGStateDictionary;
    protected PdfDictionary propertyDictionary;
    protected HashMap forbiddenNames;
    protected PdfDictionary originalResources;
    protected int namePtr[] = {
        0
    };
    protected HashMap usedNames;
}

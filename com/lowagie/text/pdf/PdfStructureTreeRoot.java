// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStructureBase, PdfDictionary, PdfArray, PdfStructureElement, 
//            PdfObject, PdfIndirectReference, PdfNumber, PdfName, 
//            PdfWriter, PdfIndirectObject, PdfNumberTree

public class PdfStructureTreeRoot extends PdfStructureBase
{

    PdfStructureTreeRoot(PdfWriter pdfwriter)
    {
        super(PdfName.STRUCTTREEROOT);
        parentTree = new HashMap();
        pageMCIDs = new HashMap();
        nextMark = 0;
        if(pdfwriter == null)
        {
            throw new NullPointerException("PdfWriter param must not be null");
        } else
        {
            writer = pdfwriter;
            setIndRef(pdfwriter.getPdfIndirectReference());
            return;
        }
    }

    public void mapRole(PdfName pdfname, PdfName pdfname1)
    {
        PdfDictionary pdfdictionary = (PdfDictionary)get(PdfName.ROLEMAP);
        if(pdfdictionary == null)
        {
            pdfdictionary = new PdfDictionary();
            put(PdfName.ROLEMAP, pdfdictionary);
        }
        pdfdictionary.put(pdfname, pdfname1);
    }

    public PdfWriter getWriter()
    {
        return writer;
    }

    public int getNextMCID()
    {
        return nextMark++;
    }

    public void setPagesMCID(int i, int j)
    {
        Integer integer = new Integer(i);
        if(!pageMCIDs.containsKey(integer))
        {
            pageMCIDs.put(integer, new Integer(j));
            parentTree.put(integer, new PdfArray());
        }
    }

    public int getMCIDForPage(int i)
    {
        return ((Integer)pageMCIDs.get(new Integer(i))).intValue();
    }

    public Integer getMCIDForPage(Integer integer)
    {
        return (Integer)pageMCIDs.get(integer);
    }

    public int setPageMark(int i, PdfIndirectReference pdfindirectreference)
    {
        Integer integer = (Integer)pageMCIDs.get(new Integer(i));
        PdfArray pdfarray = (PdfArray)parentTree.get(integer);
        if(pdfarray == null)
        {
            pdfarray = new PdfArray();
            parentTree.put(new Integer(i), pdfarray);
        }
        pdfarray.add(pdfindirectreference);
        return pdfarray.size() - 1;
    }

    public void setObjMark(int i, PdfIndirectReference pdfindirectreference)
    {
        Integer integer = new Integer(i);
        parentTree.put(integer, pdfindirectreference);
    }

    private void nodeProcess(PdfDictionary pdfdictionary, PdfIndirectReference pdfindirectreference)
        throws IOException
    {
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.K);
        if(pdfarray != null && !pdfarray.getPdfObject(0).isNumber())
        {
            for(int i = 0; i < pdfarray.size(); i++)
            {
                PdfStructureElement pdfstructureelement = (PdfStructureElement)pdfarray.getPdfObject(i);
                pdfarray.set(i, pdfstructureelement.getIndRef());
                nodeProcess(((PdfDictionary) (pdfstructureelement)), pdfstructureelement.getIndRef());
            }

        }
        if(pdfindirectreference != null)
            writer.addToBody(pdfdictionary, pdfindirectreference);
    }

    void buildTree()
        throws IOException
    {
        HashMap hashmap = new HashMap();
        for(Iterator iterator = parentTree.keySet().iterator(); iterator.hasNext();)
        {
            Integer integer = (Integer)iterator.next();
            PdfObject pdfobject = (PdfObject)parentTree.get(integer);
            if(pdfobject instanceof PdfIndirectReference)
                hashmap.put(integer, pdfobject);
            else
                hashmap.put(integer, writer.addToBody(pdfobject).getIndirectReference());
        }

        PdfDictionary pdfdictionary = PdfNumberTree.writeTree(hashmap, writer);
        if(pdfdictionary != null)
            put(PdfName.PARENTTREE, writer.addToBody(pdfdictionary).getIndirectReference());
        nodeProcess(this, getIndRef());
        put(PdfName.PARENTTREENEXTKEY, new PdfNumber(nextMark));
    }

    private HashMap parentTree;
    private Map pageMCIDs;
    private int nextMark;
    private PdfWriter writer;
}

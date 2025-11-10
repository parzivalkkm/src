// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import java.util.*;

public class IncTable
{

    public IncTable(HashMap hashmap)
    {
        props = new HashMap();
        rows = new ArrayList();
        props.putAll(hashmap);
    }

    public void addCol(PdfPCell pdfpcell)
    {
        if(cols == null)
            cols = new ArrayList();
        cols.add(pdfpcell);
    }

    public void addCols(ArrayList arraylist)
    {
        if(cols == null)
            cols = new ArrayList(arraylist);
        else
            cols.addAll(arraylist);
    }

    public void endRow()
    {
        if(cols != null)
        {
            Collections.reverse(cols);
            rows.add(cols);
            cols = null;
        }
    }

    public ArrayList getRows()
    {
        return rows;
    }

    public PdfPTable buildTable()
    {
        if(rows.isEmpty())
            return new PdfPTable(1);
        int i = 0;
        ArrayList arraylist = (ArrayList)rows.get(0);
        for(int j = 0; j < arraylist.size(); j++)
            i += ((PdfPCell)arraylist.get(j)).getColspan();

        PdfPTable pdfptable = new PdfPTable(i);
        String s = (String)props.get("width");
        if(s == null)
            pdfptable.setWidthPercentage(100F);
        else
        if(s.endsWith("%"))
        {
            pdfptable.setWidthPercentage(Float.parseFloat(s.substring(0, s.length() - 1)));
        } else
        {
            pdfptable.setTotalWidth(Float.parseFloat(s));
            pdfptable.setLockedWidth(true);
        }
        for(int k = 0; k < rows.size(); k++)
        {
            ArrayList arraylist1 = (ArrayList)rows.get(k);
            for(int l = 0; l < arraylist1.size(); l++)
                pdfptable.addCell((PdfPCell)arraylist1.get(l));

        }

        return pdfptable;
    }

    private HashMap props;
    private ArrayList rows;
    private ArrayList cols;
}

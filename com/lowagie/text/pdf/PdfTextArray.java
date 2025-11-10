// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfNumber

public class PdfTextArray
{

    public PdfTextArray(String s)
    {
        arrayList = new ArrayList();
        add(s);
    }

    public PdfTextArray()
    {
        arrayList = new ArrayList();
    }

    public void add(PdfNumber pdfnumber)
    {
        add((float)pdfnumber.doubleValue());
    }

    public void add(float f)
    {
        if(f != 0.0F)
        {
            if(lastNum != null)
            {
                lastNum = new Float(f + lastNum.floatValue());
                if(lastNum.floatValue() != 0.0F)
                    replaceLast(lastNum);
                else
                    arrayList.remove(arrayList.size() - 1);
            } else
            {
                lastNum = new Float(f);
                arrayList.add(lastNum);
            }
            lastStr = null;
        }
    }

    public void add(String s)
    {
        if(s.length() > 0)
        {
            if(lastStr != null)
            {
                lastStr = lastStr + s;
                replaceLast(lastStr);
            } else
            {
                lastStr = s;
                arrayList.add(lastStr);
            }
            lastNum = null;
        }
    }

    ArrayList getArrayList()
    {
        return arrayList;
    }

    private void replaceLast(Object obj)
    {
        arrayList.set(arrayList.size() - 1, obj);
    }

    ArrayList arrayList;
    private String lastStr;
    private Float lastNum;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.factories.RomanAlphabetFactory;
import com.lowagie.text.factories.RomanNumberFactory;
import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfString, PdfNumber, PdfObject, 
//            PdfName, PdfNumberTree, PdfReader, PdfWriter

public class PdfPageLabels
{
    public static class PdfPageLabelFormat
    {

        public int physicalPage;
        public int numberStyle;
        public String prefix;
        public int logicalPage;

        public PdfPageLabelFormat(int i, int j, String s, int k)
        {
            physicalPage = i;
            numberStyle = j;
            prefix = s;
            logicalPage = k;
        }
    }


    public PdfPageLabels()
    {
        map = new HashMap();
        addPageLabel(1, 0, null, 1);
    }

    public void addPageLabel(int i, int j, String s, int k)
    {
        if(i < 1 || k < 1)
            throw new IllegalArgumentException("In a page label the page numbers must be greater or equal to 1.");
        PdfDictionary pdfdictionary = new PdfDictionary();
        if(j >= 0 && j < numberingStyle.length)
            pdfdictionary.put(PdfName.S, numberingStyle[j]);
        if(s != null)
            pdfdictionary.put(PdfName.P, new PdfString(s, "UnicodeBig"));
        if(k != 1)
            pdfdictionary.put(PdfName.ST, new PdfNumber(k));
        map.put(new Integer(i - 1), pdfdictionary);
    }

    public void addPageLabel(int i, int j, String s)
    {
        addPageLabel(i, j, s, 1);
    }

    public void addPageLabel(int i, int j)
    {
        addPageLabel(i, j, null, 1);
    }

    public void addPageLabel(PdfPageLabelFormat pdfpagelabelformat)
    {
        addPageLabel(pdfpagelabelformat.physicalPage, pdfpagelabelformat.numberStyle, pdfpagelabelformat.prefix, pdfpagelabelformat.logicalPage);
    }

    public void removePageLabel(int i)
    {
        if(i <= 1)
        {
            return;
        } else
        {
            map.remove(new Integer(i - 1));
            return;
        }
    }

    PdfDictionary getDictionary(PdfWriter pdfwriter)
    {
        try
        {
            return PdfNumberTree.writeTree(map, pdfwriter);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static String[] getPageLabels(PdfReader pdfreader)
    {
        int i = pdfreader.getNumberOfPages();
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.PAGELABELS));
        if(pdfdictionary1 == null)
            return null;
        String as[] = new String[i];
        HashMap hashmap = PdfNumberTree.readTree(pdfdictionary1);
        int j = 1;
        String s = "";
        char c = 'D';
        for(int k = 0; k < i; k++)
        {
            Integer integer = new Integer(k);
            if(hashmap.containsKey(integer))
            {
                PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObjectRelease((PdfObject)hashmap.get(integer));
                if(pdfdictionary2.contains(PdfName.ST))
                    j = ((PdfNumber)pdfdictionary2.get(PdfName.ST)).intValue();
                else
                    j = 1;
                if(pdfdictionary2.contains(PdfName.P))
                    s = ((PdfString)pdfdictionary2.get(PdfName.P)).toUnicodeString();
                if(pdfdictionary2.contains(PdfName.S))
                    c = ((PdfName)pdfdictionary2.get(PdfName.S)).toString().charAt(1);
            }
            switch(c)
            {
            default:
                as[k] = s + j;
                break;

            case 82: // 'R'
                as[k] = s + RomanNumberFactory.getUpperCaseString(j);
                break;

            case 114: // 'r'
                as[k] = s + RomanNumberFactory.getLowerCaseString(j);
                break;

            case 65: // 'A'
                as[k] = s + RomanAlphabetFactory.getUpperCaseString(j);
                break;

            case 97: // 'a'
                as[k] = s + RomanAlphabetFactory.getLowerCaseString(j);
                break;
            }
            j++;
        }

        return as;
    }

    public static PdfPageLabelFormat[] getPageLabelFormats(PdfReader pdfreader)
    {
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.PAGELABELS));
        if(pdfdictionary1 == null)
            return null;
        HashMap hashmap = PdfNumberTree.readTree(pdfdictionary1);
        Integer ainteger[] = new Integer[hashmap.size()];
        ainteger = (Integer[])hashmap.keySet().toArray(ainteger);
        Arrays.sort(ainteger);
        PdfPageLabelFormat apdfpagelabelformat[] = new PdfPageLabelFormat[hashmap.size()];
        for(int j = 0; j < ainteger.length; j++)
        {
            Integer integer = ainteger[j];
            PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObjectRelease((PdfObject)hashmap.get(integer));
            int i;
            if(pdfdictionary2.contains(PdfName.ST))
                i = ((PdfNumber)pdfdictionary2.get(PdfName.ST)).intValue();
            else
                i = 1;
            String s;
            if(pdfdictionary2.contains(PdfName.P))
                s = ((PdfString)pdfdictionary2.get(PdfName.P)).toUnicodeString();
            else
                s = "";
            byte byte0;
            if(pdfdictionary2.contains(PdfName.S))
            {
                char c = ((PdfName)pdfdictionary2.get(PdfName.S)).toString().charAt(1);
                switch(c)
                {
                case 82: // 'R'
                    byte0 = 1;
                    break;

                case 114: // 'r'
                    byte0 = 2;
                    break;

                case 65: // 'A'
                    byte0 = 3;
                    break;

                case 97: // 'a'
                    byte0 = 4;
                    break;

                default:
                    byte0 = 0;
                    break;
                }
            } else
            {
                byte0 = 5;
            }
            apdfpagelabelformat[j] = new PdfPageLabelFormat(integer.intValue() + 1, byte0, s, i);
        }

        return apdfpagelabelformat;
    }

    public static final int DECIMAL_ARABIC_NUMERALS = 0;
    public static final int UPPERCASE_ROMAN_NUMERALS = 1;
    public static final int LOWERCASE_ROMAN_NUMERALS = 2;
    public static final int UPPERCASE_LETTERS = 3;
    public static final int LOWERCASE_LETTERS = 4;
    public static final int EMPTY = 5;
    static PdfName numberingStyle[];
    private HashMap map;

    static 
    {
        numberingStyle = (new PdfName[] {
            PdfName.D, PdfName.R, new PdfName("r"), PdfName.A, new PdfName("a")
        });
    }
}

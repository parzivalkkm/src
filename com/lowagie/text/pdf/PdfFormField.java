// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfAnnotation, PdfRectangle, PdfNumber, PdfArray, 
//            PdfString, PdfName, PdfDictionary, PdfTemplate, 
//            PdfReader, PdfStamperImp, PdfWriter, PdfAction, 
//            PdfSignature

public class PdfFormField extends PdfAnnotation
{

    public PdfFormField(PdfWriter pdfwriter, float f, float f1, float f2, float f3, PdfAction pdfaction)
    {
        super(pdfwriter, f, f1, f2, f3, pdfaction);
        put(PdfName.TYPE, PdfName.ANNOT);
        put(PdfName.SUBTYPE, PdfName.WIDGET);
        annotation = true;
    }

    protected PdfFormField(PdfWriter pdfwriter)
    {
        super(pdfwriter, null);
        form = true;
        annotation = false;
    }

    public void setWidget(Rectangle rectangle, PdfName pdfname)
    {
        put(PdfName.TYPE, PdfName.ANNOT);
        put(PdfName.SUBTYPE, PdfName.WIDGET);
        put(PdfName.RECT, new PdfRectangle(rectangle));
        annotation = true;
        if(pdfname != null && !pdfname.equals(HIGHLIGHT_INVERT))
            put(PdfName.H, pdfname);
    }

    public static PdfFormField createEmpty(PdfWriter pdfwriter)
    {
        PdfFormField pdfformfield = new PdfFormField(pdfwriter);
        return pdfformfield;
    }

    public void setButton(int i)
    {
        put(PdfName.FT, PdfName.BTN);
        if(i != 0)
            put(PdfName.FF, new PdfNumber(i));
    }

    protected static PdfFormField createButton(PdfWriter pdfwriter, int i)
    {
        PdfFormField pdfformfield = new PdfFormField(pdfwriter);
        pdfformfield.setButton(i);
        return pdfformfield;
    }

    public static PdfFormField createPushButton(PdfWriter pdfwriter)
    {
        return createButton(pdfwriter, 0x10000);
    }

    public static PdfFormField createCheckBox(PdfWriter pdfwriter)
    {
        return createButton(pdfwriter, 0);
    }

    public static PdfFormField createRadioButton(PdfWriter pdfwriter, boolean flag)
    {
        return createButton(pdfwriter, 32768 + (flag ? 16384 : 0));
    }

    public static PdfFormField createTextField(PdfWriter pdfwriter, boolean flag, boolean flag1, int i)
    {
        PdfFormField pdfformfield = new PdfFormField(pdfwriter);
        pdfformfield.put(PdfName.FT, PdfName.TX);
        int j = flag ? 4096 : 0;
        j += flag1 ? 8192 : 0;
        pdfformfield.put(PdfName.FF, new PdfNumber(j));
        if(i > 0)
            pdfformfield.put(PdfName.MAXLEN, new PdfNumber(i));
        return pdfformfield;
    }

    protected static PdfFormField createChoice(PdfWriter pdfwriter, int i, PdfArray pdfarray, int j)
    {
        PdfFormField pdfformfield = new PdfFormField(pdfwriter);
        pdfformfield.put(PdfName.FT, PdfName.CH);
        pdfformfield.put(PdfName.FF, new PdfNumber(i));
        pdfformfield.put(PdfName.OPT, pdfarray);
        if(j > 0)
            pdfformfield.put(PdfName.TI, new PdfNumber(j));
        return pdfformfield;
    }

    public static PdfFormField createList(PdfWriter pdfwriter, String as[], int i)
    {
        return createChoice(pdfwriter, 0, processOptions(as), i);
    }

    public static PdfFormField createList(PdfWriter pdfwriter, String as[][], int i)
    {
        return createChoice(pdfwriter, 0, processOptions(as), i);
    }

    public static PdfFormField createCombo(PdfWriter pdfwriter, boolean flag, String as[], int i)
    {
        return createChoice(pdfwriter, 0x20000 + (flag ? 0x40000 : 0), processOptions(as), i);
    }

    public static PdfFormField createCombo(PdfWriter pdfwriter, boolean flag, String as[][], int i)
    {
        return createChoice(pdfwriter, 0x20000 + (flag ? 0x40000 : 0), processOptions(as), i);
    }

    protected static PdfArray processOptions(String as[])
    {
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < as.length; i++)
            pdfarray.add(new PdfString(as[i], "UnicodeBig"));

        return pdfarray;
    }

    protected static PdfArray processOptions(String as[][])
    {
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < as.length; i++)
        {
            String as1[] = as[i];
            PdfArray pdfarray1 = new PdfArray(new PdfString(as1[0], "UnicodeBig"));
            pdfarray1.add(new PdfString(as1[1], "UnicodeBig"));
            pdfarray.add(pdfarray1);
        }

        return pdfarray;
    }

    public static PdfFormField createSignature(PdfWriter pdfwriter)
    {
        PdfFormField pdfformfield = new PdfFormField(pdfwriter);
        pdfformfield.put(PdfName.FT, PdfName.SIG);
        return pdfformfield;
    }

    public PdfFormField getParent()
    {
        return parent;
    }

    public void addKid(PdfFormField pdfformfield)
    {
        pdfformfield.parent = this;
        if(kids == null)
            kids = new ArrayList();
        kids.add(pdfformfield);
    }

    public ArrayList getKids()
    {
        return kids;
    }

    public int setFieldFlags(int i)
    {
        PdfNumber pdfnumber = (PdfNumber)get(PdfName.FF);
        int j;
        if(pdfnumber == null)
            j = 0;
        else
            j = pdfnumber.intValue();
        int k = j | i;
        put(PdfName.FF, new PdfNumber(k));
        return j;
    }

    public void setValueAsString(String s)
    {
        put(PdfName.V, new PdfString(s, "UnicodeBig"));
    }

    public void setValueAsName(String s)
    {
        put(PdfName.V, new PdfName(s));
    }

    public void setValue(PdfSignature pdfsignature)
    {
        put(PdfName.V, pdfsignature);
    }

    public void setDefaultValueAsString(String s)
    {
        put(PdfName.DV, new PdfString(s, "UnicodeBig"));
    }

    public void setDefaultValueAsName(String s)
    {
        put(PdfName.DV, new PdfName(s));
    }

    public void setFieldName(String s)
    {
        if(s != null)
            put(PdfName.T, new PdfString(s, "UnicodeBig"));
    }

    public void setUserName(String s)
    {
        put(PdfName.TU, new PdfString(s, "UnicodeBig"));
    }

    public void setMappingName(String s)
    {
        put(PdfName.TM, new PdfString(s, "UnicodeBig"));
    }

    public void setQuadding(int i)
    {
        put(PdfName.Q, new PdfNumber(i));
    }

    static void mergeResources(PdfDictionary pdfdictionary, PdfDictionary pdfdictionary1, PdfStamperImp pdfstamperimp)
    {
        Object obj = null;
        Object obj1 = null;
        Object obj2 = null;
        for(int i = 0; i < mergeTarget.length; i++)
        {
            PdfName pdfname = mergeTarget[i];
            PdfDictionary pdfdictionary4 = pdfdictionary1.getAsDict(pdfname);
            PdfDictionary pdfdictionary2;
            if((pdfdictionary2 = pdfdictionary4) == null)
                continue;
            PdfDictionary pdfdictionary3;
            if((pdfdictionary3 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(pdfname), pdfdictionary)) == null)
                pdfdictionary3 = new PdfDictionary();
            pdfdictionary3.mergeDifferent(pdfdictionary2);
            pdfdictionary.put(pdfname, pdfdictionary3);
            if(pdfstamperimp != null)
                pdfstamperimp.markUsed(pdfdictionary3);
        }

    }

    static void mergeResources(PdfDictionary pdfdictionary, PdfDictionary pdfdictionary1)
    {
        mergeResources(pdfdictionary, pdfdictionary1, null);
    }

    public void setUsed()
    {
        used = true;
        if(parent != null)
            put(PdfName.PARENT, parent.getIndirectReference());
        if(kids != null)
        {
            PdfArray pdfarray = new PdfArray();
            for(int i = 0; i < kids.size(); i++)
                pdfarray.add(((PdfFormField)kids.get(i)).getIndirectReference());

            put(PdfName.KIDS, pdfarray);
        }
        if(templates == null)
            return;
        PdfDictionary pdfdictionary = new PdfDictionary();
        PdfTemplate pdftemplate;
        for(Iterator iterator = templates.keySet().iterator(); iterator.hasNext(); mergeResources(pdfdictionary, (PdfDictionary)pdftemplate.getResources()))
            pdftemplate = (PdfTemplate)iterator.next();

        put(PdfName.DR, pdfdictionary);
    }

    public static PdfAnnotation shallowDuplicate(PdfAnnotation pdfannotation)
    {
        Object obj;
        if(pdfannotation.isForm())
        {
            obj = new PdfFormField(pdfannotation.writer);
            PdfFormField pdfformfield = (PdfFormField)obj;
            PdfFormField pdfformfield1 = (PdfFormField)pdfannotation;
            pdfformfield.parent = pdfformfield1.parent;
            pdfformfield.kids = pdfformfield1.kids;
        } else
        {
            obj = new PdfAnnotation(pdfannotation.writer, null);
        }
        ((PdfAnnotation) (obj)).merge(pdfannotation);
        obj.form = pdfannotation.form;
        obj.annotation = pdfannotation.annotation;
        obj.templates = pdfannotation.templates;
        return ((PdfAnnotation) (obj));
    }

    public static final int FF_READ_ONLY = 1;
    public static final int FF_REQUIRED = 2;
    public static final int FF_NO_EXPORT = 4;
    public static final int FF_NO_TOGGLE_TO_OFF = 16384;
    public static final int FF_RADIO = 32768;
    public static final int FF_PUSHBUTTON = 0x10000;
    public static final int FF_MULTILINE = 4096;
    public static final int FF_PASSWORD = 8192;
    public static final int FF_COMBO = 0x20000;
    public static final int FF_EDIT = 0x40000;
    public static final int FF_FILESELECT = 0x100000;
    public static final int FF_MULTISELECT = 0x200000;
    public static final int FF_DONOTSPELLCHECK = 0x400000;
    public static final int FF_DONOTSCROLL = 0x800000;
    public static final int FF_COMB = 0x1000000;
    public static final int FF_RADIOSINUNISON = 0x2000000;
    public static final int Q_LEFT = 0;
    public static final int Q_CENTER = 1;
    public static final int Q_RIGHT = 2;
    public static final int MK_NO_ICON = 0;
    public static final int MK_NO_CAPTION = 1;
    public static final int MK_CAPTION_BELOW = 2;
    public static final int MK_CAPTION_ABOVE = 3;
    public static final int MK_CAPTION_RIGHT = 4;
    public static final int MK_CAPTION_LEFT = 5;
    public static final int MK_CAPTION_OVERLAID = 6;
    public static final PdfName IF_SCALE_ALWAYS;
    public static final PdfName IF_SCALE_BIGGER;
    public static final PdfName IF_SCALE_SMALLER;
    public static final PdfName IF_SCALE_NEVER;
    public static final PdfName IF_SCALE_ANAMORPHIC;
    public static final PdfName IF_SCALE_PROPORTIONAL;
    public static final boolean MULTILINE = true;
    public static final boolean SINGLELINE = false;
    public static final boolean PLAINTEXT = false;
    public static final boolean PASSWORD = true;
    static PdfName mergeTarget[];
    protected PdfFormField parent;
    protected ArrayList kids;

    static 
    {
        IF_SCALE_ALWAYS = PdfName.A;
        IF_SCALE_BIGGER = PdfName.B;
        IF_SCALE_SMALLER = PdfName.S;
        IF_SCALE_NEVER = PdfName.N;
        IF_SCALE_ANAMORPHIC = PdfName.A;
        IF_SCALE_PROPORTIONAL = PdfName.P;
        mergeTarget = (new PdfName[] {
            PdfName.FONT, PdfName.XOBJECT, PdfName.COLORSPACE, PdfName.PATTERN
        });
    }
}

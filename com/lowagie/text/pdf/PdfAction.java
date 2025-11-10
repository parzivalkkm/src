// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.collection.PdfTargetDictionary;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfString, PdfLiteral, PdfRendition, 
//            PdfName, PdfNumber, PdfStream, PdfArray, 
//            PdfAnnotation, PdfBoolean, PdfIndirectReference, PdfLayer, 
//            PdfEncodings, PdfWriter, PdfIndirectObject, PdfObject, 
//            PdfDestination, PdfFileSpecification

public class PdfAction extends PdfDictionary
{

    public PdfAction()
    {
    }

    public PdfAction(URL url)
    {
        this(url.toExternalForm());
    }

    public PdfAction(URL url, boolean flag)
    {
        this(url.toExternalForm(), flag);
    }

    public PdfAction(String s)
    {
        this(s, false);
    }

    public PdfAction(String s, boolean flag)
    {
        put(PdfName.S, PdfName.URI);
        put(PdfName.URI, new PdfString(s));
        if(flag)
            put(PdfName.ISMAP, PdfBoolean.PDFTRUE);
    }

    PdfAction(PdfIndirectReference pdfindirectreference)
    {
        put(PdfName.S, PdfName.GOTO);
        put(PdfName.D, pdfindirectreference);
    }

    public PdfAction(String s, String s1)
    {
        put(PdfName.S, PdfName.GOTOR);
        put(PdfName.F, new PdfString(s));
        put(PdfName.D, new PdfString(s1));
    }

    public PdfAction(String s, int i)
    {
        put(PdfName.S, PdfName.GOTOR);
        put(PdfName.F, new PdfString(s));
        put(PdfName.D, new PdfLiteral("[" + (i - 1) + " /FitH 10000]"));
    }

    public PdfAction(int i)
    {
        put(PdfName.S, PdfName.NAMED);
        switch(i)
        {
        case 1: // '\001'
            put(PdfName.N, PdfName.FIRSTPAGE);
            break;

        case 4: // '\004'
            put(PdfName.N, PdfName.LASTPAGE);
            break;

        case 3: // '\003'
            put(PdfName.N, PdfName.NEXTPAGE);
            break;

        case 2: // '\002'
            put(PdfName.N, PdfName.PREVPAGE);
            break;

        case 5: // '\005'
            put(PdfName.S, PdfName.JAVASCRIPT);
            put(PdfName.JS, new PdfString("this.print(true);\r"));
            break;

        default:
            throw new RuntimeException("Invalid named action.");
        }
    }

    public PdfAction(String s, String s1, String s2, String s3)
    {
        put(PdfName.S, PdfName.LAUNCH);
        if(s1 == null && s2 == null && s3 == null)
        {
            put(PdfName.F, new PdfString(s));
        } else
        {
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.F, new PdfString(s));
            if(s1 != null)
                pdfdictionary.put(PdfName.P, new PdfString(s1));
            if(s2 != null)
                pdfdictionary.put(PdfName.O, new PdfString(s2));
            if(s3 != null)
                pdfdictionary.put(PdfName.D, new PdfString(s3));
            put(PdfName.WIN, pdfdictionary);
        }
    }

    public static PdfAction createLaunch(String s, String s1, String s2, String s3)
    {
        return new PdfAction(s, s1, s2, s3);
    }

    public static PdfAction rendition(String s, PdfFileSpecification pdffilespecification, String s1, PdfIndirectReference pdfindirectreference)
        throws IOException
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.RENDITION);
        pdfaction.put(PdfName.R, new PdfRendition(s, pdffilespecification, s1));
        pdfaction.put(new PdfName("OP"), new PdfNumber(0));
        pdfaction.put(new PdfName("AN"), pdfindirectreference);
        return pdfaction;
    }

    public static PdfAction javaScript(String s, PdfWriter pdfwriter, boolean flag)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.JAVASCRIPT);
        if(flag && s.length() < 50)
            pdfaction.put(PdfName.JS, new PdfString(s, "UnicodeBig"));
        else
        if(!flag && s.length() < 100)
            pdfaction.put(PdfName.JS, new PdfString(s));
        else
            try
            {
                byte abyte0[] = PdfEncodings.convertToBytes(s, flag ? "UnicodeBig" : "PDF");
                PdfStream pdfstream = new PdfStream(abyte0);
                pdfstream.flateCompress(pdfwriter.getCompressionLevel());
                pdfaction.put(PdfName.JS, pdfwriter.addToBody(pdfstream).getIndirectReference());
            }
            catch(Exception exception)
            {
                pdfaction.put(PdfName.JS, new PdfString(s));
            }
        return pdfaction;
    }

    public static PdfAction javaScript(String s, PdfWriter pdfwriter)
    {
        return javaScript(s, pdfwriter, false);
    }

    static PdfAction createHide(PdfObject pdfobject, boolean flag)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.HIDE);
        pdfaction.put(PdfName.T, pdfobject);
        if(!flag)
            pdfaction.put(PdfName.H, PdfBoolean.PDFFALSE);
        return pdfaction;
    }

    public static PdfAction createHide(PdfAnnotation pdfannotation, boolean flag)
    {
        return createHide(((PdfObject) (pdfannotation.getIndRef())), flag);
    }

    public static PdfAction createHide(String s, boolean flag)
    {
        return createHide(((PdfObject) (new PdfString(s))), flag);
    }

    static PdfArray buildArray(Object aobj[])
    {
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < aobj.length; i++)
        {
            Object obj = aobj[i];
            if(obj instanceof String)
            {
                pdfarray.add(new PdfString((String)obj));
                continue;
            }
            if(obj instanceof PdfAnnotation)
                pdfarray.add(((PdfAnnotation)obj).getIndRef());
            else
                throw new RuntimeException("The array must contain String or PdfAnnotation.");
        }

        return pdfarray;
    }

    public static PdfAction createHide(Object aobj[], boolean flag)
    {
        return createHide(((PdfObject) (buildArray(aobj))), flag);
    }

    public static PdfAction createSubmitForm(String s, Object aobj[], int i)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.SUBMITFORM);
        PdfDictionary pdfdictionary = new PdfDictionary();
        pdfdictionary.put(PdfName.F, new PdfString(s));
        pdfdictionary.put(PdfName.FS, com.lowagie.text.pdf.PdfName.URL);
        pdfaction.put(PdfName.F, pdfdictionary);
        if(aobj != null)
            pdfaction.put(PdfName.FIELDS, buildArray(aobj));
        pdfaction.put(PdfName.FLAGS, new PdfNumber(i));
        return pdfaction;
    }

    public static PdfAction createResetForm(Object aobj[], int i)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.RESETFORM);
        if(aobj != null)
            pdfaction.put(PdfName.FIELDS, buildArray(aobj));
        pdfaction.put(PdfName.FLAGS, new PdfNumber(i));
        return pdfaction;
    }

    public static PdfAction createImportData(String s)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.IMPORTDATA);
        pdfaction.put(PdfName.F, new PdfString(s));
        return pdfaction;
    }

    public void next(PdfAction pdfaction)
    {
        PdfObject pdfobject = get(PdfName.NEXT);
        if(pdfobject == null)
            put(PdfName.NEXT, pdfaction);
        else
        if(pdfobject.isDictionary())
        {
            PdfArray pdfarray = new PdfArray(pdfobject);
            pdfarray.add(pdfaction);
            put(PdfName.NEXT, pdfarray);
        } else
        {
            ((PdfArray)pdfobject).add(pdfaction);
        }
    }

    public static PdfAction gotoLocalPage(int i, PdfDestination pdfdestination, PdfWriter pdfwriter)
    {
        PdfIndirectReference pdfindirectreference = pdfwriter.getPageReference(i);
        pdfdestination.addPage(pdfindirectreference);
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.GOTO);
        pdfaction.put(PdfName.D, pdfdestination);
        return pdfaction;
    }

    public static PdfAction gotoLocalPage(String s, boolean flag)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.GOTO);
        if(flag)
            pdfaction.put(PdfName.D, new PdfName(s));
        else
            pdfaction.put(PdfName.D, new PdfString(s, null));
        return pdfaction;
    }

    public static PdfAction gotoRemotePage(String s, String s1, boolean flag, boolean flag1)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.F, new PdfString(s));
        pdfaction.put(PdfName.S, PdfName.GOTOR);
        if(flag)
            pdfaction.put(PdfName.D, new PdfName(s1));
        else
            pdfaction.put(PdfName.D, new PdfString(s1, null));
        if(flag1)
            pdfaction.put(PdfName.NEWWINDOW, PdfBoolean.PDFTRUE);
        return pdfaction;
    }

    public static PdfAction gotoEmbedded(String s, PdfTargetDictionary pdftargetdictionary, String s1, boolean flag, boolean flag1)
    {
        if(flag)
            return gotoEmbedded(s, pdftargetdictionary, ((PdfObject) (new PdfName(s1))), flag1);
        else
            return gotoEmbedded(s, pdftargetdictionary, ((PdfObject) (new PdfString(s1, null))), flag1);
    }

    public static PdfAction gotoEmbedded(String s, PdfTargetDictionary pdftargetdictionary, PdfObject pdfobject, boolean flag)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.GOTOE);
        pdfaction.put(PdfName.T, pdftargetdictionary);
        pdfaction.put(PdfName.D, pdfobject);
        pdfaction.put(PdfName.NEWWINDOW, new PdfBoolean(flag));
        if(s != null)
            pdfaction.put(PdfName.F, new PdfString(s));
        return pdfaction;
    }

    public static PdfAction setOCGstate(ArrayList arraylist, boolean flag)
    {
        PdfAction pdfaction = new PdfAction();
        pdfaction.put(PdfName.S, PdfName.SETOCGSTATE);
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < arraylist.size(); i++)
        {
            Object obj = arraylist.get(i);
            if(obj == null)
                continue;
            if(obj instanceof PdfIndirectReference)
            {
                pdfarray.add((PdfIndirectReference)obj);
                continue;
            }
            if(obj instanceof PdfLayer)
            {
                pdfarray.add(((PdfLayer)obj).getRef());
                continue;
            }
            if(obj instanceof PdfName)
            {
                pdfarray.add((PdfName)obj);
                continue;
            }
            if(obj instanceof String)
            {
                PdfName pdfname = null;
                String s = (String)obj;
                if(s.equalsIgnoreCase("on"))
                    pdfname = PdfName.ON;
                else
                if(s.equalsIgnoreCase("off"))
                    pdfname = PdfName.OFF;
                else
                if(s.equalsIgnoreCase("toggle"))
                    pdfname = PdfName.TOGGLE;
                else
                    throw new IllegalArgumentException("A string '" + s + " was passed in state. Only 'ON', 'OFF' and 'Toggle' are allowed.");
                pdfarray.add(pdfname);
            } else
            {
                throw new IllegalArgumentException("Invalid type was passed in state: " + obj.getClass().getName());
            }
        }

        pdfaction.put(PdfName.STATE, pdfarray);
        if(!flag)
            pdfaction.put(PdfName.PRESERVERB, PdfBoolean.PDFFALSE);
        return pdfaction;
    }

    public static final int FIRSTPAGE = 1;
    public static final int PREVPAGE = 2;
    public static final int NEXTPAGE = 3;
    public static final int LASTPAGE = 4;
    public static final int PRINTDIALOG = 5;
    public static final int SUBMIT_EXCLUDE = 1;
    public static final int SUBMIT_INCLUDE_NO_VALUE_FIELDS = 2;
    public static final int SUBMIT_HTML_FORMAT = 4;
    public static final int SUBMIT_HTML_GET = 8;
    public static final int SUBMIT_COORDINATES = 16;
    public static final int SUBMIT_XFDF = 32;
    public static final int SUBMIT_INCLUDE_APPEND_SAVES = 64;
    public static final int SUBMIT_INCLUDE_ANNOTATIONS = 128;
    public static final int SUBMIT_PDF = 256;
    public static final int SUBMIT_CANONICAL_FORMAT = 512;
    public static final int SUBMIT_EXCL_NON_USER_ANNOTS = 1024;
    public static final int SUBMIT_EXCL_F_KEY = 2048;
    public static final int SUBMIT_EMBED_FORM = 8196;
    public static final int RESET_EXCLUDE = 1;
}

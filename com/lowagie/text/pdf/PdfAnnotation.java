// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.awt.Color;
import java.io.IOException;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfRectangle, PdfBorderArray, PdfColor, 
//            PdfNumber, PdfName, PdfString, PdfArray, 
//            GrayColor, CMYKColor, PdfAction, PdfWriter, 
//            PdfIndirectObject, PdfBoolean, PdfDestination, PdfFileSpecification, 
//            PdfContentByte, ByteBuffer, PdfTemplate, PdfObject, 
//            ExtendedColor, PdfOCG, PdfStructureElement, PdfIndirectReference, 
//            PdfBorderDictionary, PRIndirectReference, PdfReader

public class PdfAnnotation extends PdfDictionary
{
    public static class PdfImportedLink
    {

        public boolean isInternal()
        {
            return destination != null;
        }

        public int getDestinationPage()
        {
            if(!isInternal())
                return 0;
            PdfIndirectReference pdfindirectreference = destination.getAsIndirectObject(0);
            PRIndirectReference prindirectreference = (PRIndirectReference)pdfindirectreference;
            PdfReader pdfreader = prindirectreference.getReader();
            for(int i = 1; i <= pdfreader.getNumberOfPages(); i++)
            {
                PRIndirectReference prindirectreference1 = pdfreader.getPageOrigRef(i);
                if(prindirectreference1.getGeneration() == prindirectreference.getGeneration() && prindirectreference1.getNumber() == prindirectreference.getNumber())
                    return i;
            }

            throw new IllegalArgumentException("Page not found.");
        }

        public void setDestinationPage(int i)
        {
            if(!isInternal())
            {
                throw new IllegalArgumentException("Cannot change destination of external link");
            } else
            {
                newPage = i;
                return;
            }
        }

        public void transformDestination(float f, float f1, float f2, float f3, float f4, float f5)
        {
            if(!isInternal())
                throw new IllegalArgumentException("Cannot change destination of external link");
            if(destination.getAsName(1).equals(PdfName.XYZ))
            {
                float f6 = destination.getAsNumber(2).floatValue();
                float f7 = destination.getAsNumber(3).floatValue();
                float f8 = f6 * f + f7 * f2 + f4;
                float f9 = f6 * f1 + f7 * f3 + f5;
                destination.set(2, new PdfNumber(f8));
                destination.set(3, new PdfNumber(f9));
            }
        }

        public void transformRect(float f, float f1, float f2, float f3, float f4, float f5)
        {
            float f6 = llx * f + lly * f2 + f4;
            float f7 = llx * f1 + lly * f3 + f5;
            llx = f6;
            lly = f7;
            f6 = urx * f + ury * f2 + f4;
            f7 = urx * f1 + ury * f3 + f5;
            urx = f6;
            ury = f7;
        }

        public PdfAnnotation createAnnotation(PdfWriter pdfwriter)
        {
            PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, new Rectangle(llx, lly, urx, ury));
            if(newPage != 0)
            {
                PdfIndirectReference pdfindirectreference = pdfwriter.getPageReference(newPage);
                destination.set(0, pdfindirectreference);
            }
            if(destination != null)
                pdfannotation.put(PdfName.DEST, destination);
            pdfannotation.hashMap.putAll(parameters);
            return pdfannotation;
        }

        float llx;
        float lly;
        float urx;
        float ury;
        HashMap parameters;
        PdfArray destination;
        int newPage;

        PdfImportedLink(PdfDictionary pdfdictionary)
        {
            parameters = new HashMap();
            destination = null;
            newPage = 0;
            parameters.putAll(pdfdictionary.hashMap);
            try
            {
                destination = (PdfArray)parameters.remove(PdfName.DEST);
            }
            catch(ClassCastException classcastexception)
            {
                throw new IllegalArgumentException("You have to consolidate the named destinations of your reader.");
            }
            if(destination != null)
                destination = new PdfArray(destination);
            PdfArray pdfarray = (PdfArray)parameters.remove(PdfName.RECT);
            llx = pdfarray.getAsNumber(0).floatValue();
            lly = pdfarray.getAsNumber(1).floatValue();
            urx = pdfarray.getAsNumber(2).floatValue();
            ury = pdfarray.getAsNumber(3).floatValue();
        }
    }


    public PdfAnnotation(PdfWriter pdfwriter, Rectangle rectangle)
    {
        form = false;
        annotation = true;
        used = false;
        placeInPage = -1;
        writer = pdfwriter;
        if(rectangle != null)
            put(PdfName.RECT, new PdfRectangle(rectangle));
    }

    public PdfAnnotation(PdfWriter pdfwriter, float f, float f1, float f2, float f3, PdfString pdfstring, PdfString pdfstring1)
    {
        form = false;
        annotation = true;
        used = false;
        placeInPage = -1;
        writer = pdfwriter;
        put(PdfName.SUBTYPE, PdfName.TEXT);
        put(PdfName.T, pdfstring);
        put(PdfName.RECT, new PdfRectangle(f, f1, f2, f3));
        put(PdfName.CONTENTS, pdfstring1);
    }

    public PdfAnnotation(PdfWriter pdfwriter, float f, float f1, float f2, float f3, PdfAction pdfaction)
    {
        form = false;
        annotation = true;
        used = false;
        placeInPage = -1;
        writer = pdfwriter;
        put(PdfName.SUBTYPE, PdfName.LINK);
        put(PdfName.RECT, new PdfRectangle(f, f1, f2, f3));
        put(PdfName.A, pdfaction);
        put(PdfName.BORDER, new PdfBorderArray(0.0F, 0.0F, 0.0F));
        put(PdfName.C, new PdfColor(0, 0, 255));
    }

    public static PdfAnnotation createScreen(PdfWriter pdfwriter, Rectangle rectangle, String s, PdfFileSpecification pdffilespecification, String s1, boolean flag)
        throws IOException
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.SCREEN);
        pdfannotation.put(PdfName.F, new PdfNumber(4));
        pdfannotation.put(PdfName.TYPE, PdfName.ANNOT);
        pdfannotation.setPage();
        PdfIndirectReference pdfindirectreference = pdfannotation.getIndRef();
        PdfAction pdfaction = PdfAction.rendition(s, pdffilespecification, s1, pdfindirectreference);
        PdfIndirectReference pdfindirectreference1 = pdfwriter.addToBody(pdfaction).getIndirectReference();
        if(flag)
        {
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(new PdfName("PV"), pdfindirectreference1);
            pdfannotation.put(PdfName.AA, pdfdictionary);
        }
        pdfannotation.put(PdfName.A, pdfindirectreference1);
        return pdfannotation;
    }

    /**
     * @deprecated Method getIndirectReference is deprecated
     */

    public PdfIndirectReference getIndirectReference()
    {
        return getIndRef();
    }

    public PdfIndirectReference getIndRef()
    {
        if(super.getIndRef() == null)
            setIndRef(writer.getPdfIndirectReference());
        return super.getIndRef();
    }

    public static PdfAnnotation createText(PdfWriter pdfwriter, Rectangle rectangle, String s, String s1, boolean flag, String s2)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.TEXT);
        if(s != null)
            pdfannotation.put(PdfName.T, new PdfString(s, "UnicodeBig"));
        if(s1 != null)
            pdfannotation.put(PdfName.CONTENTS, new PdfString(s1, "UnicodeBig"));
        if(flag)
            pdfannotation.put(PdfName.OPEN, PdfBoolean.PDFTRUE);
        if(s2 != null)
            pdfannotation.put(PdfName.NAME, new PdfName(s2));
        return pdfannotation;
    }

    protected static PdfAnnotation createLink(PdfWriter pdfwriter, Rectangle rectangle, PdfName pdfname)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.LINK);
        if(!pdfname.equals(HIGHLIGHT_INVERT))
            pdfannotation.put(PdfName.H, pdfname);
        return pdfannotation;
    }

    public static PdfAnnotation createLink(PdfWriter pdfwriter, Rectangle rectangle, PdfName pdfname, PdfAction pdfaction)
    {
        PdfAnnotation pdfannotation = createLink(pdfwriter, rectangle, pdfname);
        pdfannotation.putEx(PdfName.A, pdfaction);
        return pdfannotation;
    }

    public static PdfAnnotation createLink(PdfWriter pdfwriter, Rectangle rectangle, PdfName pdfname, String s)
    {
        PdfAnnotation pdfannotation = createLink(pdfwriter, rectangle, pdfname);
        pdfannotation.put(PdfName.DEST, new PdfString(s));
        return pdfannotation;
    }

    public static PdfAnnotation createLink(PdfWriter pdfwriter, Rectangle rectangle, PdfName pdfname, int i, PdfDestination pdfdestination)
    {
        PdfAnnotation pdfannotation = createLink(pdfwriter, rectangle, pdfname);
        PdfIndirectReference pdfindirectreference = pdfwriter.getPageReference(i);
        pdfdestination.addPage(pdfindirectreference);
        pdfannotation.put(PdfName.DEST, pdfdestination);
        return pdfannotation;
    }

    public static PdfAnnotation createFreeText(PdfWriter pdfwriter, Rectangle rectangle, String s, PdfContentByte pdfcontentbyte)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.FREETEXT);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        pdfannotation.setDefaultAppearanceString(pdfcontentbyte);
        return pdfannotation;
    }

    public static PdfAnnotation createLine(PdfWriter pdfwriter, Rectangle rectangle, String s, float f, float f1, float f2, float f3)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.LINE);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        PdfArray pdfarray = new PdfArray(new PdfNumber(f));
        pdfarray.add(new PdfNumber(f1));
        pdfarray.add(new PdfNumber(f2));
        pdfarray.add(new PdfNumber(f3));
        pdfannotation.put(PdfName.L, pdfarray);
        return pdfannotation;
    }

    public static PdfAnnotation createSquareCircle(PdfWriter pdfwriter, Rectangle rectangle, String s, boolean flag)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        if(flag)
            pdfannotation.put(PdfName.SUBTYPE, PdfName.SQUARE);
        else
            pdfannotation.put(PdfName.SUBTYPE, PdfName.CIRCLE);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        return pdfannotation;
    }

    public static PdfAnnotation createMarkup(PdfWriter pdfwriter, Rectangle rectangle, String s, int i, float af[])
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        PdfName pdfname = PdfName.HIGHLIGHT;
        switch(i)
        {
        case 1: // '\001'
            pdfname = PdfName.UNDERLINE;
            break;

        case 2: // '\002'
            pdfname = PdfName.STRIKEOUT;
            break;

        case 3: // '\003'
            pdfname = PdfName.SQUIGGLY;
            break;
        }
        pdfannotation.put(PdfName.SUBTYPE, pdfname);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        PdfArray pdfarray = new PdfArray();
        for(int j = 0; j < af.length; j++)
            pdfarray.add(new PdfNumber(af[j]));

        pdfannotation.put(PdfName.QUADPOINTS, pdfarray);
        return pdfannotation;
    }

    public static PdfAnnotation createStamp(PdfWriter pdfwriter, Rectangle rectangle, String s, String s1)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.STAMP);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        pdfannotation.put(PdfName.NAME, new PdfName(s1));
        return pdfannotation;
    }

    public static PdfAnnotation createInk(PdfWriter pdfwriter, Rectangle rectangle, String s, float af[][])
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.INK);
        pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < af.length; i++)
        {
            PdfArray pdfarray1 = new PdfArray();
            float af1[] = af[i];
            for(int j = 0; j < af1.length; j++)
                pdfarray1.add(new PdfNumber(af1[j]));

            pdfarray.add(pdfarray1);
        }

        pdfannotation.put(PdfName.INKLIST, pdfarray);
        return pdfannotation;
    }

    public static PdfAnnotation createFileAttachment(PdfWriter pdfwriter, Rectangle rectangle, String s, byte abyte0[], String s1, String s2)
        throws IOException
    {
        return createFileAttachment(pdfwriter, rectangle, s, PdfFileSpecification.fileEmbedded(pdfwriter, s1, s2, abyte0));
    }

    public static PdfAnnotation createFileAttachment(PdfWriter pdfwriter, Rectangle rectangle, String s, PdfFileSpecification pdffilespecification)
        throws IOException
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.FILEATTACHMENT);
        if(s != null)
            pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        pdfannotation.put(PdfName.FS, pdffilespecification.getReference());
        return pdfannotation;
    }

    public static PdfAnnotation createPopup(PdfWriter pdfwriter, Rectangle rectangle, String s, boolean flag)
    {
        PdfAnnotation pdfannotation = new PdfAnnotation(pdfwriter, rectangle);
        pdfannotation.put(PdfName.SUBTYPE, PdfName.POPUP);
        if(s != null)
            pdfannotation.put(PdfName.CONTENTS, new PdfString(s, "UnicodeBig"));
        if(flag)
            pdfannotation.put(PdfName.OPEN, PdfBoolean.PDFTRUE);
        return pdfannotation;
    }

    public void setDefaultAppearanceString(PdfContentByte pdfcontentbyte)
    {
        byte abyte0[] = pdfcontentbyte.getInternalBuffer().toByteArray();
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
            if(abyte0[j] == 10)
                abyte0[j] = 32;

        put(PdfName.DA, new PdfString(abyte0));
    }

    public void setFlags(int i)
    {
        if(i == 0)
            remove(PdfName.F);
        else
            put(PdfName.F, new PdfNumber(i));
    }

    public void setBorder(PdfBorderArray pdfborderarray)
    {
        put(PdfName.BORDER, pdfborderarray);
    }

    public void setBorderStyle(PdfBorderDictionary pdfborderdictionary)
    {
        put(PdfName.BS, pdfborderdictionary);
    }

    public void setHighlighting(PdfName pdfname)
    {
        if(pdfname.equals(HIGHLIGHT_INVERT))
            remove(PdfName.H);
        else
            put(PdfName.H, pdfname);
    }

    public void setAppearance(PdfName pdfname, PdfTemplate pdftemplate)
    {
        PdfDictionary pdfdictionary = (PdfDictionary)get(PdfName.AP);
        if(pdfdictionary == null)
            pdfdictionary = new PdfDictionary();
        pdfdictionary.put(pdfname, pdftemplate.getIndirectReference());
        put(PdfName.AP, pdfdictionary);
        if(!form)
            return;
        if(templates == null)
            templates = new HashMap();
        templates.put(pdftemplate, null);
    }

    public void setAppearance(PdfName pdfname, String s, PdfTemplate pdftemplate)
    {
        PdfDictionary pdfdictionary = (PdfDictionary)get(PdfName.AP);
        if(pdfdictionary == null)
            pdfdictionary = new PdfDictionary();
        PdfObject pdfobject = pdfdictionary.get(pdfname);
        PdfDictionary pdfdictionary1;
        if(pdfobject != null && pdfobject.isDictionary())
            pdfdictionary1 = (PdfDictionary)pdfobject;
        else
            pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(new PdfName(s), pdftemplate.getIndirectReference());
        pdfdictionary.put(pdfname, pdfdictionary1);
        put(PdfName.AP, pdfdictionary);
        if(!form)
            return;
        if(templates == null)
            templates = new HashMap();
        templates.put(pdftemplate, null);
    }

    public void setAppearanceState(String s)
    {
        if(s == null)
        {
            remove(PdfName.AS);
            return;
        } else
        {
            put(PdfName.AS, new PdfName(s));
            return;
        }
    }

    public void setColor(Color color)
    {
        put(PdfName.C, new PdfColor(color));
    }

    public void setTitle(String s)
    {
        if(s == null)
        {
            remove(PdfName.T);
            return;
        } else
        {
            put(PdfName.T, new PdfString(s, "UnicodeBig"));
            return;
        }
    }

    public void setPopup(PdfAnnotation pdfannotation)
    {
        put(PdfName.POPUP, pdfannotation.getIndirectReference());
        pdfannotation.put(PdfName.PARENT, getIndirectReference());
    }

    public void setAction(PdfAction pdfaction)
    {
        put(PdfName.A, pdfaction);
    }

    public void setAdditionalActions(PdfName pdfname, PdfAction pdfaction)
    {
        PdfObject pdfobject = get(PdfName.AA);
        PdfDictionary pdfdictionary;
        if(pdfobject != null && pdfobject.isDictionary())
            pdfdictionary = (PdfDictionary)pdfobject;
        else
            pdfdictionary = new PdfDictionary();
        pdfdictionary.put(pdfname, pdfaction);
        put(PdfName.AA, pdfdictionary);
    }

    public boolean isUsed()
    {
        return used;
    }

    public void setUsed()
    {
        used = true;
    }

    public HashMap getTemplates()
    {
        return templates;
    }

    public boolean isForm()
    {
        return form;
    }

    public boolean isAnnotation()
    {
        return annotation;
    }

    public void setPage(int i)
    {
        put(PdfName.P, writer.getPageReference(i));
    }

    public void setPage()
    {
        put(PdfName.P, writer.getCurrentPage());
    }

    public int getPlaceInPage()
    {
        return placeInPage;
    }

    public void setPlaceInPage(int i)
    {
        placeInPage = i;
    }

    public void setRotate(int i)
    {
        put(PdfName.ROTATE, new PdfNumber(i));
    }

    PdfDictionary getMK()
    {
        PdfDictionary pdfdictionary = (PdfDictionary)get(PdfName.MK);
        if(pdfdictionary == null)
        {
            pdfdictionary = new PdfDictionary();
            put(PdfName.MK, pdfdictionary);
        }
        return pdfdictionary;
    }

    public void setMKRotation(int i)
    {
        getMK().put(PdfName.R, new PdfNumber(i));
    }

    public static PdfArray getMKColor(Color color)
    {
        PdfArray pdfarray = new PdfArray();
        int i = ExtendedColor.getType(color);
        switch(i)
        {
        case 1: // '\001'
            pdfarray.add(new PdfNumber(((GrayColor)color).getGray()));
            break;

        case 2: // '\002'
            CMYKColor cmykcolor = (CMYKColor)color;
            pdfarray.add(new PdfNumber(cmykcolor.getCyan()));
            pdfarray.add(new PdfNumber(cmykcolor.getMagenta()));
            pdfarray.add(new PdfNumber(cmykcolor.getYellow()));
            pdfarray.add(new PdfNumber(cmykcolor.getBlack()));
            break;

        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            throw new RuntimeException("Separations, patterns and shadings are not allowed in MK dictionary.");

        default:
            pdfarray.add(new PdfNumber((float)color.getRed() / 255F));
            pdfarray.add(new PdfNumber((float)color.getGreen() / 255F));
            pdfarray.add(new PdfNumber((float)color.getBlue() / 255F));
            break;
        }
        return pdfarray;
    }

    public void setMKBorderColor(Color color)
    {
        if(color == null)
            getMK().remove(PdfName.BC);
        else
            getMK().put(PdfName.BC, getMKColor(color));
    }

    public void setMKBackgroundColor(Color color)
    {
        if(color == null)
            getMK().remove(PdfName.BG);
        else
            getMK().put(PdfName.BG, getMKColor(color));
    }

    public void setMKNormalCaption(String s)
    {
        getMK().put(PdfName.CA, new PdfString(s, "UnicodeBig"));
    }

    public void setMKRolloverCaption(String s)
    {
        getMK().put(PdfName.RC, new PdfString(s, "UnicodeBig"));
    }

    public void setMKAlternateCaption(String s)
    {
        getMK().put(PdfName.AC, new PdfString(s, "UnicodeBig"));
    }

    public void setMKNormalIcon(PdfTemplate pdftemplate)
    {
        getMK().put(PdfName.I, pdftemplate.getIndirectReference());
    }

    public void setMKRolloverIcon(PdfTemplate pdftemplate)
    {
        getMK().put(PdfName.RI, pdftemplate.getIndirectReference());
    }

    public void setMKAlternateIcon(PdfTemplate pdftemplate)
    {
        getMK().put(PdfName.IX, pdftemplate.getIndirectReference());
    }

    public void setMKIconFit(PdfName pdfname, PdfName pdfname1, float f, float f1, boolean flag)
    {
        PdfDictionary pdfdictionary = new PdfDictionary();
        if(!pdfname.equals(PdfName.A))
            pdfdictionary.put(PdfName.SW, pdfname);
        if(!pdfname1.equals(PdfName.P))
            pdfdictionary.put(PdfName.S, pdfname1);
        if(f != 0.5F || f1 != 0.5F)
        {
            PdfArray pdfarray = new PdfArray(new PdfNumber(f));
            pdfarray.add(new PdfNumber(f1));
            pdfdictionary.put(PdfName.A, pdfarray);
        }
        if(flag)
            pdfdictionary.put(PdfName.FB, PdfBoolean.PDFTRUE);
        getMK().put(PdfName.IF, pdfdictionary);
    }

    public void setMKTextPosition(int i)
    {
        getMK().put(PdfName.TP, new PdfNumber(i));
    }

    public void setLayer(PdfOCG pdfocg)
    {
        put(PdfName.OC, pdfocg.getRef());
    }

    public void setMarkedObject(PdfStructureElement pdfstructureelement)
    {
        put(PdfName.STRUCTPARENT, new PdfNumber(pdfstructureelement.getMCID()));
        pdfstructureelement.setMarkedObject(getIndRef(), writer.getCurrentPage());
    }

    public void setName(String s)
    {
        put(PdfName.NM, new PdfString(s));
    }

    public static final PdfName HIGHLIGHT_NONE;
    public static final PdfName HIGHLIGHT_INVERT;
    public static final PdfName HIGHLIGHT_OUTLINE;
    public static final PdfName HIGHLIGHT_PUSH;
    public static final PdfName HIGHLIGHT_TOGGLE;
    public static final int FLAGS_INVISIBLE = 1;
    public static final int FLAGS_HIDDEN = 2;
    public static final int FLAGS_PRINT = 4;
    public static final int FLAGS_NOZOOM = 8;
    public static final int FLAGS_NOROTATE = 16;
    public static final int FLAGS_NOVIEW = 32;
    public static final int FLAGS_READONLY = 64;
    public static final int FLAGS_LOCKED = 128;
    public static final int FLAGS_TOGGLENOVIEW = 256;
    public static final PdfName APPEARANCE_NORMAL;
    public static final PdfName APPEARANCE_ROLLOVER;
    public static final PdfName APPEARANCE_DOWN;
    public static final PdfName AA_ENTER;
    public static final PdfName AA_EXIT;
    public static final PdfName AA_DOWN;
    public static final PdfName AA_UP;
    public static final PdfName AA_FOCUS;
    public static final PdfName AA_BLUR;
    public static final PdfName AA_JS_KEY;
    public static final PdfName AA_JS_FORMAT;
    public static final PdfName AA_JS_CHANGE;
    public static final PdfName AA_JS_OTHER_CHANGE;
    public static final int MARKUP_HIGHLIGHT = 0;
    public static final int MARKUP_UNDERLINE = 1;
    public static final int MARKUP_STRIKEOUT = 2;
    public static final int MARKUP_SQUIGGLY = 3;
    protected PdfWriter writer;
    protected HashMap templates;
    protected boolean form;
    protected boolean annotation;
    protected boolean used;
    private int placeInPage;

    static 
    {
        HIGHLIGHT_NONE = PdfName.N;
        HIGHLIGHT_INVERT = PdfName.I;
        HIGHLIGHT_OUTLINE = PdfName.O;
        HIGHLIGHT_PUSH = PdfName.P;
        HIGHLIGHT_TOGGLE = PdfName.T;
        APPEARANCE_NORMAL = PdfName.N;
        APPEARANCE_ROLLOVER = PdfName.R;
        APPEARANCE_DOWN = PdfName.D;
        AA_ENTER = PdfName.E;
        AA_EXIT = PdfName.X;
        AA_DOWN = PdfName.D;
        AA_UP = PdfName.U;
        AA_FOCUS = PdfName.FO;
        AA_BLUR = PdfName.BL;
        AA_JS_KEY = PdfName.K;
        AA_JS_FORMAT = PdfName.F;
        AA_JS_CHANGE = PdfName.V;
        AA_JS_OTHER_CHANGE = PdfName.C;
    }
}

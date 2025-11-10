// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import com.lowagie.text.pdf.*;
import com.lowagie.text.pdf.interfaces.PdfViewerPreferences;

public class PdfViewerPreferencesImp
    implements PdfViewerPreferences
{

    public PdfViewerPreferencesImp()
    {
        pageLayoutAndMode = 0;
        viewerPreferences = new PdfDictionary();
    }

    public int getPageLayoutAndMode()
    {
        return pageLayoutAndMode;
    }

    public PdfDictionary getViewerPreferences()
    {
        return viewerPreferences;
    }

    public void setViewerPreferences(int i)
    {
        pageLayoutAndMode |= i;
        if((i & 0xfff000) != 0)
        {
            pageLayoutAndMode = 0xff000fff & pageLayoutAndMode;
            if((i & 0x1000) != 0)
                viewerPreferences.put(PdfName.HIDETOOLBAR, PdfBoolean.PDFTRUE);
            if((i & 0x2000) != 0)
                viewerPreferences.put(PdfName.HIDEMENUBAR, PdfBoolean.PDFTRUE);
            if((i & 0x4000) != 0)
                viewerPreferences.put(PdfName.HIDEWINDOWUI, PdfBoolean.PDFTRUE);
            if((i & 0x8000) != 0)
                viewerPreferences.put(PdfName.FITWINDOW, PdfBoolean.PDFTRUE);
            if((i & 0x10000) != 0)
                viewerPreferences.put(PdfName.CENTERWINDOW, PdfBoolean.PDFTRUE);
            if((i & 0x20000) != 0)
                viewerPreferences.put(PdfName.DISPLAYDOCTITLE, PdfBoolean.PDFTRUE);
            if((i & 0x40000) != 0)
                viewerPreferences.put(PdfName.NONFULLSCREENPAGEMODE, PdfName.USENONE);
            else
            if((i & 0x80000) != 0)
                viewerPreferences.put(PdfName.NONFULLSCREENPAGEMODE, PdfName.USEOUTLINES);
            else
            if((i & 0x100000) != 0)
                viewerPreferences.put(PdfName.NONFULLSCREENPAGEMODE, PdfName.USETHUMBS);
            else
            if((i & 0x200000) != 0)
                viewerPreferences.put(PdfName.NONFULLSCREENPAGEMODE, PdfName.USEOC);
            if((i & 0x400000) != 0)
                viewerPreferences.put(PdfName.DIRECTION, PdfName.L2R);
            else
            if((i & 0x800000) != 0)
                viewerPreferences.put(PdfName.DIRECTION, PdfName.R2L);
            if((i & 0x1000000) != 0)
                viewerPreferences.put(PdfName.PRINTSCALING, PdfName.NONE);
        }
    }

    private int getIndex(PdfName pdfname)
    {
        for(int i = 0; i < VIEWER_PREFERENCES.length; i++)
            if(VIEWER_PREFERENCES[i].equals(pdfname))
                return i;

        return -1;
    }

    private boolean isPossibleValue(PdfName pdfname, PdfName apdfname[])
    {
        for(int i = 0; i < apdfname.length; i++)
            if(apdfname[i].equals(pdfname))
                return true;

        return false;
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        switch(getIndex(pdfname))
        {
        default:
            break;

        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 14: // '\016'
            if(pdfobject instanceof PdfBoolean)
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 6: // '\006'
            if((pdfobject instanceof PdfName) && isPossibleValue((PdfName)pdfobject, NONFULLSCREENPAGEMODE_PREFERENCES))
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 7: // '\007'
            if((pdfobject instanceof PdfName) && isPossibleValue((PdfName)pdfobject, DIRECTION_PREFERENCES))
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
            if((pdfobject instanceof PdfName) && isPossibleValue((PdfName)pdfobject, PAGE_BOUNDARIES))
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 12: // '\f'
            if((pdfobject instanceof PdfName) && isPossibleValue((PdfName)pdfobject, PRINTSCALING_PREFERENCES))
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 13: // '\r'
            if((pdfobject instanceof PdfName) && isPossibleValue((PdfName)pdfobject, DUPLEX_PREFERENCES))
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 15: // '\017'
            if(pdfobject instanceof PdfArray)
                viewerPreferences.put(pdfname, pdfobject);
            break;

        case 16: // '\020'
            if(pdfobject instanceof PdfNumber)
                viewerPreferences.put(pdfname, pdfobject);
            break;
        }
    }

    public void addToCatalog(PdfDictionary pdfdictionary)
    {
        pdfdictionary.remove(PdfName.PAGELAYOUT);
        if((pageLayoutAndMode & 1) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.SINGLEPAGE);
        else
        if((pageLayoutAndMode & 2) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.ONECOLUMN);
        else
        if((pageLayoutAndMode & 4) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.TWOCOLUMNLEFT);
        else
        if((pageLayoutAndMode & 8) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.TWOCOLUMNRIGHT);
        else
        if((pageLayoutAndMode & 0x10) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.TWOPAGELEFT);
        else
        if((pageLayoutAndMode & 0x20) != 0)
            pdfdictionary.put(PdfName.PAGELAYOUT, PdfName.TWOPAGERIGHT);
        pdfdictionary.remove(PdfName.PAGEMODE);
        if((pageLayoutAndMode & 0x40) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.USENONE);
        else
        if((pageLayoutAndMode & 0x80) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.USEOUTLINES);
        else
        if((pageLayoutAndMode & 0x100) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.USETHUMBS);
        else
        if((pageLayoutAndMode & 0x200) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.FULLSCREEN);
        else
        if((pageLayoutAndMode & 0x400) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.USEOC);
        else
        if((pageLayoutAndMode & 0x800) != 0)
            pdfdictionary.put(PdfName.PAGEMODE, PdfName.USEATTACHMENTS);
        pdfdictionary.remove(PdfName.VIEWERPREFERENCES);
        if(viewerPreferences.size() > 0)
            pdfdictionary.put(PdfName.VIEWERPREFERENCES, viewerPreferences);
    }

    public static PdfViewerPreferencesImp getViewerPreferences(PdfDictionary pdfdictionary)
    {
        PdfViewerPreferencesImp pdfviewerpreferencesimp = new PdfViewerPreferencesImp();
        int i = 0;
        Object obj = null;
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.PAGELAYOUT));
        if(pdfobject != null && pdfobject.isName())
        {
            PdfName pdfname = (PdfName)pdfobject;
            if(pdfname.equals(PdfName.SINGLEPAGE))
                i |= 1;
            else
            if(pdfname.equals(PdfName.ONECOLUMN))
                i |= 2;
            else
            if(pdfname.equals(PdfName.TWOCOLUMNLEFT))
                i |= 4;
            else
            if(pdfname.equals(PdfName.TWOCOLUMNRIGHT))
                i |= 8;
            else
            if(pdfname.equals(PdfName.TWOPAGELEFT))
                i |= 0x10;
            else
            if(pdfname.equals(PdfName.TWOPAGERIGHT))
                i |= 0x20;
        }
        pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.PAGEMODE));
        if(pdfobject != null && pdfobject.isName())
        {
            PdfName pdfname1 = (PdfName)pdfobject;
            if(pdfname1.equals(PdfName.USENONE))
                i |= 0x40;
            else
            if(pdfname1.equals(PdfName.USEOUTLINES))
                i |= 0x80;
            else
            if(pdfname1.equals(PdfName.USETHUMBS))
                i |= 0x100;
            else
            if(pdfname1.equals(PdfName.USEOC))
                i |= 0x400;
            else
            if(pdfname1.equals(PdfName.USEATTACHMENTS))
                i |= 0x800;
        }
        pdfviewerpreferencesimp.setViewerPreferences(i);
        pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.VIEWERPREFERENCES));
        if(pdfobject != null && pdfobject.isDictionary())
        {
            PdfDictionary pdfdictionary1 = (PdfDictionary)pdfobject;
            for(int j = 0; j < VIEWER_PREFERENCES.length; j++)
            {
                PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(pdfdictionary1.get(VIEWER_PREFERENCES[j]));
                pdfviewerpreferencesimp.addViewerPreference(VIEWER_PREFERENCES[j], pdfobject1);
            }

        }
        return pdfviewerpreferencesimp;
    }

    public static final PdfName VIEWER_PREFERENCES[];
    public static final PdfName NONFULLSCREENPAGEMODE_PREFERENCES[];
    public static final PdfName DIRECTION_PREFERENCES[];
    public static final PdfName PAGE_BOUNDARIES[];
    public static final PdfName PRINTSCALING_PREFERENCES[];
    public static final PdfName DUPLEX_PREFERENCES[];
    private int pageLayoutAndMode;
    private PdfDictionary viewerPreferences;
    private static final int viewerPreferencesMask = 0xfff000;

    static 
    {
        VIEWER_PREFERENCES = (new PdfName[] {
            PdfName.HIDETOOLBAR, PdfName.HIDEMENUBAR, PdfName.HIDEWINDOWUI, PdfName.FITWINDOW, PdfName.CENTERWINDOW, PdfName.DISPLAYDOCTITLE, PdfName.NONFULLSCREENPAGEMODE, PdfName.DIRECTION, PdfName.VIEWAREA, PdfName.VIEWCLIP, 
            PdfName.PRINTAREA, PdfName.PRINTCLIP, PdfName.PRINTSCALING, PdfName.DUPLEX, PdfName.PICKTRAYBYPDFSIZE, PdfName.PRINTPAGERANGE, PdfName.NUMCOPIES
        });
        NONFULLSCREENPAGEMODE_PREFERENCES = (new PdfName[] {
            PdfName.USENONE, PdfName.USEOUTLINES, PdfName.USETHUMBS, PdfName.USEOC
        });
        DIRECTION_PREFERENCES = (new PdfName[] {
            PdfName.L2R, PdfName.R2L
        });
        PAGE_BOUNDARIES = (new PdfName[] {
            PdfName.MEDIABOX, PdfName.CROPBOX, PdfName.BLEEDBOX, PdfName.TRIMBOX, PdfName.ARTBOX
        });
        PRINTSCALING_PREFERENCES = (new PdfName[] {
            PdfName.APPDEFAULT, PdfName.NONE
        });
        DUPLEX_PREFERENCES = (new PdfName[] {
            PdfName.SIMPLEX, PdfName.DUPLEXFLIPSHORTEDGE, PdfName.DUPLEXFLIPLONGEDGE
        });
    }
}

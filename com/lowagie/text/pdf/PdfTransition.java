// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfNumber, PdfName

public class PdfTransition
{

    public PdfTransition()
    {
        this(6);
    }

    public PdfTransition(int i)
    {
        this(i, 1);
    }

    public PdfTransition(int i, int j)
    {
        duration = j;
        type = i;
    }

    public int getDuration()
    {
        return duration;
    }

    public int getType()
    {
        return type;
    }

    public PdfDictionary getTransitionDictionary()
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.TRANS);
        switch(type)
        {
        case 1: // '\001'
            pdfdictionary.put(PdfName.S, PdfName.SPLIT);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.V);
            pdfdictionary.put(PdfName.M, PdfName.O);
            break;

        case 2: // '\002'
            pdfdictionary.put(PdfName.S, PdfName.SPLIT);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.H);
            pdfdictionary.put(PdfName.M, PdfName.O);
            break;

        case 3: // '\003'
            pdfdictionary.put(PdfName.S, PdfName.SPLIT);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.V);
            pdfdictionary.put(PdfName.M, PdfName.I);
            break;

        case 4: // '\004'
            pdfdictionary.put(PdfName.S, PdfName.SPLIT);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.H);
            pdfdictionary.put(PdfName.M, PdfName.I);
            break;

        case 5: // '\005'
            pdfdictionary.put(PdfName.S, PdfName.BLINDS);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.V);
            break;

        case 6: // '\006'
            pdfdictionary.put(PdfName.S, PdfName.BLINDS);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DM, PdfName.H);
            break;

        case 7: // '\007'
            pdfdictionary.put(PdfName.S, PdfName.BOX);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.M, PdfName.I);
            break;

        case 8: // '\b'
            pdfdictionary.put(PdfName.S, PdfName.BOX);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.M, PdfName.O);
            break;

        case 9: // '\t'
            pdfdictionary.put(PdfName.S, PdfName.WIPE);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(0));
            break;

        case 10: // '\n'
            pdfdictionary.put(PdfName.S, PdfName.WIPE);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(180));
            break;

        case 11: // '\013'
            pdfdictionary.put(PdfName.S, PdfName.WIPE);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(90));
            break;

        case 12: // '\f'
            pdfdictionary.put(PdfName.S, PdfName.WIPE);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(270));
            break;

        case 13: // '\r'
            pdfdictionary.put(PdfName.S, PdfName.DISSOLVE);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            break;

        case 14: // '\016'
            pdfdictionary.put(PdfName.S, PdfName.GLITTER);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(0));
            break;

        case 15: // '\017'
            pdfdictionary.put(PdfName.S, PdfName.GLITTER);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(270));
            break;

        case 16: // '\020'
            pdfdictionary.put(PdfName.S, PdfName.GLITTER);
            pdfdictionary.put(PdfName.D, new PdfNumber(duration));
            pdfdictionary.put(PdfName.DI, new PdfNumber(315));
            break;
        }
        return pdfdictionary;
    }

    public static final int SPLITVOUT = 1;
    public static final int SPLITHOUT = 2;
    public static final int SPLITVIN = 3;
    public static final int SPLITHIN = 4;
    public static final int BLINDV = 5;
    public static final int BLINDH = 6;
    public static final int INBOX = 7;
    public static final int OUTBOX = 8;
    public static final int LRWIPE = 9;
    public static final int RLWIPE = 10;
    public static final int BTWIPE = 11;
    public static final int TBWIPE = 12;
    public static final int DISSOLVE = 13;
    public static final int LRGLITTER = 14;
    public static final int TBGLITTER = 15;
    public static final int DGLITTER = 16;
    protected int duration;
    protected int type;
}

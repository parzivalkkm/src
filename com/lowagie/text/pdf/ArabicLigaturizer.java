// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            BidiOrder

public class ArabicLigaturizer
{
    static class charstruct
    {

        char basechar;
        char mark1;
        char vowel;
        int lignum;
        int numshapes;

        charstruct()
        {
            numshapes = 1;
        }
    }


    public ArabicLigaturizer()
    {
    }

    static boolean isVowel(char c)
    {
        return c >= '\u064B' && c <= '\u0655' || c == '\u0670';
    }

    static char charshape(char c, int i)
    {
        if(c >= '\u0621' && c <= '\u06D3')
        {
            int j = 0;
            for(int k = chartable.length - 1; j <= k;)
            {
                int l = (j + k) / 2;
                if(c == chartable[l][0])
                    return chartable[l][i + 1];
                if(c < chartable[l][0])
                    k = l - 1;
                else
                    j = l + 1;
            }

        } else
        if(c >= '\uFEF5' && c <= '\uFEFB')
            return (char)(c + i);
        return c;
    }

    static int shapecount(char c)
    {
        if(c >= '\u0621' && c <= '\u06D3' && !isVowel(c))
        {
            int i = 0;
            for(int j = chartable.length - 1; i <= j;)
            {
                int k = (i + j) / 2;
                if(c == chartable[k][0])
                    return chartable[k].length - 1;
                if(c < chartable[k][0])
                    j = k - 1;
                else
                    i = k + 1;
            }

        } else
        if(c == '\u200D')
            return 4;
        return 1;
    }

    static int ligature(char c, charstruct charstruct1)
    {
        byte byte0 = 0;
        if(charstruct1.basechar == 0)
            return 0;
        if(isVowel(c))
        {
            byte0 = 1;
            if(charstruct1.vowel != 0 && c != '\u0651')
                byte0 = 2;
            switch(c)
            {
            case 1617: 
                if(charstruct1.mark1 == 0)
                    charstruct1.mark1 = '\u0651';
                else
                    return 0;
                break;

            case 1621: 
                switch(charstruct1.basechar)
                {
                case 1575: 
                    charstruct1.basechar = '\u0625';
                    byte0 = 2;
                    break;

                case 65275: 
                    charstruct1.basechar = '\uFEF9';
                    byte0 = 2;
                    break;

                default:
                    charstruct1.mark1 = '\u0655';
                    break;
                }
                break;

            case 1620: 
                switch(charstruct1.basechar)
                {
                case 1575: 
                    charstruct1.basechar = '\u0623';
                    byte0 = 2;
                    break;

                case 65275: 
                    charstruct1.basechar = '\uFEF7';
                    byte0 = 2;
                    break;

                case 1608: 
                    charstruct1.basechar = '\u0624';
                    byte0 = 2;
                    break;

                case 1609: 
                case 1610: 
                case 1740: 
                    charstruct1.basechar = '\u0626';
                    byte0 = 2;
                    break;

                default:
                    charstruct1.mark1 = '\u0654';
                    break;
                }
                break;

            case 1619: 
                switch(charstruct1.basechar)
                {
                case 1575: 
                    charstruct1.basechar = '\u0622';
                    byte0 = 2;
                    break;
                }
                break;

            case 1618: 
            default:
                charstruct1.vowel = c;
                break;
            }
            if(byte0 == 1)
                charstruct1.lignum++;
            return byte0;
        }
        if(charstruct1.vowel != 0)
            return 0;
        switch(charstruct1.basechar)
        {
        case 1604: 
            switch(c)
            {
            case 1575: 
                charstruct1.basechar = '\uFEFB';
                charstruct1.numshapes = 2;
                byte0 = 3;
                break;

            case 1571: 
                charstruct1.basechar = '\uFEF7';
                charstruct1.numshapes = 2;
                byte0 = 3;
                break;

            case 1573: 
                charstruct1.basechar = '\uFEF9';
                charstruct1.numshapes = 2;
                byte0 = 3;
                break;

            case 1570: 
                charstruct1.basechar = '\uFEF5';
                charstruct1.numshapes = 2;
                byte0 = 3;
                break;
            }
            break;

        case 0: // '\0'
            charstruct1.basechar = c;
            charstruct1.numshapes = shapecount(c);
            byte0 = 1;
            break;
        }
        return byte0;
    }

    static void copycstostring(StringBuffer stringbuffer, charstruct charstruct1, int i)
    {
        if(charstruct1.basechar == 0)
            return;
        stringbuffer.append(charstruct1.basechar);
        charstruct1.lignum--;
        if(charstruct1.mark1 != 0)
            if((i & 1) == 0)
            {
                stringbuffer.append(charstruct1.mark1);
                charstruct1.lignum--;
            } else
            {
                charstruct1.lignum--;
            }
        if(charstruct1.vowel != 0)
            if((i & 1) == 0)
            {
                stringbuffer.append(charstruct1.vowel);
                charstruct1.lignum--;
            } else
            {
                charstruct1.lignum--;
            }
    }

    static void doublelig(StringBuffer stringbuffer, int i)
    {
        int j;
        int k = j = stringbuffer.length();
        int l = 0;
        for(int i1 = 1; i1 < k;)
        {
            int j1 = 0;
            if((i & 4) != 0)
                switch(stringbuffer.charAt(l))
                {
                default:
                    break;

                case 1617: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 1616: 
                        j1 = 64610;
                        break;

                    case 1614: 
                        j1 = 64608;
                        break;

                    case 1615: 
                        j1 = 64609;
                        break;

                    case 1612: 
                        j1 = 64606;
                        break;

                    case 1613: 
                        j1 = 64607;
                        break;
                    }
                    break;

                case 1616: 
                    if(stringbuffer.charAt(i1) == '\u0651')
                        j1 = 64610;
                    break;

                case 1614: 
                    if(stringbuffer.charAt(i1) == '\u0651')
                        j1 = 64608;
                    break;

                case 1615: 
                    if(stringbuffer.charAt(i1) == '\u0651')
                        j1 = 64609;
                    break;
                }
            if((i & 8) != 0)
                switch(stringbuffer.charAt(l))
                {
                default:
                    break;

                case 65247: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65182: 
                        j1 = 64575;
                        break;

                    case 65184: 
                        j1 = 64713;
                        break;

                    case 65186: 
                        j1 = 64576;
                        break;

                    case 65188: 
                        j1 = 64714;
                        break;

                    case 65190: 
                        j1 = 64577;
                        break;

                    case 65192: 
                        j1 = 64715;
                        break;

                    case 65250: 
                        j1 = 64578;
                        break;

                    case 65252: 
                        j1 = 64716;
                        break;
                    }
                    break;

                case 65175: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65184: 
                        j1 = 64673;
                        break;

                    case 65188: 
                        j1 = 64674;
                        break;

                    case 65192: 
                        j1 = 64675;
                        break;
                    }
                    break;

                case 65169: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65184: 
                        j1 = 64668;
                        break;

                    case 65188: 
                        j1 = 64669;
                        break;

                    case 65192: 
                        j1 = 64670;
                        break;
                    }
                    break;

                case 65255: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65184: 
                        j1 = 64722;
                        break;

                    case 65188: 
                        j1 = 64723;
                        break;

                    case 65192: 
                        j1 = 64724;
                        break;
                    }
                    break;

                case 65256: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65198: 
                        j1 = 64650;
                        break;

                    case 65200: 
                        j1 = 64651;
                        break;
                    }
                    break;

                case 65251: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65184: 
                        j1 = 64718;
                        break;

                    case 65188: 
                        j1 = 64719;
                        break;

                    case 65192: 
                        j1 = 64720;
                        break;

                    case 65252: 
                        j1 = 64721;
                        break;
                    }
                    break;

                case 65235: 
                    switch(stringbuffer.charAt(i1))
                    {
                    case 65266: 
                        j1 = 64562;
                        break;
                    }
                    break;
                }
            if(j1 != 0)
            {
                stringbuffer.setCharAt(l, j1);
                j--;
                i1++;
            } else
            {
                l++;
                stringbuffer.setCharAt(l, stringbuffer.charAt(i1));
                i1++;
            }
        }

        stringbuffer.setLength(j);
    }

    static boolean connects_to_left(charstruct charstruct1)
    {
        return charstruct1.numshapes > 2;
    }

    static void shape(char ac[], StringBuffer stringbuffer, int i)
    {
        int i1 = 0;
        charstruct charstruct1 = new charstruct();
        charstruct charstruct2 = new charstruct();
        while(i1 < ac.length) 
        {
            char c = ac[i1++];
            int j = ligature(c, charstruct2);
            if(j == 0)
            {
                int j1 = shapecount(c);
                int k;
                if(j1 == 1)
                    k = 0;
                else
                    k = 2;
                if(connects_to_left(charstruct1))
                    k++;
                k %= charstruct2.numshapes;
                charstruct2.basechar = charshape(charstruct2.basechar, k);
                copycstostring(stringbuffer, charstruct1, i);
                charstruct1 = charstruct2;
                charstruct2 = new charstruct();
                charstruct2.basechar = c;
                charstruct2.numshapes = j1;
                charstruct2.lignum++;
            } else
            if(j != 1);
        }
        int l;
        if(connects_to_left(charstruct1))
            l = 1;
        else
            l = 0;
        l %= charstruct2.numshapes;
        charstruct2.basechar = charshape(charstruct2.basechar, l);
        copycstostring(stringbuffer, charstruct1, i);
        copycstostring(stringbuffer, charstruct2, i);
    }

    static int arabic_shape(char ac[], int i, int j, char ac1[], int k, int l, int i1)
    {
        char ac2[] = new char[j];
        for(int j1 = (j + i) - 1; j1 >= i; j1--)
            ac2[j1 - i] = ac[j1];

        StringBuffer stringbuffer = new StringBuffer(j);
        shape(ac2, stringbuffer, i1);
        if((i1 & 0xc) != 0)
            doublelig(stringbuffer, i1);
        System.arraycopy(stringbuffer.toString().toCharArray(), 0, ac1, k, stringbuffer.length());
        return stringbuffer.length();
    }

    static void processNumbers(char ac[], int i, int j, int k)
    {
        int l = i + j;
        if((k & 0xe0) != 0)
        {
            char c = '0';
            switch(k & 0x100)
            {
            case 0: // '\0'
                c = '\u0660';
                break;

            case 256: 
                c = '\u06F0';
                break;
            }
label0:
            switch(k & 0xe0)
            {
            default:
                break;

            case 32: // ' '
                int i1 = c - 48;
                int j1 = i;
                do
                {
                    if(j1 >= l)
                        break label0;
                    char c2 = ac[j1];
                    if(c2 <= '9' && c2 >= '0')
                        ac[j1] += i1;
                    j1++;
                } while(true);

            case 64: // '@'
                char c1 = (char)(c + 9);
                int k1 = 48 - c;
                int l1 = i;
                do
                {
                    if(l1 >= l)
                        break label0;
                    char c3 = ac[l1];
                    if(c3 <= c1 && c3 >= c)
                        ac[l1] += k1;
                    l1++;
                } while(true);

            case 96: // '`'
                shapeToArabicDigitsWithContext(ac, 0, j, c, false);
                break;

            case 128: 
                shapeToArabicDigitsWithContext(ac, 0, j, c, true);
                break;
            }
        }
    }

    static void shapeToArabicDigitsWithContext(char ac[], int i, int j, char c, boolean flag)
    {
        c -= '0';
        int k = i + j;
        for(int l = i; l < k; l++)
        {
            char c1 = ac[l];
            switch(BidiOrder.getDirection(c1))
            {
            case 1: // '\001'
            case 2: // '\002'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            default:
                break;

            case 0: // '\0'
            case 3: // '\003'
                flag = false;
                break;

            case 4: // '\004'
                flag = true;
                break;

            case 8: // '\b'
                if(flag && c1 <= '9')
                    ac[l] = (char)(c1 + c);
                break;
            }
        }

    }

    private static final char ALEF = 1575;
    private static final char ALEFHAMZA = 1571;
    private static final char ALEFHAMZABELOW = 1573;
    private static final char ALEFMADDA = 1570;
    private static final char LAM = 1604;
    private static final char HAMZA = 1569;
    private static final char TATWEEL = 1600;
    private static final char ZWJ = 8205;
    private static final char HAMZAABOVE = 1620;
    private static final char HAMZABELOW = 1621;
    private static final char WAWHAMZA = 1572;
    private static final char YEHHAMZA = 1574;
    private static final char WAW = 1608;
    private static final char ALEFMAKSURA = 1609;
    private static final char YEH = 1610;
    private static final char FARSIYEH = 1740;
    private static final char SHADDA = 1617;
    private static final char KASRA = 1616;
    private static final char FATHA = 1614;
    private static final char DAMMA = 1615;
    private static final char MADDA = 1619;
    private static final char LAM_ALEF = 65275;
    private static final char LAM_ALEFHAMZA = 65271;
    private static final char LAM_ALEFHAMZABELOW = 65273;
    private static final char LAM_ALEFMADDA = 65269;
    private static final char chartable[][] = {
        {
            '\u0621', '\uFE80'
        }, {
            '\u0622', '\uFE81', '\uFE82'
        }, {
            '\u0623', '\uFE83', '\uFE84'
        }, {
            '\u0624', '\uFE85', '\uFE86'
        }, {
            '\u0625', '\uFE87', '\uFE88'
        }, {
            '\u0626', '\uFE89', '\uFE8A', '\uFE8B', '\uFE8C'
        }, {
            '\u0627', '\uFE8D', '\uFE8E'
        }, {
            '\u0628', '\uFE8F', '\uFE90', '\uFE91', '\uFE92'
        }, {
            '\u0629', '\uFE93', '\uFE94'
        }, {
            '\u062A', '\uFE95', '\uFE96', '\uFE97', '\uFE98'
        }, {
            '\u062B', '\uFE99', '\uFE9A', '\uFE9B', '\uFE9C'
        }, {
            '\u062C', '\uFE9D', '\uFE9E', '\uFE9F', '\uFEA0'
        }, {
            '\u062D', '\uFEA1', '\uFEA2', '\uFEA3', '\uFEA4'
        }, {
            '\u062E', '\uFEA5', '\uFEA6', '\uFEA7', '\uFEA8'
        }, {
            '\u062F', '\uFEA9', '\uFEAA'
        }, {
            '\u0630', '\uFEAB', '\uFEAC'
        }, {
            '\u0631', '\uFEAD', '\uFEAE'
        }, {
            '\u0632', '\uFEAF', '\uFEB0'
        }, {
            '\u0633', '\uFEB1', '\uFEB2', '\uFEB3', '\uFEB4'
        }, {
            '\u0634', '\uFEB5', '\uFEB6', '\uFEB7', '\uFEB8'
        }, {
            '\u0635', '\uFEB9', '\uFEBA', '\uFEBB', '\uFEBC'
        }, {
            '\u0636', '\uFEBD', '\uFEBE', '\uFEBF', '\uFEC0'
        }, {
            '\u0637', '\uFEC1', '\uFEC2', '\uFEC3', '\uFEC4'
        }, {
            '\u0638', '\uFEC5', '\uFEC6', '\uFEC7', '\uFEC8'
        }, {
            '\u0639', '\uFEC9', '\uFECA', '\uFECB', '\uFECC'
        }, {
            '\u063A', '\uFECD', '\uFECE', '\uFECF', '\uFED0'
        }, {
            '\u0640', '\u0640', '\u0640', '\u0640', '\u0640'
        }, {
            '\u0641', '\uFED1', '\uFED2', '\uFED3', '\uFED4'
        }, {
            '\u0642', '\uFED5', '\uFED6', '\uFED7', '\uFED8'
        }, {
            '\u0643', '\uFED9', '\uFEDA', '\uFEDB', '\uFEDC'
        }, {
            '\u0644', '\uFEDD', '\uFEDE', '\uFEDF', '\uFEE0'
        }, {
            '\u0645', '\uFEE1', '\uFEE2', '\uFEE3', '\uFEE4'
        }, {
            '\u0646', '\uFEE5', '\uFEE6', '\uFEE7', '\uFEE8'
        }, {
            '\u0647', '\uFEE9', '\uFEEA', '\uFEEB', '\uFEEC'
        }, {
            '\u0648', '\uFEED', '\uFEEE'
        }, {
            '\u0649', '\uFEEF', '\uFEF0', '\uFBE8', '\uFBE9'
        }, {
            '\u064A', '\uFEF1', '\uFEF2', '\uFEF3', '\uFEF4'
        }, {
            '\u0671', '\uFB50', '\uFB51'
        }, {
            '\u0679', '\uFB66', '\uFB67', '\uFB68', '\uFB69'
        }, {
            '\u067A', '\uFB5E', '\uFB5F', '\uFB60', '\uFB61'
        }, {
            '\u067B', '\uFB52', '\uFB53', '\uFB54', '\uFB55'
        }, {
            '\u067E', '\uFB56', '\uFB57', '\uFB58', '\uFB59'
        }, {
            '\u067F', '\uFB62', '\uFB63', '\uFB64', '\uFB65'
        }, {
            '\u0680', '\uFB5A', '\uFB5B', '\uFB5C', '\uFB5D'
        }, {
            '\u0683', '\uFB76', '\uFB77', '\uFB78', '\uFB79'
        }, {
            '\u0684', '\uFB72', '\uFB73', '\uFB74', '\uFB75'
        }, {
            '\u0686', '\uFB7A', '\uFB7B', '\uFB7C', '\uFB7D'
        }, {
            '\u0687', '\uFB7E', '\uFB7F', '\uFB80', '\uFB81'
        }, {
            '\u0688', '\uFB88', '\uFB89'
        }, {
            '\u068C', '\uFB84', '\uFB85'
        }, {
            '\u068D', '\uFB82', '\uFB83'
        }, {
            '\u068E', '\uFB86', '\uFB87'
        }, {
            '\u0691', '\uFB8C', '\uFB8D'
        }, {
            '\u0698', '\uFB8A', '\uFB8B'
        }, {
            '\u06A4', '\uFB6A', '\uFB6B', '\uFB6C', '\uFB6D'
        }, {
            '\u06A6', '\uFB6E', '\uFB6F', '\uFB70', '\uFB71'
        }, {
            '\u06A9', '\uFB8E', '\uFB8F', '\uFB90', '\uFB91'
        }, {
            '\u06AD', '\uFBD3', '\uFBD4', '\uFBD5', '\uFBD6'
        }, {
            '\u06AF', '\uFB92', '\uFB93', '\uFB94', '\uFB95'
        }, {
            '\u06B1', '\uFB9A', '\uFB9B', '\uFB9C', '\uFB9D'
        }, {
            '\u06B3', '\uFB96', '\uFB97', '\uFB98', '\uFB99'
        }, {
            '\u06BA', '\uFB9E', '\uFB9F'
        }, {
            '\u06BB', '\uFBA0', '\uFBA1', '\uFBA2', '\uFBA3'
        }, {
            '\u06BE', '\uFBAA', '\uFBAB', '\uFBAC', '\uFBAD'
        }, {
            '\u06C0', '\uFBA4', '\uFBA5'
        }, {
            '\u06C1', '\uFBA6', '\uFBA7', '\uFBA8', '\uFBA9'
        }, {
            '\u06C5', '\uFBE0', '\uFBE1'
        }, {
            '\u06C6', '\uFBD9', '\uFBDA'
        }, {
            '\u06C7', '\uFBD7', '\uFBD8'
        }, {
            '\u06C8', '\uFBDB', '\uFBDC'
        }, {
            '\u06C9', '\uFBE2', '\uFBE3'
        }, {
            '\u06CB', '\uFBDE', '\uFBDF'
        }, {
            '\u06CC', '\uFBFC', '\uFBFD', '\uFBFE', '\uFBFF'
        }, {
            '\u06D0', '\uFBE4', '\uFBE5', '\uFBE6', '\uFBE7'
        }, {
            '\u06D2', '\uFBAE', '\uFBAF'
        }, {
            '\u06D3', '\uFBB0', '\uFBB1'
        }
    };
    public static final int ar_nothing = 0;
    public static final int ar_novowel = 1;
    public static final int ar_composedtashkeel = 4;
    public static final int ar_lig = 8;
    public static final int DIGITS_EN2AN = 32;
    public static final int DIGITS_AN2EN = 64;
    public static final int DIGITS_EN2AN_INIT_LR = 96;
    public static final int DIGITS_EN2AN_INIT_AL = 128;
    private static final int DIGITS_RESERVED = 160;
    public static final int DIGITS_MASK = 224;
    public static final int DIGIT_TYPE_AN = 0;
    public static final int DIGIT_TYPE_AN_EXTENDED = 256;
    public static final int DIGIT_TYPE_MASK = 256;

}

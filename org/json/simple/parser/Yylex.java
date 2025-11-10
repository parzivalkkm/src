// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;

import java.io.*;

// Referenced classes of package org.json.simple.parser:
//            Yytoken, ParseException

class Yylex
{

    private static int[] zzUnpackAction()
    {
        int ai[] = new int[45];
        int i = 0;
        i = zzUnpackAction("\002\000\002\001\001\002\001\003\001\004\003\001\001\005\001\006\001\007\001\b\001\t\001\n\001\013\001\f\001\r\005\000\001\f\001\016\001\017\001\020\001\021\001\022\001\023\001\024\001\000\001\025\001\000\001\025\004\000\001\026\001\027\002\000\001\030", i, ai);
        return ai;
    }

    private static int zzUnpackAction(String s, int i, int ai[])
    {
        int j = 0;
        int k = i;
        for(int l = s.length(); j < l;)
        {
            int i1 = s.charAt(j++);
            char c = s.charAt(j++);
            do
                ai[k++] = c;
            while(--i1 > 0);
        }

        return k;
    }

    private static int[] zzUnpackRowMap()
    {
        int ai[] = new int[45];
        int i = 0;
        i = zzUnpackRowMap("\000\000\000\033\0006\000Q\000l\000\207\0006\000\242\000\275\000\330\0006\0006\0006\0006\0006\0006\000\363\000\u010E\0006\000\u0129\000\u0144\000\u015F\000\u017A\000\u0195\0006\0006\0006\0006\0006\0006\0006\0006\000\u01B0\000\u01CB\000\u01E6\000\u01E6\000\u0201\000\u021C\000\u0237\000\u0252\0006\0006\000\u026D\000\u0288\0006", i, ai);
        return ai;
    }

    private static int zzUnpackRowMap(String s, int i, int ai[])
    {
        int j = 0;
        int k = i;
        for(int l = s.length(); j < l;)
        {
            int i1 = s.charAt(j++) << 16;
            ai[k++] = i1 | s.charAt(j++);
        }

        return k;
    }

    private static int[] zzUnpackAttribute()
    {
        int ai[] = new int[45];
        int i = 0;
        i = zzUnpackAttribute("\002\000\001\t\003\001\001\t\003\001\006\t\002\001\001\t\005\000\b\t\001\000\001\001\001\000\001\001\004\000\002\t\002\000\001\t", i, ai);
        return ai;
    }

    private static int zzUnpackAttribute(String s, int i, int ai[])
    {
        int j = 0;
        int k = i;
        for(int l = s.length(); j < l;)
        {
            int i1 = s.charAt(j++);
            char c = s.charAt(j++);
            do
                ai[k++] = c;
            while(--i1 > 0);
        }

        return k;
    }

    int getPosition()
    {
        return yychar;
    }

    Yylex(Reader reader)
    {
        zzLexicalState = 0;
        zzBuffer = new char[16384];
        zzAtBOL = true;
        sb = new StringBuffer();
        zzReader = reader;
    }

    Yylex(InputStream inputstream)
    {
        this(((Reader) (new InputStreamReader(inputstream))));
    }

    private static char[] zzUnpackCMap(String s)
    {
        char ac[] = new char[0x10000];
        int i = 0;
        int j = 0;
        while(i < 90) 
        {
            int k = s.charAt(i++);
            char c = s.charAt(i++);
            do
                ac[j++] = c;
            while(--k > 0);
        }
        return ac;
    }

    private boolean zzRefill()
        throws IOException
    {
        if(zzStartRead > 0)
        {
            System.arraycopy(zzBuffer, zzStartRead, zzBuffer, 0, zzEndRead - zzStartRead);
            zzEndRead -= zzStartRead;
            zzCurrentPos -= zzStartRead;
            zzMarkedPos -= zzStartRead;
            zzStartRead = 0;
        }
        if(zzCurrentPos >= zzBuffer.length)
        {
            char ac[] = new char[zzCurrentPos * 2];
            System.arraycopy(zzBuffer, 0, ac, 0, zzBuffer.length);
            zzBuffer = ac;
        }
        int i = zzReader.read(zzBuffer, zzEndRead, zzBuffer.length - zzEndRead);
        if(i > 0)
        {
            zzEndRead += i;
            return false;
        }
        if(i == 0)
        {
            int j = zzReader.read();
            if(j == -1)
            {
                return true;
            } else
            {
                zzBuffer[zzEndRead++] = (char)j;
                return false;
            }
        } else
        {
            return true;
        }
    }

    public final void yyclose()
        throws IOException
    {
        zzAtEOF = true;
        zzEndRead = zzStartRead;
        if(zzReader != null)
            zzReader.close();
    }

    public final void yyreset(Reader reader)
    {
        zzReader = reader;
        zzAtBOL = true;
        zzAtEOF = false;
        zzEndRead = zzStartRead = 0;
        zzCurrentPos = zzMarkedPos = 0;
        yyline = yychar = yycolumn = 0;
        zzLexicalState = 0;
    }

    public final int yystate()
    {
        return zzLexicalState;
    }

    public final void yybegin(int i)
    {
        zzLexicalState = i;
    }

    public final String yytext()
    {
        return new String(zzBuffer, zzStartRead, zzMarkedPos - zzStartRead);
    }

    public final char yycharat(int i)
    {
        return zzBuffer[zzStartRead + i];
    }

    public final int yylength()
    {
        return zzMarkedPos - zzStartRead;
    }

    private void zzScanError(int i)
    {
        String s;
        try
        {
            s = ZZ_ERROR_MSG[i];
        }
        catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
        {
            s = ZZ_ERROR_MSG[0];
        }
        throw new Error(s);
    }

    public void yypushback(int i)
    {
        if(i > yylength())
            zzScanError(2);
        zzMarkedPos -= i;
    }

    public Yytoken yylex()
        throws IOException, ParseException
    {
        int l = zzEndRead;
        char ac[] = zzBuffer;
        char ac1[] = ZZ_CMAP;
        int ai[] = ZZ_TRANS;
        int ai1[] = ZZ_ROWMAP;
        int ai2[] = ZZ_ATTRIBUTE;
        do
        {
            int k = zzMarkedPos;
            yychar += k - zzStartRead;
            int i = -1;
            int j = zzCurrentPos = zzStartRead = k;
            zzState = ZZ_LEXSTATE[zzLexicalState];
            char c;
            int k1;
label0:
            do
            {
                do
                {
                    if(j < l)
                    {
                        c = ac[j++];
                    } else
                    {
                        if(zzAtEOF)
                        {
                            c = '\uFFFF';
                            break label0;
                        }
                        zzCurrentPos = j;
                        zzMarkedPos = k;
                        boolean flag = zzRefill();
                        j = zzCurrentPos;
                        k = zzMarkedPos;
                        ac = zzBuffer;
                        l = zzEndRead;
                        if(flag)
                        {
                            c = '\uFFFF';
                            break label0;
                        }
                        c = ac[j++];
                    }
                    int i1 = ai[ai1[zzState] + ac1[c]];
                    if(i1 == -1)
                        break label0;
                    zzState = i1;
                    k1 = ai2[zzState];
                } while((k1 & 1) != 1);
                i = zzState;
                k = j;
            } while((k1 & 8) != 8);
            zzMarkedPos = k;
            switch(i >= 0 ? ZZ_ACTION[i] : i)
            {
            case 11: // '\013'
                sb.append(yytext());
                break;

            case 4: // '\004'
                sb.delete(0, sb.length());
                yybegin(2);
                break;

            case 16: // '\020'
                sb.append('\b');
                break;

            case 6: // '\006'
                return new Yytoken(2, null);

            case 23: // '\027'
                Boolean boolean1 = Boolean.valueOf(yytext());
                return new Yytoken(0, boolean1);

            case 22: // '\026'
                return new Yytoken(0, null);

            case 13: // '\r'
                yybegin(0);
                return new Yytoken(0, sb.toString());

            case 12: // '\f'
                sb.append('\\');
                break;

            case 21: // '\025'
                Double double1 = Double.valueOf(yytext());
                return new Yytoken(0, double1);

            case 1: // '\001'
                throw new ParseException(yychar, 0, new Character(yycharat(0)));

            case 8: // '\b'
                return new Yytoken(4, null);

            case 19: // '\023'
                sb.append('\r');
                break;

            case 15: // '\017'
                sb.append('/');
                break;

            case 10: // '\n'
                return new Yytoken(6, null);

            case 14: // '\016'
                sb.append('"');
                break;

            case 5: // '\005'
                return new Yytoken(1, null);

            case 17: // '\021'
                sb.append('\f');
                break;

            case 24: // '\030'
                try
                {
                    int j1 = Integer.parseInt(yytext().substring(2), 16);
                    sb.append((char)j1);
                }
                catch(Exception exception)
                {
                    throw new ParseException(yychar, 2, exception);
                }
                break;

            case 20: // '\024'
                sb.append('\t');
                break;

            case 7: // '\007'
                return new Yytoken(3, null);

            case 2: // '\002'
                Long long1 = Long.valueOf(yytext());
                return new Yytoken(0, long1);

            case 18: // '\022'
                sb.append('\n');
                break;

            case 9: // '\t'
                return new Yytoken(5, null);

            default:
                if(c == '\uFFFF' && zzStartRead == zzCurrentPos)
                {
                    zzAtEOF = true;
                    return null;
                }
                zzScanError(1);
                break;

            case 3: // '\003'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
                break;
            }
        } while(true);
    }

    public static final int YYEOF = -1;
    private static final int ZZ_BUFFERSIZE = 16384;
    public static final int YYINITIAL = 0;
    public static final int STRING_BEGIN = 2;
    private static final int ZZ_LEXSTATE[] = {
        0, 0, 1, 1
    };
    private static final String ZZ_CMAP_PACKED = "\t\000\001\007\001\007\002\000\001\007\022\000\001\007\001\000\001\t\b\000\001\006\001\031\001\002\001\004\001\n\n\003\001\032\006\000\004\001\001\005\001\001\024\000\001\027\001\b\001\030\003\000\001\022\001\013\002\001\001\021\001\f\005\000\001\023\001\000\001\r\003\000\001\016\001\024\001\017\001\020\005\000\001\025\001\000\001\026\uFF82\0";
    private static final char ZZ_CMAP[] = zzUnpackCMap("\t\000\001\007\001\007\002\000\001\007\022\000\001\007\001\000\001\t\b\000\001\006\001\031\001\002\001\004\001\n\n\003\001\032\006\000\004\001\001\005\001\001\024\000\001\027\001\b\001\030\003\000\001\022\001\013\002\001\001\021\001\f\005\000\001\023\001\000\001\r\003\000\001\016\001\024\001\017\001\020\005\000\001\025\001\000\001\026\uFF82\0");
    private static final int ZZ_ACTION[] = zzUnpackAction();
    private static final String ZZ_ACTION_PACKED_0 = "\002\000\002\001\001\002\001\003\001\004\003\001\001\005\001\006\001\007\001\b\001\t\001\n\001\013\001\f\001\r\005\000\001\f\001\016\001\017\001\020\001\021\001\022\001\023\001\024\001\000\001\025\001\000\001\025\004\000\001\026\001\027\002\000\001\030";
    private static final int ZZ_ROWMAP[] = zzUnpackRowMap();
    private static final String ZZ_ROWMAP_PACKED_0 = "\000\000\000\033\0006\000Q\000l\000\207\0006\000\242\000\275\000\330\0006\0006\0006\0006\0006\0006\000\363\000\u010E\0006\000\u0129\000\u0144\000\u015F\000\u017A\000\u0195\0006\0006\0006\0006\0006\0006\0006\0006\000\u01B0\000\u01CB\000\u01E6\000\u01E6\000\u0201\000\u021C\000\u0237\000\u0252\0006\0006\000\u026D\000\u0288\0006";
    private static final int ZZ_TRANS[] = {
        2, 2, 3, 4, 2, 2, 2, 5, 2, 6, 
        2, 2, 7, 8, 2, 9, 2, 2, 2, 2, 
        2, 10, 11, 12, 13, 14, 15, 16, 16, 16, 
        16, 16, 16, 16, 16, 17, 18, 16, 16, 16, 
        16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 
        16, 16, 16, 16, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, 4, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, 4, 19, 20, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        21, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, 22, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        23, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, 16, 16, 16, 16, 16, 16, 16, 
        16, -1, -1, 16, 16, 16, 16, 16, 16, 16, 
        16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 
        -1, -1, -1, -1, -1, -1, -1, -1, 24, 25, 
        26, 27, 28, 29, 30, 31, 32, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        33, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, 34, 35, -1, -1, 
        34, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        36, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, 37, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, 38, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, 39, -1, 39, -1, 39, -1, -1, 
        -1, -1, -1, 39, 39, -1, -1, -1, -1, 39, 
        39, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, 33, -1, 20, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, 20, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, 35, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, 38, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, 40, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, 41, -1, -1, -1, -1, -1, 
        -1, -1, -1, -1, -1, 42, -1, 42, -1, 42, 
        -1, -1, -1, -1, -1, 42, 42, -1, -1, -1, 
        -1, 42, 42, -1, -1, -1, -1, -1, -1, -1, 
        -1, -1, 43, -1, 43, -1, 43, -1, -1, -1, 
        -1, -1, 43, 43, -1, -1, -1, -1, 43, 43, 
        -1, -1, -1, -1, -1, -1, -1, -1, -1, 44, 
        -1, 44, -1, 44, -1, -1, -1, -1, -1, 44, 
        44, -1, -1, -1, -1, 44, 44, -1, -1, -1, 
        -1, -1, -1, -1, -1
    };
    private static final int ZZ_UNKNOWN_ERROR = 0;
    private static final int ZZ_NO_MATCH = 1;
    private static final int ZZ_PUSHBACK_2BIG = 2;
    private static final String ZZ_ERROR_MSG[] = {
        "Unkown internal scanner error", "Error: could not match input", "Error: pushback value was too large"
    };
    private static final int ZZ_ATTRIBUTE[] = zzUnpackAttribute();
    private static final String ZZ_ATTRIBUTE_PACKED_0 = "\002\000\001\t\003\001\001\t\003\001\006\t\002\001\001\t\005\000\b\t\001\000\001\001\001\000\001\001\004\000\002\t\002\000\001\t";
    private Reader zzReader;
    private int zzState;
    private int zzLexicalState;
    private char zzBuffer[];
    private int zzMarkedPos;
    private int zzCurrentPos;
    private int zzStartRead;
    private int zzEndRead;
    private int yyline;
    private int yychar;
    private int yycolumn;
    private boolean zzAtBOL;
    private boolean zzAtEOF;
    private StringBuffer sb;

}

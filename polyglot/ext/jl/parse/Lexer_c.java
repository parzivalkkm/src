// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexer_c.java

package polyglot.ext.jl.parse;

import java.io.*;
import java.math.BigInteger;
import java.util.HashMap;
import polyglot.lex.*;
import polyglot.util.ErrorQueue;
import polyglot.util.Position;

public class Lexer_c
    implements Lexer
{

    public Lexer_c(InputStream in, String file, ErrorQueue eq)
    {
        this(((Reader) (new BufferedReader(new InputStreamReader(in)))), file, eq);
    }

    public Lexer_c(Reader reader, String file, ErrorQueue eq)
    {
        this(((Reader) (new EscapedUnicodeReader(reader))));
        this.file = file;
        this.eq = eq;
        keywords = new HashMap();
        init_keywords();
    }

    protected void init_keywords()
    {
        keywords.put("abstract", new Integer(29));
        keywords.put("assert", new Integer(105));
        keywords.put("boolean", new Integer(2));
        keywords.put("break", new Integer(51));
        keywords.put("byte", new Integer(3));
        keywords.put("case", new Integer(46));
        keywords.put("catch", new Integer(56));
        keywords.put("char", new Integer(7));
        keywords.put("class", new Integer(35));
        keywords.put("const", new Integer(106));
        keywords.put("continue", new Integer(52));
        keywords.put("default", new Integer(47));
        keywords.put("do", new Integer(48));
        keywords.put("double", new Integer(9));
        keywords.put("else", new Integer(44));
        keywords.put("extends", new Integer(36));
        keywords.put("final", new Integer(30));
        keywords.put("finally", new Integer(57));
        keywords.put("float", new Integer(8));
        keywords.put("for", new Integer(50));
        keywords.put("goto", new Integer(107));
        keywords.put("if", new Integer(43));
        keywords.put("implements", new Integer(37));
        keywords.put("import", new Integer(24));
        keywords.put("instanceof", new Integer(74));
        keywords.put("int", new Integer(5));
        keywords.put("interface", new Integer(42));
        keywords.put("long", new Integer(6));
        keywords.put("native", new Integer(31));
        keywords.put("new", new Integer(58));
        keywords.put("package", new Integer(23));
        keywords.put("private", new Integer(27));
        keywords.put("protected", new Integer(26));
        keywords.put("public", new Integer(25));
        keywords.put("return", new Integer(53));
        keywords.put("short", new Integer(4));
        keywords.put("static", new Integer(28));
        keywords.put("strictfp", new Integer(104));
        keywords.put("super", new Integer(41));
        keywords.put("switch", new Integer(45));
        keywords.put("synchronized", new Integer(32));
        keywords.put("this", new Integer(40));
        keywords.put("throw", new Integer(54));
        keywords.put("throws", new Integer(39));
        keywords.put("transient", new Integer(33));
        keywords.put("try", new Integer(55));
        keywords.put("void", new Integer(38));
        keywords.put("volatile", new Integer(34));
        keywords.put("while", new Integer(49));
    }

    public String file()
    {
        return file;
    }

    private Position pos()
    {
        return new Position(file, yyline + 1, yycolumn, yyline + 1, yycolumn + yytext().length());
    }

    private Position pos(int len)
    {
        return new Position(file, yyline + 1, yycolumn - len - 1, yyline + 1, yycolumn + 1);
    }

    private Token key(int symbol)
    {
        return new Keyword(pos(), yytext(), symbol);
    }

    private Token op(int symbol)
    {
        return new Operator(pos(), yytext(), symbol);
    }

    private Token id()
    {
        return new Identifier(pos(), yytext(), 12);
    }

    private Token int_lit(String s, int radix)
    {
        BigInteger x = new BigInteger(s, radix);
        boolean boundary = radix == 10 && s.equals("2147483648");
        int bits = radix != 10 ? 32 : 31;
        if(x.bitLength() > bits && !boundary)
            eq.enqueue(3, "Integer literal \"" + yytext() + "\" out of range.", pos());
        return new IntegerLiteral(pos(), x.intValue(), boundary ? 95 : 94);
    }

    private Token long_lit(String s, int radix)
    {
        BigInteger x = new BigInteger(s, radix);
        boolean boundary = radix == 10 && s.equals("9223372036854775808");
        int bits = radix != 10 ? 64 : 63;
        if(x.bitLength() > bits && !boundary)
            eq.enqueue(3, "Long literal \"" + yytext() + "\" out of range.", pos());
        return new LongLiteral(pos(), x.longValue(), boundary ? 97 : 96);
    }

    private Token float_lit(String s)
    {
        Float x;
        x = Float.valueOf(s);
        boolean zero = true;
        int i = 0;
        do
        {
            if(i >= s.length())
                break;
            if('1' <= s.charAt(i) && s.charAt(i) <= '9')
            {
                zero = false;
                break;
            }
            if(s.charAt(i) == 'e' || s.charAt(i) == 'E')
                break;
            i++;
        } while(true);
        if(x.isInfinite() || x.isNaN() || x.floatValue() == 0.0F && !zero)
            eq.enqueue(3, "Illegal float literal \"" + yytext() + "\"", pos());
        return new FloatLiteral(pos(), x.floatValue(), 99);
        NumberFormatException e;
        e;
        eq.enqueue(3, "Illegal float literal \"" + yytext() + "\"", pos());
        return new FloatLiteral(pos(), 0.0F, 99);
    }

    private Token double_lit(String s)
    {
        Double x;
        x = Double.valueOf(s);
        boolean zero = true;
        int i = 0;
        do
        {
            if(i >= s.length())
                break;
            if('1' <= s.charAt(i) && s.charAt(i) <= '9')
            {
                zero = false;
                break;
            }
            if(s.charAt(i) == 'e' || s.charAt(i) == 'E')
                break;
            i++;
        } while(true);
        if(x.isInfinite() || x.isNaN() || x.doubleValue() == 0.0D && !zero)
            eq.enqueue(3, "Illegal double literal \"" + yytext() + "\"", pos());
        return new DoubleLiteral(pos(), x.doubleValue(), 98);
        NumberFormatException e;
        e;
        eq.enqueue(3, "Illegal double literal \"" + yytext() + "\"", pos());
        return new DoubleLiteral(pos(), 0.0D, 98);
    }

    private Token char_lit(String s)
    {
        if(s.length() == 1)
        {
            char x = s.charAt(0);
            return new CharacterLiteral(pos(), x, 101);
        } else
        {
            eq.enqueue(3, "Illegal character literal '" + s + "'", pos(s.length()));
            return new CharacterLiteral(pos(), '\0', 101);
        }
    }

    private Token boolean_lit(boolean x)
    {
        return new BooleanLiteral(pos(), x, 100);
    }

    private Token null_lit()
    {
        return new NullLiteral(pos(), 103);
    }

    private Token string_lit()
    {
        return new StringLiteral(pos(sb.length()), sb.toString(), 102);
    }

    private String chop(int i, int j)
    {
        return yytext().substring(i, yylength() - j);
    }

    private String chop(int j)
    {
        return chop(0, j);
    }

    private String chop()
    {
        return chop(0, 1);
    }

    public Lexer_c(Reader in)
    {
        yy_lexical_state = 0;
        yy_buffer = new char[16384];
        yy_atBOL = true;
        sb = new StringBuffer();
        yy_reader = in;
    }

    public Lexer_c(InputStream in)
    {
        this(((Reader) (new InputStreamReader(in))));
    }

    private static int[] yy_unpack()
    {
        int trans[] = new int[2862];
        int offset = 0;
        offset = yy_unpack("\001\006\001\007\001\b\001\007\001\t\001\006\001\n\001\013\002\t\001\013\001\f\001\t\001\r\001\006\001\013\001\016\001\017\001\020\001\021\001\022\003\t\001\023\003\t\001\024\001\025\001\026\001\027\001\030\001\031\001\032\001\033\001\034\001\035\001\036\001\037\001 \001!\001\"\001#\001$\001%\001&\001'\001(\004\t\001)\001*\001+\013)\001,\004)\001-!)\001.\001/\0010\013.\0011\003.\0012\".\021\007\0013$\007\0014\00152\0076\000\001\0077\000\007\t\001\000\001\t\002\000\001\t\004\000\t\t\024\000\004\t\006\000\0016\0017\0018\001\000\0016\0019\001:\002\000\0016\007\000\001:\001;\001\000\001<\026\000\001<\001;\001=\007\000\002\013\002\000\001\013\0019\001:\002\000\001\013\007\000\001:\001;\001\000\001<\026\000\001<\001;\001=\007\000\0029\002\000\0019\004\000\00192\000\001>\027\000\001?\037\000\001@\001A\023\000\001B4\000\001C\023\000\007\t\001\000\001\t\002\000\001\t\004\000\001\t\001D\007\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\005\t\001E\003\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\002\t\001F\006\t\024\000\004\t%\000\001G4\000\001H\001I3\000\001J\001\000\001K2\000\001L4\000\001M\006\000\001N-\000\001O\007\000\001P,\000\001Q\b\000\001R+\000\001S4\000\001T\017\000\001)\002\000\013)\001\000\004)\001\000!)\001\000\001*3\000\001U\001\000\004U\001V\003U\001W\003U\001X\001V\002U\001Y\001Z\001[\001\\\002U\001]\003U\001^\027U\001_\001.\002\000\013.\001\000\003.\001\000\".\001\000\001/3\000\001U\001\000\004U\001V\003U\001W\003U\001`\001V\002U\001a\001b\001c\001d\002U\001e\003U\001f\027U\001g\020\000\0014%\000\00149\000\0016\0017\002\000\0016\0019\001:\002\000\0016\007\000\001:\002\000\001h\026\000\001h\t\000\0027\002\000\0017\0019\001:\002\000\0017\007\000\001:#\000\002i\001\000\002i\001\000\001i\002\000\001i\007\000\003i\030\000\003i\006\000\0029\002\000\0019\001\000\001:\002\000\0019\007\000\001:\001;\031\000\001;\001=\007\000\002j\002\000\001j\002\000\001k\001\000\001j\036\000\001k\n\000\007\t\001\000\001\t\002\000\001\t\004\000\002\t\001l\006\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001m\002\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001n\002\t\024\000\004\t%\000\001o\001p3\000\001q\025\000\001W\003\000\001W\004\000\001W+\000\001r\003\000\001r\004\000\001r+\000\002i\001\000\002i\001\000\001i\002\000\001i\007\000\003i\001s\026\000\001s\003i\006\000\002j\002\000\001j\004\000\001j\b\000\001;\031\000\001;\001=\007\000\002j\002\000\001j\004\000\001j)\000\007\t\001\000\001\t\002\000\001\t\004\000\003\t\001t\005\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\007\t\001u\001\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001v\002\t\024\000\004\t%\000\001w\023\000\007\t\001\000\001\t\002\000\001\t\004\000\003\t\001x\005\t\024\000\004\t", offset, trans);
        return trans;
    }

    private static int yy_unpack(String packed, int offset, int trans[])
    {
        int i = 0;
        int j = offset;
        for(int l = packed.length(); i < l;)
        {
            int count = packed.charAt(i++);
            int value = packed.charAt(i++);
            value--;
            do
                trans[j++] = value;
            while(--count > 0);
        }

        return j;
    }

    private static char[] yy_unpack_cmap(String packed)
    {
        char map[] = new char[0x10000];
        int i = 0;
        int j = 0;
        while(i < 1642) 
        {
            int count = packed.charAt(i++);
            char value = packed.charAt(i++);
            do
                map[j++] = value;
            while(--count > 0);
        }
        return map;
    }

    private boolean yy_refill()
        throws IOException
    {
        if(yy_startRead > 0)
        {
            System.arraycopy(yy_buffer, yy_startRead, yy_buffer, 0, yy_endRead - yy_startRead);
            yy_endRead -= yy_startRead;
            yy_currentPos -= yy_startRead;
            yy_markedPos -= yy_startRead;
            yy_pushbackPos -= yy_startRead;
            yy_startRead = 0;
        }
        if(yy_currentPos >= yy_buffer.length)
        {
            char newBuffer[] = new char[yy_currentPos * 2];
            System.arraycopy(yy_buffer, 0, newBuffer, 0, yy_buffer.length);
            yy_buffer = newBuffer;
        }
        int numRead = yy_reader.read(yy_buffer, yy_endRead, yy_buffer.length - yy_endRead);
        if(numRead < 0)
        {
            return true;
        } else
        {
            yy_endRead += numRead;
            return false;
        }
    }

    public final void yyclose()
        throws IOException
    {
        yy_atEOF = true;
        yy_endRead = yy_startRead;
        if(yy_reader != null)
            yy_reader.close();
    }

    public final void yyreset(Reader reader)
        throws IOException
    {
        yyclose();
        yy_reader = reader;
        yy_atBOL = true;
        yy_atEOF = false;
        yy_endRead = yy_startRead = 0;
        yy_currentPos = yy_markedPos = yy_pushbackPos = 0;
        yyline = yychar = yycolumn = 0;
        yy_lexical_state = 0;
    }

    public final int yystate()
    {
        return yy_lexical_state;
    }

    public final void yybegin(int newState)
    {
        yy_lexical_state = newState;
    }

    public final String yytext()
    {
        return new String(yy_buffer, yy_startRead, yy_markedPos - yy_startRead);
    }

    public final char yycharat(int pos)
    {
        return yy_buffer[yy_startRead + pos];
    }

    public final int yylength()
    {
        return yy_markedPos - yy_startRead;
    }

    private void yy_ScanError(int errorCode)
    {
        String message;
        try
        {
            message = YY_ERROR_MSG[errorCode];
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            message = YY_ERROR_MSG[0];
        }
        throw new Error(message);
    }

    private void yypushback(int number)
    {
        if(number > yylength())
            yy_ScanError(3);
        yy_markedPos -= number;
    }

    public Token nextToken()
        throws IOException
    {
        int yy_endRead_l = yy_endRead;
        char yy_buffer_l[] = yy_buffer;
        char yycmap_l[] = yycmap;
        int yytrans_l[] = yytrans;
        int yy_rowMap_l[] = yy_rowMap;
        byte yy_attr_l[] = YY_ATTRIBUTE;
        do
        {
            int yy_markedPos_l = yy_markedPos;
            boolean yy_r = false;
            int yy_currentPos_l;
            for(yy_currentPos_l = yy_startRead; yy_currentPos_l < yy_markedPos_l; yy_currentPos_l++)
                switch(yy_buffer_l[yy_currentPos_l])
                {
                case 11: // '\013'
                case 12: // '\f'
                case 133: 
                case 8232: 
                case 8233: 
                    yyline++;
                    yycolumn = 0;
                    yy_r = false;
                    break;

                case 13: // '\r'
                    yyline++;
                    yycolumn = 0;
                    yy_r = true;
                    break;

                case 10: // '\n'
                    if(yy_r)
                    {
                        yy_r = false;
                    } else
                    {
                        yyline++;
                        yycolumn = 0;
                    }
                    break;

                default:
                    yy_r = false;
                    yycolumn++;
                    break;
                }

            if(yy_r)
            {
                boolean yy_peek;
                if(yy_markedPos_l < yy_endRead_l)
                    yy_peek = yy_buffer_l[yy_markedPos_l] == '\n';
                else
                if(yy_atEOF)
                {
                    yy_peek = false;
                } else
                {
                    boolean eof = yy_refill();
                    yy_markedPos_l = yy_markedPos;
                    yy_buffer_l = yy_buffer;
                    if(eof)
                        yy_peek = false;
                    else
                        yy_peek = yy_buffer_l[yy_markedPos_l] == '\n';
                }
                if(yy_peek)
                    yyline--;
            }
            int yy_action = -1;
            int yy_startRead_l = yy_currentPos_l = yy_currentPos = yy_startRead = yy_markedPos_l;
            yy_state = yy_lexical_state;
            int yy_input;
            int yy_attributes;
label0:
            do
            {
                do
                {
                    if(yy_currentPos_l < yy_endRead_l)
                    {
                        yy_input = yy_buffer_l[yy_currentPos_l++];
                    } else
                    {
                        if(yy_atEOF)
                        {
                            yy_input = -1;
                            break label0;
                        }
                        yy_currentPos = yy_currentPos_l;
                        yy_markedPos = yy_markedPos_l;
                        boolean eof = yy_refill();
                        yy_currentPos_l = yy_currentPos;
                        yy_markedPos_l = yy_markedPos;
                        yy_buffer_l = yy_buffer;
                        yy_endRead_l = yy_endRead;
                        if(eof)
                        {
                            yy_input = -1;
                            break label0;
                        }
                        yy_input = yy_buffer_l[yy_currentPos_l++];
                    }
                    int yy_next = yytrans_l[yy_rowMap_l[yy_state] + yycmap_l[yy_input]];
                    if(yy_next == -1)
                        break label0;
                    yy_state = yy_next;
                    yy_attributes = yy_attr_l[yy_state];
                } while((yy_attributes & 1) != 1);
                yy_action = yy_state;
                yy_markedPos_l = yy_currentPos_l;
            } while((yy_attributes & 8) != 8);
            yy_markedPos = yy_markedPos_l;
            switch(yy_action)
            {
            case 45: // '-'
                sb.append(yytext());
                break;

            case 40: // '('
                sb.append(yytext());
                break;

            case 59: // ';'
                return long_lit(chop(), 10);

            case 84: // 'T'
                eq.enqueue(3, "Illegal escape character \"" + yytext() + "\"", pos());
                break;

            case 119: // 'w'
                return boolean_lit(false);

            case 115: // 's'
                return boolean_lit(true);

            case 27: // '\033'
                return op(16);

            case 11: // '\013'
                return op(13);

            case 20: // '\024'
                return op(20);

            case 21: // '\025'
                return op(21);

            case 22: // '\026'
                return op(17);

            case 23: // '\027'
                return op(18);

            case 24: // '\030'
                return op(10);

            case 25: // '\031'
                return op(11);

            case 26: // '\032'
                return op(14);

            case 117: // 'u'
                return null_lit();

            case 56: // '8'
            case 105: // 'i'
                return double_lit(yytext());

            case 103: // 'g'
                return long_lit(chop(), 8);

            case 102: // 'f'
                sb.append('\b');
                break;

            case 101: // 'e'
                sb.append('\n');
                break;

            case 100: // 'd'
                sb.append('\f');
                break;

            case 99: // 'c'
                sb.append('\r');
                break;

            case 98: // 'b'
                sb.append('\t');
                break;

            case 97: // 'a'
                sb.append('"');
                break;

            case 96: // '`'
                sb.append('\'');
                break;

            case 95: // '_'
                sb.append('\\');
                break;

            case 104: // 'h'
                return int_lit(chop(2, 0), 16);

            case 5: // '\005'
            case 43: // '+'
            case 48: // '0'
                eq.enqueue(3, "Illegal character \"" + yytext() + "\"", pos());
                break;

            case 58: // ':'
                return float_lit(chop());

            case 60: // '<'
                return double_lit(chop());

            case 63: // '?'
                yybegin(4);
                break;

            case 51: // '3'
            case 52: // '4'
                yybegin(0);
                break;

            case 64: // '@'
                yybegin(3);
                break;

            case 8: // '\b'
            case 17: // '\021'
            case 18: // '\022'
            case 19: // '\023'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 107: // 'k'
            case 108: // 'l'
            case 109: // 'm'
            case 116: // 't'
                Integer i = (Integer)keywords.get(yytext());
                if(i == null)
                    return id();
                else
                    return key(i.intValue());

            case 15: // '\017'
                yybegin(2);
                sb.setLength(0);
                break;

            case 118: // 'v'
                return op(90);

            case 112: // 'p'
                return op(88);

            case 111: // 'o'
                return op(69);

            case 110: // 'n'
                return op(89);

            case 39: // '\''
                return op(66);

            case 38: // '&'
                return op(78);

            case 37: // '%'
                return op(61);

            case 36: // '$'
                return op(79);

            case 35: // '#'
                return op(77);

            case 34: // '"'
                return op(22);

            case 33: // '!'
                return op(82);

            case 32: // ' '
                return op(63);

            case 31: // '\037'
                return op(64);

            case 30: // '\036'
                return op(70);

            case 29: // '\035'
                return op(71);

            case 28: // '\034'
                return op(19);

            case 14: // '\016'
                return op(15);

            case 13: // '\r'
                return op(65);

            case 12: // '\f'
                return op(62);

            case 61: // '='
                return op(60);

            case 62: // '>'
                return op(87);

            case 65: // 'A'
                return op(84);

            case 66: // 'B'
                return op(83);

            case 70: // 'F'
                return op(75);

            case 71: // 'G'
                return op(73);

            case 72: // 'H'
                return op(68);

            case 73: // 'I'
                return op(72);

            case 74: // 'J'
                return op(67);

            case 75: // 'K'
                return op(76);

            case 76: // 'L'
                return op(91);

            case 77: // 'M'
                return op(80);

            case 78: // 'N'
                return op(93);

            case 79: // 'O'
                return op(81);

            case 80: // 'P'
                return op(86);

            case 81: // 'Q'
                return op(59);

            case 82: // 'R'
                return op(92);

            case 83: // 'S'
                return op(85);

            case 114: // 'r'
                return long_lit(chop(2, 1), 16);

            case 94: // '^'
                sb.append('\b');
                break;

            case 93: // ']'
                sb.append('\n');
                break;

            case 9: // '\t'
            case 10: // '\n'
                return int_lit(yytext(), 10);

            case 53: // '5'
                return int_lit(yytext(), 8);

            case 87: // 'W'
                sb.append('\\');
                break;

            case 88: // 'X'
                sb.append('\'');
                break;

            case 89: // 'Y'
                sb.append('"');
                break;

            case 90: // 'Z'
                sb.append('\t');
                break;

            case 91: // '['
                sb.append('\r');
                break;

            case 92: // '\\'
                sb.append('\f');
                break;

            case 46: // '.'
            case 47: // '/'
                yybegin(0);
                eq.enqueue(3, "Unclosed character literal", pos(sb.length()));
                break;

            case 44: // ','
                yybegin(0);
                return string_lit();

            case 41: // ')'
            case 42: // '*'
                yybegin(0);
                eq.enqueue(3, "Unclosed string literal", pos(sb.length()));
                break;

            case 16: // '\020'
                yybegin(1);
                sb.setLength(0);
                break;

            case 49: // '1'
                yybegin(0);
                return char_lit(sb.toString());

            case 85: // 'U'
            case 86: // 'V'
            case 113: // 'q'
                try
                {
                    int x = Integer.parseInt(chop(1, 0), 8);
                    sb.append((char)x);
                }
                catch(NumberFormatException e)
                {
                    eq.enqueue(3, "Illegal octal escape \"" + yytext() + "\"", pos());
                }
                break;

            case 54: // '6'
            case 55: // '7'
            case 57: // '9'
            case 106: // 'j'
            case 120: // 'x'
            default:
                if(yy_input == -1 && yy_startRead == yy_currentPos)
                {
                    yy_atEOF = true;
                    return new EOF(pos(), 0);
                }
                yy_ScanError(2);
                break;

            case 6: // '\006'
            case 7: // '\007'
            case 50: // '2'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 127: // '\177'
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
            case 140: 
            case 141: 
            case 142: 
            case 143: 
            case 144: 
            case 145: 
            case 146: 
            case 147: 
            case 148: 
            case 149: 
            case 150: 
            case 151: 
            case 152: 
            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
            case 167: 
            case 168: 
            case 169: 
            case 170: 
            case 171: 
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            case 177: 
            case 178: 
            case 179: 
            case 180: 
            case 181: 
            case 182: 
            case 183: 
            case 184: 
            case 185: 
            case 186: 
            case 187: 
            case 188: 
            case 189: 
            case 190: 
            case 191: 
            case 192: 
            case 193: 
            case 194: 
            case 195: 
            case 196: 
            case 197: 
            case 198: 
            case 199: 
            case 200: 
            case 201: 
            case 202: 
            case 203: 
            case 204: 
            case 205: 
            case 206: 
            case 207: 
            case 208: 
            case 209: 
            case 210: 
            case 211: 
                break;
            }
        } while(true);
    }

    public static final int YYEOF = -1;
    private static final int YY_BUFFERSIZE = 16384;
    public static final int END_OF_LINE_COMMENT = 4;
    public static final int STRING = 1;
    public static final int YYINITIAL = 0;
    public static final int CHARACTER = 2;
    public static final int TRADITIONAL_COMMENT = 3;
    private static final String yycmap_packed = "\t\005\001\003\001\001\001\000\001\003\001\002\016\005\004\000\001\003\001(\001\023\001\000\001\004\0010\001,\001\022\001\035\001\036\001\021\001.\001$\001\r\001\013\001\020\001\006\003\017\004\n\002\007\001+\001#\001'\001%\001&\001*\001\000\003\t\0013\001\f\0012\005\004\0011\013\004\001\b\002\004\001!\001\016\001\"\001/\001\004\001\000\001\031\0014\001\t\0013\001\027\001\030\005\004\001\032\001\004\001\034\003\004\001\025\001\033\001\024\001\026\002\004\001\b\002\004\001\037\001-\001 \001)!\005\002\000\004\004\004\000\001\004\n\000\001\004\004\000\001\004\005\000\027\004\001\000\037\004\001\000\u0128\004\002\000\022\004\034\000^\004\002\000\t\004\002\000\007\004\016\000\002\004\016\000\005\004\t\000\001\004\021\000O\005\021\000\003\005\027\000\001\004\013\000\001\004\001\000\003\004\001\000\001\004\001\000\024\004\001\000,\004\001\000\b\004\002\000\032\004\f\000\202\004\001\000\004\005\005\0009\004\002\000\002\004\002\000\002\004\003\000&\004\002\000\002\0047\000&\004\002\000\001\004\007\000'\004\t\000\021\005\001\000\027\005\001\000\003\005\001\000\001\005\001\000\002\005\001\000\001\005\013\000\033\004\005\000\003\004.\000\032\004\005\000\013\004\013\005\n\000\n\005\006\000\001\005c\004\001\000\001\004\007\005\002\000\006\005\002\004\002\005\001\000\004\005\002\000\n\005\003\004\022\000\001\005\001\004\001\005\033\004\003\000\033\0055\000&\004\013\005\u0150\000\003\005\001\0005\004\002\000\001\005\001\004\020\005\002\000\001\004\004\005\003\000\n\004\002\005\002\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\001\004\003\000\004\004\002\000\001\005\001\000\007\005\002\000\002\005\002\000\003\005\t\000\001\005\004\000\002\004\001\000\003\004\002\005\002\000\n\005\004\004\016\000\001\005\002\000\006\004\004\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\001\000\002\004\001\000\002\004\002\000\001\005\001\000\005\005\004\000\002\005\002\000\003\005\013\000\004\004\001\000\001\004\007\000\f\005\003\004\f\000\003\005\001\000\007\004\001\000\001\004\001\000\003\004\001\000\026\004\001\000\007\004\001\000\002\004\001\000\005\004\002\000\001\005\001\004\b\005\001\000\003\005\001\000\003\005\002\000\001\004\017\000\001\004\005\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\002\000\004\004\002\000\001\005\001\004\006\005\003\000\002\005\002\000\003\005\b\000\002\005\004\000\002\004\001\000\003\004\004\000\n\005\022\000\002\005\001\000\006\004\003\000\003\004\001\000\004\004\003\000\002\004\001\000\001\004\001\000\002\004\003\000\002\004\003\000\003\004\003\000\b\004\001\000\003\004\004\000\005\005\003\000\003\005\001\000\004\005\t\000\001\005\017\000\t\005\021\000\003\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\t\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\007\000\001\004\001\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\020\004\004\000\006\005\002\000\003\005\001\000\004\005\t\000\001\005\b\000\002\004\004\000\n\005\022\000\002\005\001\000\022\004\003\000\030\004\001\000\t\004\001\000\001\004\002\000\007\004\003\000\001\005\004\000\006\005\001\000\001\005\001\000\b\005\022\000\002\005\r\0000\004\001\005\002\004\007\005\004\000\b\004\b\005\001\000\n\005'\000\002\004\001\000\001\004\002\000\002\004\001\000\001\004\002\000\001\004\006\000\004\004\001\000\007\004\001\000\003\004\001\000\001\004\001\000\001\004\002\000\002\004\001\000\004\004\001\005\002\004\006\005\001\000\002\005\001\004\002\000\005\004\001\000\001\004\001\000\006\005\002\000\n\005\002\000\002\004\"\000\001\004\027\000\002\005\006\000\n\005\013\000\001\005\001\000\001\005\001\000\001\005\004\000\002\005\b\004\001\000\"\004\006\000\024\005\001\000\002\005\004\004\004\000\b\005\001\000$\005\t\000\001\0059\000\"\004\001\000\005\004\001\000\002\004\001\000\007\005\003\000\004\005\006\000\n\005\006\000\006\004\004\005F\000&\004\n\000'\004\t\000Z\004\005\000D\004\005\000R\004\006\000\007\004\001\000?\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000'\004\001\000\001\004\001\000\004\004\002\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\007\004\001\000\027\004\001\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000'\004\001\000\023\004\016\000\t\005.\000U\004\f\000\u026C\004\002\000\b\004\n\000\032\004\005\000K\004\225\0004\004 \005\007\000\001\004\004\000\n\005!\000\004\005\001\000\n\005\006\000X\004\b\000)\004\001\005\u0556\000\234\004\004\000Z\004\006\000\026\004\002\000\006\004\002\000&\004\002\000\006\004\002\000\b\004\001\000\001\004\001\000\001\004\001\000\001\004\001\000\037\004\002\0005\004\001\000\007\004\001\000\001\004\003\000\003\004\001\000\007\004\003\000\004\004\002\000\006\004\004\000\r\004\005\000\003\004\001\000\007\004\017\000\004\005\032\000\005\005\020\000\002\004)\000\006\005\017\000\001\004 \000\020\004 \000\r\005\004\000\001\005 \000\001\004\004\000\001\004\002\000\n\004\001\000\001\004\003\000\005\004\006\000\001\004\001\000\001\004\001\000\001\004\001\000\004\004\001\000\003\004\001\000\007\004&\000$\004\u0E81\000\003\004\031\000\t\004\006\005\001\000\005\004\002\000\003\004\006\000T\004\004\000\002\005\002\000\002\004\002\000^\004\006\000(\004\004\000^\004\021\000\030\004\u0248\000\u19B6\004J\000\u51A6\004Z\000\u048D\004\u0773\000\u2BA4\004\u215C\000\u012E\004\322\000\007\004\f\000\005\004\005\000\001\004\001\005\n\004\001\000\r\004\001\000\005\004\001\000\001\004\001\000\002\004\001\000\002\004\001\000l\004!\000\u016B\004\022\000@\004\002\0006\004(\000\f\004$\000\004\005\017\000\002\004\030\000\003\004\031\000\001\004\006\000\003\004\001\000\001\004\001\000\207\004\002\000\001\005\004\000\001\004\013\000\n\005\007\000\032\004\004\000\001\004\001\000\032\004\n\000Z\004\003\000\006\004\002\000\006\004\002\000\006\004\002\000\003\004\003\000\002\004\003\000\002\004\022\000\003\005\004\0";
    private static final char yycmap[] = yy_unpack_cmap("\t\005\001\003\001\001\001\000\001\003\001\002\016\005\004\000\001\003\001(\001\023\001\000\001\004\0010\001,\001\022\001\035\001\036\001\021\001.\001$\001\r\001\013\001\020\001\006\003\017\004\n\002\007\001+\001#\001'\001%\001&\001*\001\000\003\t\0013\001\f\0012\005\004\0011\013\004\001\b\002\004\001!\001\016\001\"\001/\001\004\001\000\001\031\0014\001\t\0013\001\027\001\030\005\004\001\032\001\004\001\034\003\004\001\025\001\033\001\024\001\026\002\004\001\b\002\004\001\037\001-\001 \001)!\005\002\000\004\004\004\000\001\004\n\000\001\004\004\000\001\004\005\000\027\004\001\000\037\004\001\000\u0128\004\002\000\022\004\034\000^\004\002\000\t\004\002\000\007\004\016\000\002\004\016\000\005\004\t\000\001\004\021\000O\005\021\000\003\005\027\000\001\004\013\000\001\004\001\000\003\004\001\000\001\004\001\000\024\004\001\000,\004\001\000\b\004\002\000\032\004\f\000\202\004\001\000\004\005\005\0009\004\002\000\002\004\002\000\002\004\003\000&\004\002\000\002\0047\000&\004\002\000\001\004\007\000'\004\t\000\021\005\001\000\027\005\001\000\003\005\001\000\001\005\001\000\002\005\001\000\001\005\013\000\033\004\005\000\003\004.\000\032\004\005\000\013\004\013\005\n\000\n\005\006\000\001\005c\004\001\000\001\004\007\005\002\000\006\005\002\004\002\005\001\000\004\005\002\000\n\005\003\004\022\000\001\005\001\004\001\005\033\004\003\000\033\0055\000&\004\013\005\u0150\000\003\005\001\0005\004\002\000\001\005\001\004\020\005\002\000\001\004\004\005\003\000\n\004\002\005\002\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\001\004\003\000\004\004\002\000\001\005\001\000\007\005\002\000\002\005\002\000\003\005\t\000\001\005\004\000\002\004\001\000\003\004\002\005\002\000\n\005\004\004\016\000\001\005\002\000\006\004\004\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\001\000\002\004\001\000\002\004\002\000\001\005\001\000\005\005\004\000\002\005\002\000\003\005\013\000\004\004\001\000\001\004\007\000\f\005\003\004\f\000\003\005\001\000\007\004\001\000\001\004\001\000\003\004\001\000\026\004\001\000\007\004\001\000\002\004\001\000\005\004\002\000\001\005\001\004\b\005\001\000\003\005\001\000\003\005\002\000\001\004\017\000\001\004\005\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\002\000\004\004\002\000\001\005\001\004\006\005\003\000\002\005\002\000\003\005\b\000\002\005\004\000\002\004\001\000\003\004\004\000\n\005\022\000\002\005\001\000\006\004\003\000\003\004\001\000\004\004\003\000\002\004\001\000\001\004\001\000\002\004\003\000\002\004\003\000\003\004\003\000\b\004\001\000\003\004\004\000\005\005\003\000\003\005\001\000\004\005\t\000\001\005\017\000\t\005\021\000\003\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\t\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\007\000\001\004\001\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\020\004\004\000\006\005\002\000\003\005\001\000\004\005\t\000\001\005\b\000\002\004\004\000\n\005\022\000\002\005\001\000\022\004\003\000\030\004\001\000\t\004\001\000\001\004\002\000\007\004\003\000\001\005\004\000\006\005\001\000\001\005\001\000\b\005\022\000\002\005\r\0000\004\001\005\002\004\007\005\004\000\b\004\b\005\001\000\n\005'\000\002\004\001\000\001\004\002\000\002\004\001\000\001\004\002\000\001\004\006\000\004\004\001\000\007\004\001\000\003\004\001\000\001\004\001\000\001\004\002\000\002\004\001\000\004\004\001\005\002\004\006\005\001\000\002\005\001\004\002\000\005\004\001\000\001\004\001\000\006\005\002\000\n\005\002\000\002\004\"\000\001\004\027\000\002\005\006\000\n\005\013\000\001\005\001\000\001\005\001\000\001\005\004\000\002\005\b\004\001\000\"\004\006\000\024\005\001\000\002\005\004\004\004\000\b\005\001\000$\005\t\000\001\0059\000\"\004\001\000\005\004\001\000\002\004\001\000\007\005\003\000\004\005\006\000\n\005\006\000\006\004\004\005F\000&\004\n\000'\004\t\000Z\004\005\000D\004\005\000R\004\006\000\007\004\001\000?\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000'\004\001\000\001\004\001\000\004\004\002\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\007\004\001\000\027\004\001\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000'\004\001\000\023\004\016\000\t\005.\000U\004\f\000\u026C\004\002\000\b\004\n\000\032\004\005\000K\004\225\0004\004 \005\007\000\001\004\004\000\n\005!\000\004\005\001\000\n\005\006\000X\004\b\000)\004\001\005\u0556\000\234\004\004\000Z\004\006\000\026\004\002\000\006\004\002\000&\004\002\000\006\004\002\000\b\004\001\000\001\004\001\000\001\004\001\000\001\004\001\000\037\004\002\0005\004\001\000\007\004\001\000\001\004\003\000\003\004\001\000\007\004\003\000\004\004\002\000\006\004\004\000\r\004\005\000\003\004\001\000\007\004\017\000\004\005\032\000\005\005\020\000\002\004)\000\006\005\017\000\001\004 \000\020\004 \000\r\005\004\000\001\005 \000\001\004\004\000\001\004\002\000\n\004\001\000\001\004\003\000\005\004\006\000\001\004\001\000\001\004\001\000\001\004\001\000\004\004\001\000\003\004\001\000\007\004&\000$\004\u0E81\000\003\004\031\000\t\004\006\005\001\000\005\004\002\000\003\004\006\000T\004\004\000\002\005\002\000\002\004\002\000^\004\006\000(\004\004\000^\004\021\000\030\004\u0248\000\u19B6\004J\000\u51A6\004Z\000\u048D\004\u0773\000\u2BA4\004\u215C\000\u012E\004\322\000\007\004\f\000\005\004\005\000\001\004\001\005\n\004\001\000\r\004\001\000\005\004\001\000\001\004\001\000\002\004\001\000\002\004\001\000l\004!\000\u016B\004\022\000@\004\002\0006\004(\000\f\004$\000\004\005\017\000\002\004\030\000\003\004\031\000\001\004\006\000\003\004\001\000\001\004\001\000\207\004\002\000\001\005\004\000\001\004\013\000\n\005\007\000\032\004\004\000\001\004\001\000\032\004\n\000Z\004\003\000\006\004\002\000\006\004\002\000\006\004\002\000\003\004\003\000\002\004\003\000\002\004\022\000\003\005\004\0");
    private static final int yy_rowMap[] = {
        0, 53, 106, 159, 212, 265, 265, 318, 371, 424, 
        477, 530, 583, 636, 689, 265, 265, 742, 795, 848, 
        265, 265, 265, 265, 265, 265, 265, 265, 901, 954, 
        1007, 1060, 265, 265, 265, 1113, 1166, 1219, 1272, 1325, 
        1378, 265, 1431, 1484, 265, 1537, 265, 1590, 1643, 265, 
        1696, 265, 1749, 1802, 1855, 1908, 1961, 2014, 265, 265, 
        265, 265, 265, 265, 265, 265, 265, 2067, 2120, 2173, 
        265, 265, 2226, 265, 2279, 265, 265, 265, 265, 265, 
        265, 265, 265, 265, 265, 2332, 2385, 265, 265, 265, 
        265, 265, 265, 265, 265, 265, 265, 265, 265, 265, 
        265, 265, 265, 265, 2438, 2491, 2544, 2597, 2650, 2703, 
        265, 2756, 265, 265, 265, 371, 2809, 371, 265, 371
    };
    private static final String yy_packed0 = "\001\006\001\007\001\b\001\007\001\t\001\006\001\n\001\013\002\t\001\013\001\f\001\t\001\r\001\006\001\013\001\016\001\017\001\020\001\021\001\022\003\t\001\023\003\t\001\024\001\025\001\026\001\027\001\030\001\031\001\032\001\033\001\034\001\035\001\036\001\037\001 \001!\001\"\001#\001$\001%\001&\001'\001(\004\t\001)\001*\001+\013)\001,\004)\001-!)\001.\001/\0010\013.\0011\003.\0012\".\021\007\0013$\007\0014\00152\0076\000\001\0077\000\007\t\001\000\001\t\002\000\001\t\004\000\t\t\024\000\004\t\006\000\0016\0017\0018\001\000\0016\0019\001:\002\000\0016\007\000\001:\001;\001\000\001<\026\000\001<\001;\001=\007\000\002\013\002\000\001\013\0019\001:\002\000\001\013\007\000\001:\001;\001\000\001<\026\000\001<\001;\001=\007\000\0029\002\000\0019\004\000\00192\000\001>\027\000\001?\037\000\001@\001A\023\000\001B4\000\001C\023\000\007\t\001\000\001\t\002\000\001\t\004\000\001\t\001D\007\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\005\t\001E\003\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\002\t\001F\006\t\024\000\004\t%\000\001G4\000\001H\001I3\000\001J\001\000\001K2\000\001L4\000\001M\006\000\001N-\000\001O\007\000\001P,\000\001Q\b\000\001R+\000\001S4\000\001T\017\000\001)\002\000\013)\001\000\004)\001\000!)\001\000\001*3\000\001U\001\000\004U\001V\003U\001W\003U\001X\001V\002U\001Y\001Z\001[\001\\\002U\001]\003U\001^\027U\001_\001.\002\000\013.\001\000\003.\001\000\".\001\000\001/3\000\001U\001\000\004U\001V\003U\001W\003U\001`\001V\002U\001a\001b\001c\001d\002U\001e\003U\001f\027U\001g\020\000\0014%\000\00149\000\0016\0017\002\000\0016\0019\001:\002\000\0016\007\000\001:\002\000\001h\026\000\001h\t\000\0027\002\000\0017\0019\001:\002\000\0017\007\000\001:#\000\002i\001\000\002i\001\000\001i\002\000\001i\007\000\003i\030\000\003i\006\000\0029\002\000\0019\001\000\001:\002\000\0019\007\000\001:\001;\031\000\001;\001=\007\000\002j\002\000\001j\002\000\001k\001\000\001j\036\000\001k\n\000\007\t\001\000\001\t\002\000\001\t\004\000\002\t\001l\006\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001m\002\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001n\002\t\024\000\004\t%\000\001o\001p3\000\001q\025\000\001W\003\000\001W\004\000\001W+\000\001r\003\000\001r\004\000\001r+\000\002i\001\000\002i\001\000\001i\002\000\001i\007\000\003i\001s\026\000\001s\003i\006\000\002j\002\000\001j\004\000\001j\b\000\001;\031\000\001;\001=\007\000\002j\002\000\001j\004\000\001j)\000\007\t\001\000\001\t\002\000\001\t\004\000\003\t\001t\005\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\007\t\001u\001\t\024\000\004\t\004\000\007\t\001\000\001\t\002\000\001\t\004\000\006\t\001v\002\t\024\000\004\t%\000\001w\023\000\007\t\001\000\001\t\002\000\001\t\004\000\003\t\001x\005\t\024\000\004\t";
    private static final int yytrans[] = yy_unpack();
    private static final int YY_UNKNOWN_ERROR = 0;
    private static final int YY_ILLEGAL_STATE = 1;
    private static final int YY_NO_MATCH = 2;
    private static final int YY_PUSHBACK_2BIG = 3;
    private static final String YY_ERROR_MSG[] = {
        "Unkown internal scanner error", "Internal error: unknown state", "Error: could not match input", "Error: pushback value was too large"
    };
    private static final byte YY_ATTRIBUTE[] = {
        0, 0, 0, 0, 0, 9, 9, 1, 1, 1, 
        1, 1, 1, 1, 1, 9, 9, 1, 1, 1, 
        9, 9, 9, 9, 9, 9, 9, 9, 1, 1, 
        1, 1, 9, 9, 9, 1, 1, 1, 1, 1, 
        1, 9, 1, 1, 9, 1, 9, 1, 1, 9, 
        1, 9, 1, 1, 0, 0, 1, 0, 9, 9, 
        9, 9, 9, 9, 9, 9, 9, 1, 1, 1, 
        9, 9, 1, 9, 1, 9, 9, 9, 9, 9, 
        9, 9, 9, 9, 9, 1, 1, 9, 9, 9, 
        9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 
        9, 9, 9, 9, 1, 1, 0, 1, 1, 1, 
        9, 1, 9, 9, 9, 1, 1, 1, 9, 1
    };
    private Reader yy_reader;
    private int yy_state;
    private int yy_lexical_state;
    private char yy_buffer[];
    private int yy_markedPos;
    private int yy_pushbackPos;
    private int yy_currentPos;
    private int yy_startRead;
    private int yy_endRead;
    private int yyline;
    private int yychar;
    private int yycolumn;
    private boolean yy_atBOL;
    private boolean yy_atEOF;
    StringBuffer sb;
    String file;
    ErrorQueue eq;
    HashMap keywords;

}

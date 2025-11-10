// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lexer_c.java

package polyglot.ext.jl.qq;

import java.io.*;
import java.math.BigInteger;
import java.util.*;
import polyglot.ast.*;
import polyglot.lex.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.qq:
//            QQListToken, QQNodeToken

public class Lexer_c
    implements Lexer
{

    public Lexer_c(String s, Position pos, List subst)
    {
        this(((Reader) (new EscapedUnicodeReader(new StringReader(s)))));
        if(pos != null)
            file = pos + ": quasiquote(" + s + "," + subst + ")";
        else
            file = "quasiquote(" + s + "," + subst + ")";
        this.subst = new LinkedList(subst);
        keywords = new HashMap();
        init_keywords();
    }

    private void error(String msg, Position pos)
    {
        throw new InternalCompilerError(msg, pos);
    }

    protected String substKind(char kind)
    {
        return substKind(kind, false);
    }

    protected String substKind(char kind, boolean list)
    {
        switch(kind)
        {
        case 115: // 's'
            return "String";

        case 69: // 'E'
            return "Expr";

        case 83: // 'S'
            return "Stmt";

        case 84: // 'T'
            return "TypeNode";

        case 68: // 'D'
            return "ClassDecl";

        case 77: // 'M'
            return "ClassMember";

        case 70: // 'F'
            return "Formal";
        }
        error("Bad quasiquoting substitution type: \"" + kind + "\".", pos());
        return null;
    }

    public Token substList(char kind)
    {
        if(subst.isEmpty())
            error("Not enough arguments to quasiquoter.", pos());
        Object o = subst.removeFirst();
        String expected = substKind(kind, true);
        if(o instanceof List)
        {
            List l = (List)o;
            Iterator i = l.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                Object p = i.next();
                switch(kind)
                {
                case 71: // 'G'
                case 72: // 'H'
                case 73: // 'I'
                case 74: // 'J'
                case 75: // 'K'
                case 76: // 'L'
                case 78: // 'N'
                case 79: // 'O'
                case 80: // 'P'
                case 81: // 'Q'
                case 82: // 'R'
                default:
                    break;

                case 69: // 'E'
                    if(p instanceof Expr)
                        continue;
                    break;

                case 83: // 'S'
                    if(!(p instanceof Stmt))
                        break;
                    continue;

                case 84: // 'T'
                    if(!(p instanceof TypeNode))
                        break;
                    continue;

                case 68: // 'D'
                    if(!(p instanceof ClassDecl))
                        break;
                    continue;

                case 77: // 'M'
                    if(!(p instanceof ClassMember))
                        break;
                    continue;

                case 70: // 'F'
                    if(p instanceof Formal)
                        continue;
                    break;
                }
                error("Bad quasiquoting substitution: expected List of " + expected + ".", pos());
            } while(true);
            return new QQListToken(pos(), l, 114);
        } else
        {
            error("Bad quasiquoting substitution: expected List of " + expected + ".", pos());
            return null;
        }
    }

    public Token subst(char kind)
    {
        if(subst.isEmpty())
            error("Not enough arguments to quasiquoter.", pos());
        Object o = subst.removeFirst();
        String expected = substKind(kind);
        switch(kind)
        {
        case 115: // 's'
            if(o instanceof String)
            {
                String s = (String)o;
                return new Identifier(pos(), s, 12);
            }
            break;

        case 69: // 'E'
            if(o instanceof Expr)
            {
                Expr e = (Expr)o;
                return new QQNodeToken(pos(), e, 108);
            }
            break;

        case 83: // 'S'
            if(o instanceof Stmt)
            {
                Stmt s = (Stmt)o;
                return new QQNodeToken(pos(), s, 110);
            }
            break;

        case 84: // 'T'
            if(o instanceof TypeNode)
            {
                TypeNode t = (TypeNode)o;
                return new QQNodeToken(pos(), t, 111);
            }
            break;

        case 68: // 'D'
            if(o instanceof ClassDecl)
            {
                ClassDecl d = (ClassDecl)o;
                return new QQNodeToken(pos(), d, 112);
            }
            break;

        case 77: // 'M'
            if(o instanceof ClassMember)
            {
                ClassMember m = (ClassMember)o;
                return new QQNodeToken(pos(), m, 113);
            }
            break;

        case 70: // 'F'
            if(o instanceof Formal)
            {
                Formal f = (Formal)o;
                return new QQNodeToken(pos(), f, 109);
            }
            break;

        default:
            return null;
        }
        error("Bad quasiquoting substitution: expected " + expected + ".", pos());
        return null;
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
        {
            error("Integer literal \"" + yytext() + "\" out of range.", pos());
            return null;
        } else
        {
            return new IntegerLiteral(pos(), x.intValue(), boundary ? 95 : 94);
        }
    }

    private Token long_lit(String s, int radix)
    {
        BigInteger x = new BigInteger(s, radix);
        boolean boundary = radix == 10 && s.equals("9223372036854775808");
        int bits = radix != 10 ? 64 : 63;
        if(x.bitLength() > bits && !boundary)
        {
            error("Long literal \"" + yytext() + "\" out of range.", pos());
            return null;
        } else
        {
            return new LongLiteral(pos(), x.longValue(), boundary ? 97 : 96);
        }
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
            i++;
        } while(true);
        if(!x.isInfinite() && !x.isNaN() && (x.floatValue() != 0.0F || zero))
            break MISSING_BLOCK_LABEL_116;
        error("Illegal float literal \"" + yytext() + "\"", pos());
        return null;
        return new FloatLiteral(pos(), x.floatValue(), 99);
        NumberFormatException e;
        e;
        error("Illegal float literal \"" + yytext() + "\"", pos());
        return null;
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
            i++;
        } while(true);
        if(!x.isInfinite() && !x.isNaN() && (x.floatValue() != 0.0F || zero))
            break MISSING_BLOCK_LABEL_116;
        error("Illegal double literal \"" + yytext() + "\"", pos());
        return null;
        return new DoubleLiteral(pos(), x.doubleValue(), 98);
        NumberFormatException e;
        e;
        error("Illegal double literal \"" + yytext() + "\"", pos());
        return null;
    }

    private Token char_lit(String s)
    {
        if(s.length() == 1)
        {
            char x = s.charAt(0);
            return new CharacterLiteral(pos(), x, 101);
        } else
        {
            error("Illegal character literal '" + s + "'", pos(s.length()));
            return null;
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
        int trans[] = new int[3135];
        int offset = 0;
        offset = yy_unpack("\001\006\001\007\001\b\001\007\001\t\001\006\001\n\001\013\002\t\001\013\001\f\001\t\001\r\001\006\001\013\001\016\b\t\001\017\001\020\001\021\001\022\001\023\002\t\001\024\002\t\001\025\001\026\001\027\001\030\001\031\001\032\001\033\001\034\001\035\001\036\001\037\001 \001!\001\"\001#\001$\001%\001&\001'\001(\002\t\001)\001*\001+\013)\001,\r)\001-\034)\001.\001/\0010\013.\0011\f.\0012\035.\032\007\0013\037\007\0014\00156\007:\000\001\007;\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t\006\000\0016\0017\0018\001\000\0016\0019\001:\002\000\0016\002\000\001:\002\000\001;\001\000\001<\001=\007\000\001<\001\000\001=\024\000\001;\007\000\002\013\002\000\001\013\0019\001:\002\000\001\013\002\000\001:\002\000\001;\001\000\001<\001=\007\000\001<\001\000\001=\024\000\001;\007\000\0029\002\000\0019\004\000\00196\000\001>\036\000\001?\035\000\001@\001A\001B\001C\001D\001E\001F\001G\023\000\001H%\000\001I\001J\021\000\001K8\000\001L\020\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\001\t\001M\005\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\004\t\001N\002\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\002\t\001O\004\t\023\000\002\t,\000\001P8\000\001Q\001R7\000\001S\001\000\001T6\000\001U8\000\001V\006\000\001W1\000\001X\007\000\001Y0\000\001Z\b\000\001[/\000\001\\\f\000\001)\002\000\013)\001\000\r)\001\000\034)\001\000\001*7\000\001]\001\000\004]\001^\003]\001_\003]\001`\001^\013]\001a\001b\001c\001d\001]\001e\002]\001f\024]\001g\001.\002\000\013.\001\000\f.\001\000\035.\001\000\001/7\000\001]\001\000\004]\001^\003]\001_\003]\001h\001^\013]\001i\001j\001k\001l\001]\001m\002]\001n\024]\001o\031\000\0014 \000\0014=\000\0016\0017\002\000\0016\0019\001:\002\000\0016\002\000\001:\005\000\001p\t\000\001p\034\000\0027\002\000\0017\0019\001:\002\000\0017\002\000\001:,\000\002q\001\000\002q\001\000\001q\002\000\001q\002\000\001q\002\000\001q\001\000\001q\b\000\002q\025\000\002q\006\000\0029\002\000\0019\001\000\001:\002\000\0019\002\000\001:\002\000\001;\001\000\001<\b\000\001<\026\000\001;\007\000\002r\002\000\001r\002\000\001s\001\000\001r%\000\001s\025\000\001t\001u\001v\001w\001x\001y%\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\002\t\001z\004\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001{\001\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001|\001\t\023\000\002\t,\000\001}\001~7\000\001\177\022\000\001_\003\000\001_\004\000\001_/\000\001\200\003\000\001\200\004\000\001\200/\000\002q\001\000\002q\001\000\001q\002\000\001q\002\000\001q\002\000\001q\001\000\001q\001\201\007\000\002q\001\201\024\000\002q\006\000\002r\002\000\001r\004\000\001r\005\000\001;\001\000\001<\b\000\001<\026\000\001;\007\000\002r\002\000\001r\004\000\001r-\000\007\t\001\000\001\202\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\001\203\007\t\004\000\007\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001\204\001\t\023\000\002\t,\000\001\205\020\000\007\t\001\000\001\206\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t", offset, trans);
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
        while(i < 1650) 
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
            {
                sb.append(yytext());
                break;
            }

            case 40: // '('
            {
                sb.append(yytext());
                break;
            }

            case 120: // 'x'
            {
                return substList('F');
            }

            case 119: // 'w'
            {
                return substList('M');
            }

            case 118: // 'v'
            {
                return substList('D');
            }

            case 117: // 'u'
            {
                return substList('T');
            }

            case 116: // 't'
            {
                return substList('S');
            }

            case 115: // 's'
            {
                return substList('E');
            }

            case 46: // '.'
            case 47: // '/'
            {
                yybegin(0);
                error("Unclosed character literal", pos(sb.length()));
                break;
            }

            case 49: // '1'
            {
                yybegin(0);
                Token t = char_lit(sb.toString());
                if(t != null)
                    return t;
                break;
            }

            case 133: 
            {
                return boolean_lit(false);
            }

            case 129: 
            {
                return boolean_lit(true);
            }

            case 28: // '\034'
            {
                return op(16);
            }

            case 27: // '\033'
            {
                return op(14);
            }

            case 11: // '\013'
            {
                return op(13);
            }

            case 21: // '\025'
            {
                return op(20);
            }

            case 22: // '\026'
            {
                return op(21);
            }

            case 23: // '\027'
            {
                return op(17);
            }

            case 24: // '\030'
            {
                return op(18);
            }

            case 25: // '\031'
            {
                return op(10);
            }

            case 26: // '\032'
            {
                return op(11);
            }

            case 131: 
            {
                return null_lit();
            }

            case 41: // ')'
            case 42: // '*'
            {
                yybegin(0);
                error("Unclosed string literal", pos(sb.length()));
                break;
            }

            case 110: // 'n'
            {
                sb.append('\b');
                break;
            }

            case 109: // 'm'
            {
                sb.append('\n');
                break;
            }

            case 108: // 'l'
            {
                sb.append('\f');
                break;
            }

            case 107: // 'k'
            {
                sb.append('\r');
                break;
            }

            case 106: // 'j'
            {
                sb.append('\t');
                break;
            }

            case 105: // 'i'
            {
                sb.append('"');
                break;
            }

            case 104: // 'h'
            {
                sb.append('\'');
                break;
            }

            case 103: // 'g'
            {
                sb.append('\\');
                break;
            }

            case 63: // '?'
            {
                return subst('s');
            }

            case 64: // '@'
            {
                return subst('E');
            }

            case 65: // 'A'
            {
                return subst('S');
            }

            case 66: // 'B'
            {
                return subst('T');
            }

            case 67: // 'C'
            {
                return subst('D');
            }

            case 68: // 'D'
            {
                return subst('M');
            }

            case 69: // 'E'
            {
                return subst('F');
            }

            case 93: // ']'
            case 94: // '^'
            case 127: // '\177'
            {
                try
                {
                    int x = Integer.parseInt(chop(1, 0), 8);
                    sb.append((char)x);
                }
                catch(NumberFormatException e)
                {
                    error("Illegal octal escape \"" + yytext() + "\"", pos());
                }
                break;
            }

            case 72: // 'H'
            {
                yybegin(4);
                break;
            }

            case 51: // '3'
            case 52: // '4'
            {
                yybegin(0);
                break;
            }

            case 73: // 'I'
            {
                yybegin(3);
                break;
            }

            case 8: // '\b'
            case 18: // '\022'
            case 19: // '\023'
            case 20: // '\024'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 130: 
            {
                Integer i = (Integer)keywords.get(yytext());
                if(i == null)
                    return id();
                else
                    return key(i.intValue());
            }

            case 16: // '\020'
            {
                yybegin(2);
                sb.setLength(0);
                break;
            }

            case 132: 
            {
                return op(90);
            }

            case 126: // '~'
            {
                return op(88);
            }

            case 125: // '}'
            {
                return op(69);
            }

            case 124: // '|'
            {
                return op(89);
            }

            case 39: // '\''
            {
                return op(78);
            }

            case 38: // '&'
            {
                return op(61);
            }

            case 37: // '%'
            {
                return op(79);
            }

            case 36: // '$'
            {
                return op(77);
            }

            case 35: // '#'
            {
                return op(22);
            }

            case 34: // '"'
            {
                return op(82);
            }

            case 33: // '!'
            {
                return op(63);
            }

            case 32: // ' '
            {
                return op(64);
            }

            case 31: // '\037'
            {
                return op(70);
            }

            case 30: // '\036'
            {
                return op(71);
            }

            case 29: // '\035'
            {
                return op(19);
            }

            case 14: // '\016'
            {
                return op(65);
            }

            case 13: // '\r'
            {
                return op(66);
            }

            case 12: // '\f'
            {
                return op(62);
            }

            case 15: // '\017'
            {
                return op(15);
            }

            case 61: // '='
            {
                return op(60);
            }

            case 62: // '>'
            {
                return op(87);
            }

            case 71: // 'G'
            {
                return op(85);
            }

            case 74: // 'J'
            {
                return op(84);
            }

            case 75: // 'K'
            {
                return op(83);
            }

            case 79: // 'O'
            {
                return op(75);
            }

            case 80: // 'P'
            {
                return op(73);
            }

            case 81: // 'Q'
            {
                return op(68);
            }

            case 82: // 'R'
            {
                return op(72);
            }

            case 83: // 'S'
            {
                return op(67);
            }

            case 84: // 'T'
            {
                return op(76);
            }

            case 85: // 'U'
            {
                return op(91);
            }

            case 86: // 'V'
            {
                return op(80);
            }

            case 87: // 'W'
            {
                return op(93);
            }

            case 88: // 'X'
            {
                return op(81);
            }

            case 89: // 'Y'
            {
                return op(86);
            }

            case 90: // 'Z'
            {
                return op(59);
            }

            case 91: // '['
            {
                return op(92);
            }

            case 102: // 'f'
            {
                sb.append('\b');
                break;
            }

            case 101: // 'e'
            {
                sb.append('\n');
                break;
            }

            case 100: // 'd'
            {
                sb.append('\f');
                break;
            }

            case 99: // 'c'
            {
                sb.append('\r');
                break;
            }

            case 98: // 'b'
            {
                sb.append('\t');
                break;
            }

            case 97: // 'a'
            {
                sb.append('"');
                break;
            }

            case 96: // '`'
            {
                sb.append('\'');
                break;
            }

            case 95: // '_'
            {
                sb.append('\\');
                break;
            }

            case 128: 
            {
                Token t = long_lit(chop(2, 1), 16);
                if(t != null)
                    return t;
                break;
            }

            case 112: // 'p'
            {
                Token t = int_lit(chop(2, 0), 16);
                if(t != null)
                    return t;
                break;
            }

            case 111: // 'o'
            {
                Token t = long_lit(chop(), 8);
                if(t != null)
                    return t;
                break;
            }

            case 44: // ','
            {
                yybegin(0);
                return string_lit();
            }

            case 9: // '\t'
            case 10: // '\n'
            {
                Token t = int_lit(yytext(), 10);
                if(t != null)
                    return t;
                break;
            }

            case 5: // '\005'
            case 43: // '+'
            case 48: // '0'
            {
                error("Illegal character \"" + yytext() + "\"", pos());
                break;
            }

            case 17: // '\021'
            {
                yybegin(1);
                sb.setLength(0);
                break;
            }

            case 53: // '5'
            {
                Token t = int_lit(yytext(), 8);
                if(t != null)
                    return t;
                break;
            }

            case 56: // '8'
            case 113: // 'q'
            {
                Token t = double_lit(yytext());
                if(t != null)
                    return t;
                break;
            }

            case 58: // ':'
            {
                Token t = double_lit(chop());
                if(t != null)
                    return t;
                break;
            }

            case 59: // ';'
            {
                Token t = float_lit(chop());
                if(t != null)
                    return t;
                break;
            }

            case 60: // '<'
            {
                Token t = long_lit(chop(), 10);
                if(t != null)
                    return t;
                break;
            }

            case 92: // '\\'
            {
                error("Illegal escape character \"" + yytext() + "\"", pos());
                break;
            }

            case 54: // '6'
            case 55: // '7'
            case 57: // '9'
            case 70: // 'F'
            case 114: // 'r'
            case 134: 
            default:
            {
                if(yy_input == -1 && yy_startRead == yy_currentPos)
                {
                    yy_atEOF = true;
                    return new EOF(pos(), 0);
                }
                yy_ScanError(2);
                break;
            }

            case 6: // '\006'
            case 7: // '\007'
            case 50: // '2'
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
            case 212: 
            case 213: 
            case 214: 
            case 215: 
            case 216: 
            case 217: 
            case 218: 
            case 219: 
            case 220: 
            case 221: 
            case 222: 
            case 223: 
            case 224: 
            case 225: 
            case 226: 
            case 227: 
            case 228: 
            case 229: 
            case 230: 
            case 231: 
            case 232: 
            case 233: 
            case 234: 
            case 235: 
            case 236: 
            case 237: 
            case 238: 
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
    private static final String yycmap_packed = "\t\005\001\003\001\001\001\000\001\003\001\002\016\005\004\000\001\003\001/\001\034\001\000\001\004\001\020\0013\001\033\001$\001%\001\032\0015\001+\001\r\001\013\001\031\001\006\003\017\004\n\002\007\0012\001*\001.\001,\001-\0011\001\000\003\t\001\025\001\022\001\027\005\004\001\030\001\026\005\004\001\023\001\024\003\004\001\b\002\004\001(\001\016\001)\0016\001\004\001\000\001!\0018\001\t\0017\001\f\001 \005\004\001\"\001\004\001#\003\004\001\036\001\021\001\035\001\037\002\004\001\b\002\004\001&\0014\001'\0010!\005\002\000\004\004\004\000\001\004\n\000\001\004\004\000\001\004\005\000\027\004\001\000\037\004\001\000\u0128\004\002\000\022\004\034\000^\004\002\000\t\004\002\000\007\004\016\000\002\004\016\000\005\004\t\000\001\004\021\000O\005\021\000\003\005\027\000\001\004\013\000\001\004\001\000\003\004\001\000\001\004\001\000\024\004\001\000,\004\001\000\b\004\002\000\032\004\f\000\202\004\001\000\004\005\005\0009\004\002\000\002\004\002\000\002\004\003\000&\004\002\000\002\0047\000&\004\002\000\001\004\007\000'\004\t\000\021\005\001\000\027\005\001\000\003\005\001\000\001\005\001\000\002\005\001\000\001\005\013\000\033\004\005\000\003\004.\000\032\004\005\000\013\004\013\005\n\000\n\005\006\000\001\005c\004\001\000\001\004\007\005\002\000\006\005\002\004\002\005\001\000\004\005\002\000\n\005\003\004\022\000\001\005\001\004\001\005\033\004\003\000\033\0055\000&\004\013\005\u0150\000\003\005\001\0005\004\002\000\001\005\001\004\020\005\002\000\001\004\004\005\003\000\n\004\002\005\002\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\001\004\003\000\004\004\002\000\001\005\001\000\007\005\002\000\002\005\002\000\003\005\t\000\001\005\004\000\002\004\001\000\003\004\002\005\002\000\n\005\004\004\016\000\001\005\002\000\006\004\004\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\001\000\002\004\001\000\002\004\002\000\001\005\001\000\005\005\004\000\002\005\002\000\003\005\013\000\004\004\001\000\001\004\007\000\f\005\003\004\f\000\003\005\001\000\007\004\001\000\001\004\001\000\003\004\001\000\026\004\001\000\007\004\001\000\002\004\001\000\005\004\002\000\001\005\001\004\b\005\001\000\003\005\001\000\003\005\002\000\001\004\017\000\001\004\005\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\002\000\004\004\002\000\001\005\001\004\006\005\003\000\002\005\002\000\003\005\b\000\002\005\004\000\002\004\001\000\003\004\004\000\n\005\022\000\002\005\001\000\006\004\003\000\003\004\001\000\004\004\003\000\002\004\001\000\001\004\001\000\002\004\003\000\002\004\003\000\003\004\003\000\b\004\001\000\003\004\004\000\005\005\003\000\003\005\001\000\004\005\t\000\001\005\017\000\t\005\021\000\003\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\t\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\007\000\001\004\001\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\020\004\004\000\006\005\002\000\003\005\001\000\004\005\t\000\001\005\b\000\002\004\004\000\n\005\022\000\002\005\001\000\022\004\003\000\030\004\001\000\t\004\001\000\001\004\002\000\007\004\003\000\001\005\004\000\006\005\001\000\001\005\001\000\b\005\022\000\002\005\r\0000\004\001\005\002\004\007\005\004\000\b\004\b\005\001\000\n\005'\000\002\004\001\000\001\004\002\000\002\004\001\000\001\004\002\000\001\004\006\000\004\004\001\000\007\004\001\000\003\004\001\000\001\004\001\000\001\004\002\000\002\004\001\000\004\004\001\005\002\004\006\005\001\000\002\005\001\004\002\000\005\004\001\000\001\004\001\000\006\005\002\000\n\005\002\000\002\004\"\000\001\004\027\000\002\005\006\000\n\005\013\000\001\005\001\000\001\005\001\000\001\005\004\000\002\005\b\004\001\000\"\004\006\000\024\005\001\000\002\005\004\004\004\000\b\005\001\000$\005\t\000\001\0059\000\"\004\001\000\005\004\001\000\002\004\001\000\007\005\003\000\004\005\006\000\n\005\006\000\006\004\004\005F\000&\004\n\000'\004\t\000Z\004\005\000D\004\005\000R\004\006\000\007\004\001\000?\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000'\004\001\000\001\004\001\000\004\004\002\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\007\004\001\000\027\004\001\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000'\004\001\000\023\004\016\000\t\005.\000U\004\f\000\u026C\004\002\000\b\004\n\000\032\004\005\000K\004\225\0004\004 \005\007\000\001\004\004\000\n\005!\000\004\005\001\000\n\005\006\000X\004\b\000)\004\001\005\u0556\000\234\004\004\000Z\004\006\000\026\004\002\000\006\004\002\000&\004\002\000\006\004\002\000\b\004\001\000\001\004\001\000\001\004\001\000\001\004\001\000\037\004\002\0005\004\001\000\007\004\001\000\001\004\003\000\003\004\001\000\007\004\003\000\004\004\002\000\006\004\004\000\r\004\005\000\003\004\001\000\007\004\017\000\004\005\032\000\005\005\020\000\002\004)\000\006\005\017\000\001\004 \000\020\004 \000\r\005\004\000\001\005 \000\001\004\004\000\001\004\002\000\n\004\001\000\001\004\003\000\005\004\006\000\001\004\001\000\001\004\001\000\001\004\001\000\004\004\001\000\003\004\001\000\007\004&\000$\004\u0E81\000\003\004\031\000\t\004\006\005\001\000\005\004\002\000\003\004\006\000T\004\004\000\002\005\002\000\002\004\002\000^\004\006\000(\004\004\000^\004\021\000\030\004\u0248\000\u19B6\004J\000\u51A6\004Z\000\u048D\004\u0773\000\u2BA4\004\u215C\000\u012E\004\322\000\007\004\f\000\005\004\005\000\001\004\001\005\n\004\001\000\r\004\001\000\005\004\001\000\001\004\001\000\002\004\001\000\002\004\001\000l\004!\000\u016B\004\022\000@\004\002\0006\004(\000\f\004$\000\004\005\017\000\002\004\030\000\003\004\031\000\001\004\006\000\003\004\001\000\001\004\001\000\207\004\002\000\001\005\004\000\001\004\013\000\n\005\007\000\032\004\004\000\001\004\001\000\032\004\n\000Z\004\003\000\006\004\002\000\006\004\002\000\006\004\002\000\003\004\003\000\002\004\003\000\002\004\022\000\003\005\004\0";
    private static final char yycmap[] = yy_unpack_cmap("\t\005\001\003\001\001\001\000\001\003\001\002\016\005\004\000\001\003\001/\001\034\001\000\001\004\001\020\0013\001\033\001$\001%\001\032\0015\001+\001\r\001\013\001\031\001\006\003\017\004\n\002\007\0012\001*\001.\001,\001-\0011\001\000\003\t\001\025\001\022\001\027\005\004\001\030\001\026\005\004\001\023\001\024\003\004\001\b\002\004\001(\001\016\001)\0016\001\004\001\000\001!\0018\001\t\0017\001\f\001 \005\004\001\"\001\004\001#\003\004\001\036\001\021\001\035\001\037\002\004\001\b\002\004\001&\0014\001'\0010!\005\002\000\004\004\004\000\001\004\n\000\001\004\004\000\001\004\005\000\027\004\001\000\037\004\001\000\u0128\004\002\000\022\004\034\000^\004\002\000\t\004\002\000\007\004\016\000\002\004\016\000\005\004\t\000\001\004\021\000O\005\021\000\003\005\027\000\001\004\013\000\001\004\001\000\003\004\001\000\001\004\001\000\024\004\001\000,\004\001\000\b\004\002\000\032\004\f\000\202\004\001\000\004\005\005\0009\004\002\000\002\004\002\000\002\004\003\000&\004\002\000\002\0047\000&\004\002\000\001\004\007\000'\004\t\000\021\005\001\000\027\005\001\000\003\005\001\000\001\005\001\000\002\005\001\000\001\005\013\000\033\004\005\000\003\004.\000\032\004\005\000\013\004\013\005\n\000\n\005\006\000\001\005c\004\001\000\001\004\007\005\002\000\006\005\002\004\002\005\001\000\004\005\002\000\n\005\003\004\022\000\001\005\001\004\001\005\033\004\003\000\033\0055\000&\004\013\005\u0150\000\003\005\001\0005\004\002\000\001\005\001\004\020\005\002\000\001\004\004\005\003\000\n\004\002\005\002\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\001\004\003\000\004\004\002\000\001\005\001\000\007\005\002\000\002\005\002\000\003\005\t\000\001\005\004\000\002\004\001\000\003\004\002\005\002\000\n\005\004\004\016\000\001\005\002\000\006\004\004\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\001\000\002\004\001\000\002\004\002\000\001\005\001\000\005\005\004\000\002\005\002\000\003\005\013\000\004\004\001\000\001\004\007\000\f\005\003\004\f\000\003\005\001\000\007\004\001\000\001\004\001\000\003\004\001\000\026\004\001\000\007\004\001\000\002\004\001\000\005\004\002\000\001\005\001\004\b\005\001\000\003\005\001\000\003\005\002\000\001\004\017\000\001\004\005\000\n\005\021\000\003\005\001\000\b\004\002\000\002\004\002\000\026\004\001\000\007\004\001\000\002\004\002\000\004\004\002\000\001\005\001\004\006\005\003\000\002\005\002\000\003\005\b\000\002\005\004\000\002\004\001\000\003\004\004\000\n\005\022\000\002\005\001\000\006\004\003\000\003\004\001\000\004\004\003\000\002\004\001\000\001\004\001\000\002\004\003\000\002\004\003\000\003\004\003\000\b\004\001\000\003\004\004\000\005\005\003\000\003\005\001\000\004\005\t\000\001\005\017\000\t\005\021\000\003\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\t\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\n\004\001\000\005\004\004\000\007\005\001\000\003\005\001\000\004\005\007\000\002\005\007\000\001\004\001\000\002\004\004\000\n\005\022\000\002\005\001\000\b\004\001\000\003\004\001\000\027\004\001\000\020\004\004\000\006\005\002\000\003\005\001\000\004\005\t\000\001\005\b\000\002\004\004\000\n\005\022\000\002\005\001\000\022\004\003\000\030\004\001\000\t\004\001\000\001\004\002\000\007\004\003\000\001\005\004\000\006\005\001\000\001\005\001\000\b\005\022\000\002\005\r\0000\004\001\005\002\004\007\005\004\000\b\004\b\005\001\000\n\005'\000\002\004\001\000\001\004\002\000\002\004\001\000\001\004\002\000\001\004\006\000\004\004\001\000\007\004\001\000\003\004\001\000\001\004\001\000\001\004\002\000\002\004\001\000\004\004\001\005\002\004\006\005\001\000\002\005\001\004\002\000\005\004\001\000\001\004\001\000\006\005\002\000\n\005\002\000\002\004\"\000\001\004\027\000\002\005\006\000\n\005\013\000\001\005\001\000\001\005\001\000\001\005\004\000\002\005\b\004\001\000\"\004\006\000\024\005\001\000\002\005\004\004\004\000\b\005\001\000$\005\t\000\001\0059\000\"\004\001\000\005\004\001\000\002\004\001\000\007\005\003\000\004\005\006\000\n\005\006\000\006\004\004\005F\000&\004\n\000'\004\t\000Z\004\005\000D\004\005\000R\004\006\000\007\004\001\000?\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000'\004\001\000\001\004\001\000\004\004\002\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000\007\004\001\000\027\004\001\000\037\004\001\000\001\004\001\000\004\004\002\000\007\004\001\000'\004\001\000\023\004\016\000\t\005.\000U\004\f\000\u026C\004\002\000\b\004\n\000\032\004\005\000K\004\225\0004\004 \005\007\000\001\004\004\000\n\005!\000\004\005\001\000\n\005\006\000X\004\b\000)\004\001\005\u0556\000\234\004\004\000Z\004\006\000\026\004\002\000\006\004\002\000&\004\002\000\006\004\002\000\b\004\001\000\001\004\001\000\001\004\001\000\001\004\001\000\037\004\002\0005\004\001\000\007\004\001\000\001\004\003\000\003\004\001\000\007\004\003\000\004\004\002\000\006\004\004\000\r\004\005\000\003\004\001\000\007\004\017\000\004\005\032\000\005\005\020\000\002\004)\000\006\005\017\000\001\004 \000\020\004 \000\r\005\004\000\001\005 \000\001\004\004\000\001\004\002\000\n\004\001\000\001\004\003\000\005\004\006\000\001\004\001\000\001\004\001\000\001\004\001\000\004\004\001\000\003\004\001\000\007\004&\000$\004\u0E81\000\003\004\031\000\t\004\006\005\001\000\005\004\002\000\003\004\006\000T\004\004\000\002\005\002\000\002\004\002\000^\004\006\000(\004\004\000^\004\021\000\030\004\u0248\000\u19B6\004J\000\u51A6\004Z\000\u048D\004\u0773\000\u2BA4\004\u215C\000\u012E\004\322\000\007\004\f\000\005\004\005\000\001\004\001\005\n\004\001\000\r\004\001\000\005\004\001\000\001\004\001\000\002\004\001\000\002\004\001\000l\004!\000\u016B\004\022\000@\004\002\0006\004(\000\f\004$\000\004\005\017\000\002\004\030\000\003\004\031\000\001\004\006\000\003\004\001\000\001\004\001\000\207\004\002\000\001\005\004\000\001\004\013\000\n\005\007\000\032\004\004\000\001\004\001\000\032\004\n\000Z\004\003\000\006\004\002\000\006\004\002\000\006\004\002\000\003\004\003\000\002\004\003\000\002\004\022\000\003\005\004\0");
    private static final int yy_rowMap[] = {
        0, 57, 114, 171, 228, 285, 285, 342, 399, 456, 
        513, 570, 627, 684, 741, 798, 285, 285, 855, 912, 
        969, 285, 285, 285, 285, 285, 285, 285, 285, 1026, 
        1083, 1140, 1197, 285, 285, 285, 1254, 1311, 1368, 1425, 
        1482, 285, 1539, 1596, 285, 1653, 285, 1710, 1767, 285, 
        1824, 285, 1881, 1938, 1995, 2052, 2109, 2166, 285, 285, 
        285, 285, 285, 285, 285, 285, 285, 285, 285, 285, 
        2223, 285, 285, 285, 285, 285, 2280, 2337, 2394, 285, 
        285, 2451, 285, 2508, 285, 285, 285, 285, 285, 285, 
        285, 285, 285, 2565, 2622, 285, 285, 285, 285, 285, 
        285, 285, 285, 285, 285, 285, 285, 285, 285, 285, 
        285, 285, 2679, 2736, 2793, 285, 285, 285, 285, 285, 
        285, 2850, 2907, 2964, 285, 3021, 285, 285, 285, 399, 
        3078, 399, 285, 399
    };
    private static final String yy_packed0 = "\001\006\001\007\001\b\001\007\001\t\001\006\001\n\001\013\002\t\001\013\001\f\001\t\001\r\001\006\001\013\001\016\b\t\001\017\001\020\001\021\001\022\001\023\002\t\001\024\002\t\001\025\001\026\001\027\001\030\001\031\001\032\001\033\001\034\001\035\001\036\001\037\001 \001!\001\"\001#\001$\001%\001&\001'\001(\002\t\001)\001*\001+\013)\001,\r)\001-\034)\001.\001/\0010\013.\0011\f.\0012\035.\032\007\0013\037\007\0014\00156\007:\000\001\007;\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t\006\000\0016\0017\0018\001\000\0016\0019\001:\002\000\0016\002\000\001:\002\000\001;\001\000\001<\001=\007\000\001<\001\000\001=\024\000\001;\007\000\002\013\002\000\001\013\0019\001:\002\000\001\013\002\000\001:\002\000\001;\001\000\001<\001=\007\000\001<\001\000\001=\024\000\001;\007\000\0029\002\000\0019\004\000\00196\000\001>\036\000\001?\035\000\001@\001A\001B\001C\001D\001E\001F\001G\023\000\001H%\000\001I\001J\021\000\001K8\000\001L\020\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\001\t\001M\005\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\004\t\001N\002\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\002\t\001O\004\t\023\000\002\t,\000\001P8\000\001Q\001R7\000\001S\001\000\001T6\000\001U8\000\001V\006\000\001W1\000\001X\007\000\001Y0\000\001Z\b\000\001[/\000\001\\\f\000\001)\002\000\013)\001\000\r)\001\000\034)\001\000\001*7\000\001]\001\000\004]\001^\003]\001_\003]\001`\001^\013]\001a\001b\001c\001d\001]\001e\002]\001f\024]\001g\001.\002\000\013.\001\000\f.\001\000\035.\001\000\001/7\000\001]\001\000\004]\001^\003]\001_\003]\001h\001^\013]\001i\001j\001k\001l\001]\001m\002]\001n\024]\001o\031\000\0014 \000\0014=\000\0016\0017\002\000\0016\0019\001:\002\000\0016\002\000\001:\005\000\001p\t\000\001p\034\000\0027\002\000\0017\0019\001:\002\000\0017\002\000\001:,\000\002q\001\000\002q\001\000\001q\002\000\001q\002\000\001q\002\000\001q\001\000\001q\b\000\002q\025\000\002q\006\000\0029\002\000\0019\001\000\001:\002\000\0019\002\000\001:\002\000\001;\001\000\001<\b\000\001<\026\000\001;\007\000\002r\002\000\001r\002\000\001s\001\000\001r%\000\001s\025\000\001t\001u\001v\001w\001x\001y%\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\002\t\001z\004\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001{\001\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001|\001\t\023\000\002\t,\000\001}\001~7\000\001\177\022\000\001_\003\000\001_\004\000\001_/\000\001\200\003\000\001\200\004\000\001\200/\000\002q\001\000\002q\001\000\001q\002\000\001q\002\000\001q\002\000\001q\001\000\001q\001\201\007\000\002q\001\201\024\000\002q\006\000\002r\002\000\001r\004\000\001r\005\000\001;\001\000\001<\b\000\001<\026\000\001;\007\000\002r\002\000\001r\004\000\001r-\000\007\t\001\000\001\202\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\001\203\007\t\004\000\007\t\023\000\002\t\004\000\007\t\001\000\001\t\002\000\001\t\001\000\b\t\004\000\005\t\001\204\001\t\023\000\002\t,\000\001\205\020\000\007\t\001\000\001\206\002\000\001\t\001\000\b\t\004\000\007\t\023\000\002\t";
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
        1, 1, 1, 1, 1, 1, 9, 9, 1, 1, 
        1, 9, 9, 9, 9, 9, 9, 9, 9, 1, 
        1, 1, 1, 9, 9, 9, 1, 1, 1, 1, 
        1, 9, 1, 1, 9, 1, 9, 1, 1, 9, 
        1, 9, 1, 1, 0, 0, 1, 0, 9, 9, 
        9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 
        0, 9, 9, 9, 9, 9, 1, 1, 1, 9, 
        9, 1, 9, 1, 9, 9, 9, 9, 9, 9, 
        9, 9, 9, 1, 1, 9, 9, 9, 9, 9, 
        9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 
        9, 9, 1, 1, 0, 9, 9, 9, 9, 9, 
        9, 1, 1, 1, 9, 1, 9, 9, 9, 1, 
        1, 1, 9, 1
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
    HashMap keywords;
    LinkedList subst;

}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DGSParser.java

package org.graphstream.stream.file.dgs;

import java.awt.Color;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.LinkedList;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.stream.SourceBase;
import org.graphstream.stream.file.FileSourceDGS;
import org.graphstream.util.parser.ParseException;
import org.graphstream.util.parser.Parser;

public class DGSParser
    implements Parser
{
    static final class Token extends Enum
    {

        public static Token[] values()
        {
            return (Token[])$VALUES.clone();
        }

        public static Token valueOf(String name)
        {
            return (Token)Enum.valueOf(org/graphstream/stream/file/dgs/DGSParser$Token, name);
        }

        public static final Token AN;
        public static final Token CN;
        public static final Token DN;
        public static final Token AE;
        public static final Token CE;
        public static final Token DE;
        public static final Token CG;
        public static final Token ST;
        public static final Token CL;
        public static final Token TF;
        public static final Token EOF;
        private static final Token $VALUES[];

        static 
        {
            AN = new Token("AN", 0);
            CN = new Token("CN", 1);
            DN = new Token("DN", 2);
            AE = new Token("AE", 3);
            CE = new Token("CE", 4);
            DE = new Token("DE", 5);
            CG = new Token("CG", 6);
            ST = new Token("ST", 7);
            CL = new Token("CL", 8);
            TF = new Token("TF", 9);
            EOF = new Token("EOF", 10);
            $VALUES = (new Token[] {
                AN, CN, DN, AE, CE, DE, CG, ST, CL, TF, 
                EOF
            });
        }

        private Token(String s, int i)
        {
            super(s, i);
        }
    }


    public DGSParser(FileSourceDGS dgs, Reader reader)
    {
        this.dgs = dgs;
        this.reader = reader;
        bufferCapacity = 0;
        buffer = new char[4096];
        pushback = new int[10];
        pushbackOffset = -1;
        sourceId = String.format("<DGS stream %x>", new Object[] {
            Long.valueOf(System.nanoTime())
        });
    }

    public void close()
        throws IOException
    {
        reader.close();
    }

    public void open()
        throws IOException, ParseException
    {
        header();
    }

    public void all()
        throws IOException, ParseException
    {
        header();
        while(next()) ;
    }

    protected int nextChar()
        throws IOException
    {
        if(pushbackOffset >= 0)
            return pushback[pushbackOffset--];
        if(bufferCapacity == 0 || bufferPosition >= bufferCapacity)
        {
            bufferCapacity = reader.read(buffer, 0, 4096);
            bufferPosition = 0;
        }
        if(bufferCapacity <= 0)
            return -1;
        int c = buffer[bufferPosition++];
        if(c == 13)
        {
            if(bufferPosition < bufferCapacity)
            {
                if(buffer[bufferPosition] == '\n')
                    bufferPosition++;
            } else
            {
                c = nextChar();
                if(c != 10)
                    pushback(c);
            }
            c = 10;
        }
        if(c == 10)
        {
            line++;
            column = 0;
        } else
        {
            column++;
        }
        return c;
    }

    protected void pushback(int c)
        throws IOException
    {
        if(c < 0)
            return;
        if(pushbackOffset + 1 >= pushback.length)
        {
            throw new IOException("pushback buffer overflow");
        } else
        {
            pushback[++pushbackOffset] = c;
            return;
        }
    }

    protected void skipLine()
        throws IOException
    {
        int c;
        while((c = nextChar()) != 10 && c >= 0) ;
    }

    protected void skipWhitespaces()
        throws IOException
    {
        int c;
        while((c = nextChar()) == 32 || c == 9) ;
        pushback(c);
    }

    protected void header()
        throws IOException, ParseException
    {
        int dgs[] = new int[6];
        for(int i = 0; i < 6; i++)
            dgs[i] = nextChar();

        if(dgs[0] != 68 || dgs[1] != 71 || dgs[2] != 83)
            throw parseException(String.format("bad magic header, 'DGS' expected, got '%c%c%c'", new Object[] {
                Integer.valueOf(dgs[0]), Integer.valueOf(dgs[1]), Integer.valueOf(dgs[2])
            }), new Object[0]);
        if(dgs[3] != 48 || dgs[4] != 48 || dgs[5] < 48 || dgs[5] > 53)
            throw parseException(String.format("bad version \"%c%c%c\"", new Object[] {
                Integer.valueOf(dgs[0]), Integer.valueOf(dgs[1]), Integer.valueOf(dgs[2])
            }), new Object[0]);
        if(nextChar() != 10)
        {
            throw parseException("end-of-line is missing", new Object[0]);
        } else
        {
            skipLine();
            return;
        }
    }

    public boolean next()
        throws IOException, ParseException
    {
        lastDirective = directive();
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[];

            static 
            {
                $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token = new int[Token.values().length];
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.AN.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.CN.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.DN.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.AE.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.CE.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.DE.ordinal()] = 6;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.CG.ordinal()] = 7;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.ST.ordinal()] = 8;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.CL.ordinal()] = 9;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.TF.ordinal()] = 10;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$stream$file$dgs$DGSParser$Token[Token.EOF.ordinal()] = 11;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        int c;
        switch(_cls1..SwitchMap.org.graphstream.stream.file.dgs.DGSParser.Token[lastDirective.ordinal()])
        {
        case 10: // '\n'
        default:
            break;

        case 1: // '\001'
        {
            String nodeId = id();
            dgs.sendNodeAdded(sourceId, nodeId);
            attributes(org.graphstream.stream.SourceBase.ElementType.NODE, nodeId);
            break;
        }

        case 2: // '\002'
        {
            String nodeId = id();
            attributes(org.graphstream.stream.SourceBase.ElementType.NODE, nodeId);
            break;
        }

        case 3: // '\003'
        {
            String nodeId = id();
            dgs.sendNodeRemoved(sourceId, nodeId);
            break;
        }

        case 4: // '\004'
        {
            String edgeId = id();
            String source = id();
            skipWhitespaces();
            c = nextChar();
            if(c != 60 && c != 62)
                pushback(c);
            String target = id();
            switch(c)
            {
            case 62: // '>'
                dgs.sendEdgeAdded(sourceId, edgeId, source, target, true);
                break;

            case 60: // '<'
                dgs.sendEdgeAdded(sourceId, edgeId, target, source, true);
                break;

            default:
                dgs.sendEdgeAdded(sourceId, edgeId, source, target, false);
                break;
            }
            attributes(org.graphstream.stream.SourceBase.ElementType.EDGE, edgeId);
            break;
        }

        case 5: // '\005'
        {
            String edgeId = id();
            attributes(org.graphstream.stream.SourceBase.ElementType.EDGE, edgeId);
            break;
        }

        case 6: // '\006'
        {
            String edgeId = id();
            dgs.sendEdgeRemoved(sourceId, edgeId);
            break;
        }

        case 7: // '\007'
        {
            attributes(org.graphstream.stream.SourceBase.ElementType.GRAPH, null);
            break;
        }

        case 8: // '\b'
        {
            double step = Double.valueOf(id()).doubleValue();
            dgs.sendStepBegins(sourceId, step);
            break;
        }

        case 9: // '\t'
        {
            dgs.sendGraphCleared(sourceId);
            break;
        }

        case 11: // '\013'
        {
            return false;
        }
        }
        skipWhitespaces();
        c = nextChar();
        if(c == 35)
        {
            skipLine();
            return true;
        }
        if(c < 0)
            return false;
        if(c != 10)
            throw parseException("eol expected, got '%c'", new Object[] {
                Integer.valueOf(c)
            });
        else
            return true;
    }

    public boolean nextStep()
        throws IOException, ParseException
    {
        boolean r;
        Token next;
        do
        {
            r = next();
            next = directive();
            if(next != Token.EOF)
            {
                pushback(next.name().charAt(1));
                pushback(next.name().charAt(0));
            }
        } while(next != Token.ST && next != Token.EOF);
        return r;
    }

    protected void attributes(org.graphstream.stream.SourceBase.ElementType type, String id)
        throws IOException, ParseException
    {
        skipWhitespaces();
        int c;
        while((c = nextChar()) != 10 && c != 35 && c >= 0) 
        {
            pushback(c);
            attribute(type, id);
            skipWhitespaces();
        }
        pushback(c);
    }

    protected void attribute(org.graphstream.stream.SourceBase.ElementType type, String elementId)
        throws IOException, ParseException
    {
        Object value = null;
        org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent ch = org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.CHANGE;
        skipWhitespaces();
        int c = nextChar();
        if(c == 43)
            ch = org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.ADD;
        else
        if(c == 45)
            ch = org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE;
        else
            pushback(c);
        String key = id();
        if(key == null)
            throw parseException("attribute key expected", new Object[0]);
        if(ch != org.graphstream.graph.implementations.AbstractElement.AttributeChangeEvent.REMOVE)
        {
            skipWhitespaces();
            c = nextChar();
            if(c == 61 || c == 58)
            {
                skipWhitespaces();
                value = value(true);
            } else
            {
                value = Boolean.TRUE;
                pushback(c);
            }
        }
        dgs.sendAttributeChangedEvent(sourceId, elementId, type, key, ch, null, value);
    }

    protected Object value(boolean array)
        throws IOException, ParseException
    {
        LinkedList l = null;
        int c;
        Object o;
        do
        {
            skipWhitespaces();
            c = nextChar();
            pushback(c);
            switch(c)
            {
            case 34: // '"'
            case 39: // '\''
                o = string();
                break;

            case 35: // '#'
                o = color();
                break;

            case 123: // '{'
                nextChar();
                skipWhitespaces();
                o = value(true);
                skipWhitespaces();
                if(nextChar() != 125)
                    throw parseException("'%c' expected", new Object[] {
                        Integer.valueOf(125)
                    });
                if(!o.getClass().isArray())
                    o = ((Object) (new Object[] {
                        o
                    }));
                break;

            case 91: // '['
                o = map();
                break;

            default:
                String word = id();
                if(word == null)
                    throw parseException("missing value", new Object[0]);
                if(c >= 48 && c <= 57 || c == 45)
                {
                    try
                    {
                        if(word.indexOf('.') > 0)
                        {
                            o = Double.valueOf(word);
                            break;
                        }
                        try
                        {
                            o = Integer.valueOf(word);
                        }
                        catch(NumberFormatException e)
                        {
                            o = Long.valueOf(word);
                        }
                    }
                    catch(NumberFormatException e)
                    {
                        throw parseException("invalid number format '%s'", new Object[] {
                            word
                        });
                    }
                    break;
                }
                if(word.equalsIgnoreCase("true"))
                {
                    o = Boolean.TRUE;
                    break;
                }
                if(word.equalsIgnoreCase("false"))
                    o = Boolean.FALSE;
                else
                    o = word;
                break;
            }
            c = nextChar();
            if(l == null && array && c == 44)
            {
                l = new LinkedList();
                l.add(o);
            } else
            if(l != null)
                l.add(o);
        } while(array && c == 44);
        pushback(c);
        if(l == null)
            return o;
        else
            return ((Object) (l.toArray()));
    }

    protected Color color()
        throws IOException, ParseException
    {
        StringBuilder hexa = new StringBuilder();
        int c = nextChar();
        if(c != 35)
            throw parseException("'#' expected", new Object[0]);
        for(int i = 0; i < 6; i++)
        {
            c = nextChar();
            if(c >= 0 && c <= 57 || c >= 97 && c <= 102 || c >= 65 && c <= 70)
                hexa.appendCodePoint(c);
            else
                throw parseException("hexadecimal value expected", new Object[0]);
        }

        int r = Integer.parseInt(hexa.substring(0, 2), 16);
        int g = Integer.parseInt(hexa.substring(2, 4), 16);
        int b = Integer.parseInt(hexa.substring(4, 6), 16);
        c = nextChar();
        int a;
        if(c >= 48 && c <= 57 || c >= 97 && c <= 102 || c >= 65 && c <= 70)
        {
            hexa.appendCodePoint(c);
            c = nextChar();
            if(c >= 0 && c <= 57 || c >= 97 && c <= 102 || c >= 65 && c <= 70)
                hexa.appendCodePoint(c);
            else
                throw parseException("hexadecimal value expected", new Object[0]);
            a = Integer.parseInt(hexa.substring(6, 8), 16);
        } else
        {
            a = 255;
            pushback(c);
        }
        return new Color(r, g, b, a);
    }

    protected Object array()
        throws IOException, ParseException
    {
        LinkedList array = new LinkedList();
        int c = nextChar();
        if(c != 123)
            throw parseException("'%c' expected", new Object[] {
                Integer.valueOf(123)
            });
        skipWhitespaces();
        c = nextChar();
        do
        {
            if(c == 125)
                break;
            pushback(c);
            array.add(value(false));
            skipWhitespaces();
            c = nextChar();
            if(c != 125 && c != 44)
                throw parseException("'%c' or ',' expected, got '%c'", new Object[] {
                    Integer.valueOf(125), Integer.valueOf(c)
                });
            if(c == 44)
            {
                skipWhitespaces();
                c = nextChar();
            }
        } while(true);
        if(c != 125)
            throw parseException("'%c' expected", new Object[] {
                Integer.valueOf(125)
            });
        else
            return ((Object) (array.toArray()));
    }

    protected Object map()
        throws IOException, ParseException
    {
        HashMap map = new HashMap();
        int c = nextChar();
        if(c != 91)
            throw parseException("'%c' expected", new Object[] {
                Integer.valueOf(91)
            });
        c = nextChar();
        do
        {
            if(c == 93)
                break;
            pushback(c);
            String key = id();
            if(key == null)
                throw parseException("id expected here, '%c'", new Object[] {
                    Integer.valueOf(c)
                });
            skipWhitespaces();
            c = nextChar();
            Object value;
            if(c == 61 || c == 58)
            {
                skipWhitespaces();
                value = value(false);
            } else
            {
                value = Boolean.TRUE;
                pushback(c);
            }
            map.put(key, value);
            skipWhitespaces();
            c = nextChar();
            if(c != 93 && c != 44)
                throw parseException("'%c' or ',' expected, got '%c'", new Object[] {
                    Integer.valueOf(93), Integer.valueOf(c)
                });
            if(c == 44)
            {
                skipWhitespaces();
                c = nextChar();
            }
        } while(true);
        if(c != 93)
            throw parseException("'%c' expected", new Object[] {
                Integer.valueOf(93)
            });
        else
            return map;
    }

    protected Token directive()
        throws IOException, ParseException
    {
        int c1;
        do
        {
            c1 = nextChar();
            if(c1 == 35)
                skipLine();
            if(c1 < 0)
                return Token.EOF;
        } while(c1 == 35 || c1 == 10);
        int c2 = nextChar();
        if(c1 >= 65 && c1 <= 90)
            c1 += 32;
        if(c2 >= 65 && c2 <= 90)
            c2 += 32;
        switch(c1)
        {
        default:
            break;

        case 97: // 'a'
            if(c2 == 110)
                return Token.AN;
            if(c2 == 101)
                return Token.AE;
            break;

        case 99: // 'c'
            switch(c2)
            {
            case 110: // 'n'
                return Token.CN;

            case 101: // 'e'
                return Token.CE;

            case 103: // 'g'
                return Token.CG;

            case 108: // 'l'
                return Token.CL;
            }
            break;

        case 100: // 'd'
            if(c2 == 110)
                return Token.DN;
            if(c2 == 101)
                return Token.DE;
            break;

        case 115: // 's'
            if(c2 == 116)
                return Token.ST;
            break;

        case 116: // 't'
            if(c1 == 102)
                return Token.TF;
            break;
        }
        throw parseException("unknown directive '%c%c'", new Object[] {
            Integer.valueOf(c1), Integer.valueOf(c2)
        });
    }

    protected String string()
        throws IOException, ParseException
    {
        boolean slash = false;
        StringBuilder builder = new StringBuilder();
        int c = nextChar();
        if(c != 34 && c != 39)
            throw parseException("string expected", new Object[0]);
        int s = c;
        do
        {
            if((c = nextChar()) == s && !slash)
                break;
            if(slash && c != s)
                builder.append("\\");
            slash = c == 92;
            if(!slash)
            {
                if(!Character.isValidCodePoint(c))
                    throw parseException("invalid code-point 0x%X", new Object[] {
                        Integer.valueOf(c)
                    });
                builder.appendCodePoint(c);
            }
        } while(true);
        return builder.toString();
    }

    protected String id()
        throws IOException, ParseException
    {
        StringBuilder builder = new StringBuilder();
        skipWhitespaces();
        int c = nextChar();
        pushback(c);
        if(c == 34 || c == 39)
            return string();
        boolean stop = false;
        do
        {
            if(stop)
                break;
            c = nextChar();
            switch(Character.getType(c))
            {
            case 20: // '\024'
                if(c != 45)
                    stop = true;
                break;

            case 25: // '\031'
                if(c != 43)
                    stop = true;
                break;

            case 23: // '\027'
                if(c != 95)
                    stop = true;
                break;

            case 24: // '\030'
                if(c != 46)
                    stop = true;
                break;

            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 16: // '\020'
            case 17: // '\021'
            case 18: // '\022'
            case 19: // '\023'
            case 21: // '\025'
            case 22: // '\026'
            default:
                stop = true;
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 9: // '\t'
                break;
            }
            if(!stop)
                builder.appendCodePoint(c);
        } while(true);
        pushback(c);
        if(builder.length() == 0)
            return null;
        else
            return builder.toString();
    }

    protected transient ParseException parseException(String message, Object args[])
    {
        return new ParseException(String.format(String.format("parse error at (%d;%d) : %s", new Object[] {
            Integer.valueOf(line), Integer.valueOf(column), message
        }), args));
    }

    protected static final int BUFFER_SIZE = 4096;
    public static final int ARRAY_OPEN = 123;
    public static final int ARRAY_CLOSE = 125;
    public static final int MAP_OPEN = 91;
    public static final int MAP_CLOSE = 93;
    Reader reader;
    int line;
    int column;
    int bufferCapacity;
    int bufferPosition;
    char buffer[];
    int pushback[];
    int pushbackOffset;
    FileSourceDGS dgs;
    String sourceId;
    Token lastDirective;
}

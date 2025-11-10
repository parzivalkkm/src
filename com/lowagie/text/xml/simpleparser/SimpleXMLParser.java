// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.simpleparser;

import java.io.*;
import java.util.HashMap;
import java.util.Stack;

// Referenced classes of package com.lowagie.text.xml.simpleparser:
//            SimpleXMLDocHandler, EntitiesToUnicode, SimpleXMLDocHandlerComment, IanaEncodings

public final class SimpleXMLParser
{

    private SimpleXMLParser(SimpleXMLDocHandler simplexmldochandler, SimpleXMLDocHandlerComment simplexmldochandlercomment, boolean flag)
    {
        character = 0;
        previousCharacter = -1;
        lines = 1;
        columns = 0;
        eol = false;
        nowhite = false;
        text = new StringBuffer();
        entity = new StringBuffer();
        tag = null;
        attributes = null;
        nested = 0;
        quoteCharacter = 34;
        attributekey = null;
        attributevalue = null;
        doc = simplexmldochandler;
        comment = simplexmldochandlercomment;
        html = flag;
        stack = new Stack();
        state = flag ? 1 : 0;
    }

    private void go(Reader reader)
        throws IOException
    {
        BufferedReader bufferedreader;
        if(reader instanceof BufferedReader)
            bufferedreader = (BufferedReader)reader;
        else
            bufferedreader = new BufferedReader(reader);
        doc.startDocument();
        do
        {
            if(previousCharacter == -1)
            {
                character = bufferedreader.read();
            } else
            {
                character = previousCharacter;
                previousCharacter = -1;
            }
            if(character == -1)
            {
                if(html)
                {
                    if(html && state == 1)
                        flush();
                    doc.endDocument();
                } else
                {
                    throwException("Missing end tag");
                }
                return;
            }
            if(character == 10 && eol)
            {
                eol = false;
            } else
            {
                if(eol)
                    eol = false;
                else
                if(character == 10)
                {
                    lines++;
                    columns = 0;
                } else
                if(character == 13)
                {
                    eol = true;
                    character = 10;
                    lines++;
                    columns = 0;
                } else
                {
                    columns++;
                }
                switch(state)
                {
                default:
                    break;

                case 0: // '\0'
                    if(character == 60)
                    {
                        saveState(1);
                        state = 2;
                    }
                    break;

                case 1: // '\001'
                    if(character == 60)
                    {
                        flush();
                        saveState(state);
                        state = 2;
                    } else
                    if(character == 38)
                    {
                        saveState(state);
                        entity.setLength(0);
                        state = 10;
                    } else
                    if(Character.isWhitespace((char)character))
                    {
                        if(nowhite)
                            text.append((char)character);
                        nowhite = false;
                    } else
                    {
                        text.append((char)character);
                        nowhite = true;
                    }
                    break;

                case 2: // '\002'
                    initTag();
                    if(character == 47)
                        state = 5;
                    else
                    if(character == 63)
                    {
                        restoreState();
                        state = 9;
                    } else
                    {
                        text.append((char)character);
                        state = 3;
                    }
                    break;

                case 3: // '\003'
                    if(character == 62)
                    {
                        doTag();
                        processTag(true);
                        initTag();
                        state = restoreState();
                    } else
                    if(character == 47)
                        state = 6;
                    else
                    if(character == 45 && text.toString().equals("!-"))
                    {
                        flush();
                        state = 8;
                    } else
                    if(character == 91 && text.toString().equals("![CDATA"))
                    {
                        flush();
                        state = 7;
                    } else
                    if(character == 69 && text.toString().equals("!DOCTYP"))
                    {
                        flush();
                        state = 9;
                    } else
                    if(Character.isWhitespace((char)character))
                    {
                        doTag();
                        state = 4;
                    } else
                    {
                        text.append((char)character);
                    }
                    break;

                case 4: // '\004'
                    if(character == 62)
                    {
                        processTag(true);
                        initTag();
                        state = restoreState();
                        break;
                    }
                    if(character == 47)
                    {
                        state = 6;
                        break;
                    }
                    if(!Character.isWhitespace((char)character))
                    {
                        text.append((char)character);
                        state = 12;
                    }
                    break;

                case 5: // '\005'
                    if(character == 62)
                    {
                        doTag();
                        processTag(false);
                        if(!html && nested == 0)
                            return;
                        state = restoreState();
                        break;
                    }
                    if(!Character.isWhitespace((char)character))
                        text.append((char)character);
                    break;

                case 6: // '\006'
                    if(character != 62)
                        throwException("Expected > for tag: <" + tag + "/>");
                    doTag();
                    processTag(true);
                    processTag(false);
                    initTag();
                    if(!html && nested == 0)
                    {
                        doc.endDocument();
                        return;
                    }
                    state = restoreState();
                    break;

                case 7: // '\007'
                    if(character == 62 && text.toString().endsWith("]]"))
                    {
                        text.setLength(text.length() - 2);
                        flush();
                        state = restoreState();
                    } else
                    {
                        text.append((char)character);
                    }
                    break;

                case 8: // '\b'
                    if(character == 62 && text.toString().endsWith("--"))
                    {
                        text.setLength(text.length() - 2);
                        flush();
                        state = restoreState();
                    } else
                    {
                        text.append((char)character);
                    }
                    break;

                case 9: // '\t'
                    if(character != 62)
                        break;
                    state = restoreState();
                    if(state == 1)
                        state = 0;
                    break;

                case 10: // '\n'
                    if(character == 59)
                    {
                        state = restoreState();
                        String s = entity.toString();
                        entity.setLength(0);
                        char c = EntitiesToUnicode.decodeEntity(s);
                        if(c == 0)
                            text.append('&').append(s).append(';');
                        else
                            text.append(c);
                    } else
                    if(character != 35 && (character < 48 || character > 57) && (character < 97 || character > 122) && (character < 65 || character > 90) || entity.length() >= 7)
                    {
                        state = restoreState();
                        previousCharacter = character;
                        text.append('&').append(entity.toString());
                        entity.setLength(0);
                    } else
                    {
                        entity.append((char)character);
                    }
                    break;

                case 11: // '\013'
                    if(html && quoteCharacter == 32 && character == 62)
                    {
                        flush();
                        processTag(true);
                        initTag();
                        state = restoreState();
                    } else
                    if(html && quoteCharacter == 32 && Character.isWhitespace((char)character))
                    {
                        flush();
                        state = 4;
                    } else
                    if(html && quoteCharacter == 32)
                        text.append((char)character);
                    else
                    if(character == quoteCharacter)
                    {
                        flush();
                        state = 4;
                    } else
                    if(" \r\n\t".indexOf(character) >= 0)
                        text.append(' ');
                    else
                    if(character == 38)
                    {
                        saveState(state);
                        state = 10;
                        entity.setLength(0);
                    } else
                    {
                        text.append((char)character);
                    }
                    break;

                case 12: // '\f'
                    if(Character.isWhitespace((char)character))
                    {
                        flush();
                        state = 13;
                    } else
                    if(character == 61)
                    {
                        flush();
                        state = 14;
                    } else
                    if(html && character == 62)
                    {
                        text.setLength(0);
                        processTag(true);
                        initTag();
                        state = restoreState();
                    } else
                    {
                        text.append((char)character);
                    }
                    break;

                case 13: // '\r'
                    if(character == 61)
                    {
                        state = 14;
                        break;
                    }
                    if(!Character.isWhitespace((char)character))
                        if(html && character == 62)
                        {
                            text.setLength(0);
                            processTag(true);
                            initTag();
                            state = restoreState();
                        } else
                        if(html && character == 47)
                        {
                            flush();
                            state = 6;
                        } else
                        if(html)
                        {
                            flush();
                            text.append((char)character);
                            state = 12;
                        } else
                        {
                            throwException("Error in attribute processing.");
                        }
                    break;

                case 14: // '\016'
                    if(character == 34 || character == 39)
                    {
                        quoteCharacter = character;
                        state = 11;
                        break;
                    }
                    if(!Character.isWhitespace((char)character))
                        if(html && character == 62)
                        {
                            flush();
                            processTag(true);
                            initTag();
                            state = restoreState();
                        } else
                        if(html)
                        {
                            text.append((char)character);
                            quoteCharacter = 32;
                            state = 11;
                        } else
                        {
                            throwException("Error in attribute processing");
                        }
                    break;
                }
            }
        } while(true);
    }

    private int restoreState()
    {
        if(!stack.empty())
            return ((Integer)stack.pop()).intValue();
        else
            return 0;
    }

    private void saveState(int i)
    {
        stack.push(new Integer(i));
    }

    private void flush()
    {
        switch(state)
        {
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 9: // '\t'
        case 10: // '\n'
        case 13: // '\r'
        default:
            break;

        case 1: // '\001'
        case 7: // '\007'
            if(text.length() > 0)
                doc.text(text.toString());
            break;

        case 8: // '\b'
            if(comment != null)
                comment.comment(text.toString());
            break;

        case 12: // '\f'
            attributekey = text.toString();
            if(html)
                attributekey = attributekey.toLowerCase();
            break;

        case 11: // '\013'
        case 14: // '\016'
            attributevalue = text.toString();
            attributes.put(attributekey, attributevalue);
            break;
        }
        text.setLength(0);
    }

    private void initTag()
    {
        tag = null;
        attributes = new HashMap();
    }

    private void doTag()
    {
        if(tag == null)
            tag = text.toString();
        if(html)
            tag = tag.toLowerCase();
        text.setLength(0);
    }

    private void processTag(boolean flag)
    {
        if(flag)
        {
            nested++;
            doc.startElement(tag, attributes);
        } else
        {
            nested--;
            doc.endElement(tag);
        }
    }

    private void throwException(String s)
        throws IOException
    {
        throw new IOException(s + " near line " + lines + ", column " + columns);
    }

    public static void parse(SimpleXMLDocHandler simplexmldochandler, SimpleXMLDocHandlerComment simplexmldochandlercomment, Reader reader, boolean flag)
        throws IOException
    {
        SimpleXMLParser simplexmlparser = new SimpleXMLParser(simplexmldochandler, simplexmldochandlercomment, flag);
        simplexmlparser.go(reader);
    }

    public static void parse(SimpleXMLDocHandler simplexmldochandler, InputStream inputstream)
        throws IOException
    {
        byte abyte0[] = new byte[4];
        int i = inputstream.read(abyte0);
        if(i != 4)
            throw new IOException("Insufficient length.");
        String s = getEncodingName(abyte0);
        String s1 = null;
        if(s.equals("UTF-8"))
        {
            StringBuffer stringbuffer = new StringBuffer();
            int j;
            while((j = inputstream.read()) != -1 && j != 62) 
                stringbuffer.append((char)j);
            s1 = stringbuffer.toString();
        } else
        if(s.equals("CP037"))
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            int k;
            while((k = inputstream.read()) != -1 && k != 110) 
                bytearrayoutputstream.write(k);
            s1 = new String(bytearrayoutputstream.toByteArray(), "CP037");
        }
        if(s1 != null)
        {
            s1 = getDeclaredEncoding(s1);
            if(s1 != null)
                s = s1;
        }
        parse(simplexmldochandler, ((Reader) (new InputStreamReader(inputstream, IanaEncodings.getJavaEncoding(s)))));
    }

    private static String getDeclaredEncoding(String s)
    {
        if(s == null)
            return null;
        int i = s.indexOf("encoding");
        if(i < 0)
            return null;
        int j = s.indexOf('"', i);
        int k = s.indexOf('\'', i);
        if(j == k)
            return null;
        if(j < 0 && k > 0 || k > 0 && k < j)
        {
            int l = s.indexOf('\'', k + 1);
            if(l < 0)
                return null;
            else
                return s.substring(k + 1, l);
        }
        if(k < 0 && j > 0 || j > 0 && j < k)
        {
            int i1 = s.indexOf('"', j + 1);
            if(i1 < 0)
                return null;
            else
                return s.substring(j + 1, i1);
        } else
        {
            return null;
        }
    }

    public static void parse(SimpleXMLDocHandler simplexmldochandler, Reader reader)
        throws IOException
    {
        parse(simplexmldochandler, null, reader, false);
    }

    public static String escapeXML(String s, boolean flag)
    {
        char ac[] = s.toCharArray();
        int i = ac.length;
        StringBuffer stringbuffer = new StringBuffer();
        for(int j = 0; j < i; j++)
        {
            int k = ac[j];
            switch(k)
            {
            case 60: // '<'
                stringbuffer.append("&lt;");
                break;

            case 62: // '>'
                stringbuffer.append("&gt;");
                break;

            case 38: // '&'
                stringbuffer.append("&amp;");
                break;

            case 34: // '"'
                stringbuffer.append("&quot;");
                break;

            case 39: // '\''
                stringbuffer.append("&apos;");
                break;

            default:
                if(flag && k > 127)
                    stringbuffer.append("&#").append(k).append(';');
                else
                    stringbuffer.append((char)k);
                break;
            }
        }

        return stringbuffer.toString();
    }

    private static String getEncodingName(byte abyte0[])
    {
        int i = abyte0[0] & 0xff;
        int j = abyte0[1] & 0xff;
        if(i == 254 && j == 255)
            return "UTF-16BE";
        if(i == 255 && j == 254)
            return "UTF-16LE";
        int k = abyte0[2] & 0xff;
        if(i == 239 && j == 187 && k == 191)
            return "UTF-8";
        int l = abyte0[3] & 0xff;
        if(i == 0 && j == 0 && k == 0 && l == 60)
            return "ISO-10646-UCS-4";
        if(i == 60 && j == 0 && k == 0 && l == 0)
            return "ISO-10646-UCS-4";
        if(i == 0 && j == 0 && k == 60 && l == 0)
            return "ISO-10646-UCS-4";
        if(i == 0 && j == 60 && k == 0 && l == 0)
            return "ISO-10646-UCS-4";
        if(i == 0 && j == 60 && k == 0 && l == 63)
            return "UTF-16BE";
        if(i == 60 && j == 0 && k == 63 && l == 0)
            return "UTF-16LE";
        if(i == 76 && j == 111 && k == 167 && l == 148)
            return "CP037";
        else
            return "UTF-8";
    }

    private static final int UNKNOWN = 0;
    private static final int TEXT = 1;
    private static final int TAG_ENCOUNTERED = 2;
    private static final int EXAMIN_TAG = 3;
    private static final int TAG_EXAMINED = 4;
    private static final int IN_CLOSETAG = 5;
    private static final int SINGLE_TAG = 6;
    private static final int CDATA = 7;
    private static final int COMMENT = 8;
    private static final int PI = 9;
    private static final int ENTITY = 10;
    private static final int QUOTE = 11;
    private static final int ATTRIBUTE_KEY = 12;
    private static final int ATTRIBUTE_EQUAL = 13;
    private static final int ATTRIBUTE_VALUE = 14;
    Stack stack;
    int character;
    int previousCharacter;
    int lines;
    int columns;
    boolean eol;
    boolean nowhite;
    int state;
    boolean html;
    StringBuffer text;
    StringBuffer entity;
    String tag;
    HashMap attributes;
    SimpleXMLDocHandler doc;
    SimpleXMLDocHandlerComment comment;
    int nested;
    int quoteCharacter;
    String attributekey;
    String attributevalue;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.fonts.cmaps;

import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.fonts.cmaps:
//            CMap, CodespaceRange

public class CMapParser
{
    private class Operator
    {

        private String op;


        private Operator(String s)
        {
            super();
            op = s;
        }

    }

    private class LiteralName
    {

        private String name;


        private LiteralName(String s)
        {
            super();
            name = s;
        }

    }


    public CMapParser()
    {
        tokenParserByteBuffer = new byte[512];
    }

    public CMap parse(InputStream inputstream)
        throws IOException
    {
        PushbackInputStream pushbackinputstream = new PushbackInputStream(inputstream);
        CMap cmap = new CMap();
        Object obj = null;
label0:
        for(Object obj1 = null; (obj1 = parseNextToken(pushbackinputstream)) != null; obj = obj1)
        {
            if(!(obj1 instanceof Operator))
                continue;
            Operator operator = (Operator)obj1;
            if(operator.op.equals("begincodespacerange"))
            {
                Number number = (Number)obj;
                for(int i = 0; i < number.intValue(); i++)
                {
                    byte abyte0[] = (byte[])parseNextToken(pushbackinputstream);
                    byte abyte3[] = (byte[])parseNextToken(pushbackinputstream);
                    CodespaceRange codespacerange = new CodespaceRange();
                    codespacerange.setStart(abyte0);
                    codespacerange.setEnd(abyte3);
                    cmap.addCodespaceRange(codespacerange);
                }

                continue;
            }
            if(operator.op.equals("beginbfchar"))
            {
                Number number1 = (Number)obj;
                int j = 0;
                do
                {
                    if(j >= number1.intValue())
                        continue label0;
                    byte abyte1[] = (byte[])parseNextToken(pushbackinputstream);
                    Object obj2 = parseNextToken(pushbackinputstream);
                    if(obj2 instanceof byte[])
                    {
                        byte abyte5[] = (byte[])obj2;
                        String s = createStringFromBytes(abyte5);
                        cmap.addMapping(abyte1, s);
                    } else
                    if(obj2 instanceof LiteralName)
                        cmap.addMapping(abyte1, ((LiteralName)obj2).name);
                    else
                        throw new IOException("Error parsing CMap beginbfchar, expected{COSString or COSName} and not " + obj2);
                    j++;
                } while(true);
            }
            if(!operator.op.equals("beginbfrange"))
                continue;
            Number number2 = (Number)obj;
            int k = 0;
            do
            {
                if(k >= number2.intValue())
                    continue label0;
                byte abyte2[] = (byte[])parseNextToken(pushbackinputstream);
                byte abyte4[] = (byte[])parseNextToken(pushbackinputstream);
                Object obj3 = parseNextToken(pushbackinputstream);
                List list = null;
                byte abyte6[] = null;
                if(obj3 instanceof List)
                {
                    list = (List)obj3;
                    abyte6 = (byte[])list.get(0);
                } else
                {
                    abyte6 = (byte[])obj3;
                }
                Object obj4 = null;
                int l = 0;
                boolean flag = false;
                do
                {
                    if(flag)
                        break;
                    if(compare(abyte2, abyte4) >= 0)
                        flag = true;
                    String s1 = createStringFromBytes(abyte6);
                    cmap.addMapping(abyte2, s1);
                    increment(abyte2);
                    if(list == null)
                        increment(abyte6);
                    else
                    if(++l < list.size())
                        abyte6 = (byte[])list.get(l);
                } while(true);
                k++;
            } while(true);
        }

        return cmap;
    }

    private Object parseNextToken(PushbackInputStream pushbackinputstream)
        throws IOException
    {
        Object obj = null;
        int i;
        for(i = pushbackinputstream.read(); i == 9 || i == 32 || i == 13 || i == 10; i = pushbackinputstream.read());
        switch(i)
        {
        case -1: 
            break;

        case 37: // '%'
            StringBuffer stringbuffer = new StringBuffer();
            stringbuffer.append((char)i);
            readUntilEndOfLine(pushbackinputstream, stringbuffer);
            obj = stringbuffer.toString();
            break;

        case 40: // '('
            StringBuffer stringbuffer1 = new StringBuffer();
            for(int i1 = pushbackinputstream.read(); i1 != -1 && i1 != 41; i1 = pushbackinputstream.read())
                stringbuffer1.append((char)i1);

            obj = stringbuffer1.toString();
            break;

        case 62: // '>'
            int k = pushbackinputstream.read();
            if(k == 62)
                obj = ">>";
            else
                throw new IOException("Error: expected the end of a dictionary.");
            break;

        case 93: // ']'
            obj = "]";
            break;

        case 91: // '['
            ArrayList arraylist = new ArrayList();
            for(Object obj1 = parseNextToken(pushbackinputstream); obj1 != "]"; obj1 = parseNextToken(pushbackinputstream))
                arraylist.add(obj1);

            obj = arraylist;
            break;

        case 60: // '<'
            int l = pushbackinputstream.read();
            if(l == 60)
            {
                HashMap hashmap = new HashMap();
                for(Object obj2 = parseNextToken(pushbackinputstream); (obj2 instanceof LiteralName) && obj2 != ">>"; obj2 = parseNextToken(pushbackinputstream))
                {
                    Object obj3 = parseNextToken(pushbackinputstream);
                    hashmap.put(((LiteralName)obj2).name, obj3);
                }

                obj = hashmap;
                break;
            }
            byte byte0 = 16;
            int k1 = -1;
            for(; l != -1 && l != 62; l = pushbackinputstream.read())
            {
                int l1 = 0;
                if(l >= 48 && l <= 57)
                    l1 = l - 48;
                else
                if(l >= 65 && l <= 70)
                    l1 = (10 + l) - 65;
                else
                if(l >= 97 && l <= 102)
                    l1 = (10 + l) - 97;
                else
                    throw new IOException("Error: expected hex character and not " + (char)l + ":" + l);
                l1 *= byte0;
                if(byte0 == 16)
                {
                    k1++;
                    tokenParserByteBuffer[k1] = 0;
                    byte0 = 1;
                } else
                {
                    byte0 = 16;
                }
                tokenParserByteBuffer[k1] += l1;
            }

            byte abyte0[] = new byte[k1 + 1];
            System.arraycopy(tokenParserByteBuffer, 0, abyte0, 0, k1 + 1);
            obj = abyte0;
            break;

        case 47: // '/'
            StringBuffer stringbuffer2 = new StringBuffer();
            for(int j1 = pushbackinputstream.read(); !isWhitespaceOrEOF(j1); j1 = pushbackinputstream.read())
                stringbuffer2.append((char)j1);

            obj = new LiteralName(stringbuffer2.toString());
            break;

        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
            StringBuffer stringbuffer3 = new StringBuffer();
            stringbuffer3.append((char)i);
            for(i = pushbackinputstream.read(); !isWhitespaceOrEOF(i) && (Character.isDigit((char)i) || i == 46); i = pushbackinputstream.read())
                stringbuffer3.append((char)i);

            pushbackinputstream.unread(i);
            String s = stringbuffer3.toString();
            if(s.indexOf('.') >= 0)
                obj = new Double(s);
            else
                obj = new Integer(stringbuffer3.toString());
            break;

        default:
            StringBuffer stringbuffer4 = new StringBuffer();
            stringbuffer4.append((char)i);
            for(int j = pushbackinputstream.read(); !isWhitespaceOrEOF(j); j = pushbackinputstream.read())
                stringbuffer4.append((char)j);

            obj = new Operator(stringbuffer4.toString());
            break;
        }
        return obj;
    }

    private void readUntilEndOfLine(InputStream inputstream, StringBuffer stringbuffer)
        throws IOException
    {
        for(int i = inputstream.read(); i != -1 && i != 13 && i != 13; i = inputstream.read())
            stringbuffer.append((char)i);

    }

    private boolean isWhitespaceOrEOF(int i)
    {
        return i == -1 || i == 32 || i == 13 || i == 10;
    }

    private void increment(byte abyte0[])
    {
        increment(abyte0, abyte0.length - 1);
    }

    private void increment(byte abyte0[], int i)
    {
        if(i > 0 && (abyte0[i] + 256) % 256 == 255)
        {
            abyte0[i] = 0;
            increment(abyte0, i - 1);
        } else
        {
            abyte0[i] = (byte)(abyte0[i] + 1);
        }
    }

    private String createStringFromBytes(byte abyte0[])
        throws IOException
    {
        String s = null;
        if(abyte0.length == 1)
            s = new String(abyte0);
        else
            s = new String(abyte0, "UTF-16BE");
        return s;
    }

    private int compare(byte abyte0[], byte abyte1[])
    {
        byte byte0 = 1;
        boolean flag = false;
        for(int i = 0; i < abyte0.length && !flag; i++)
        {
            if(abyte0[i] == abyte1[i])
                continue;
            if((abyte0[i] + 256) % 256 < (abyte1[i] + 256) % 256)
            {
                flag = true;
                byte0 = -1;
            } else
            {
                flag = true;
                byte0 = 1;
            }
        }

        return byte0;
    }

    public static void main(String args[])
        throws Exception
    {
        if(args.length != 1)
        {
            System.err.println("usage: java org.pdfbox.cmapparser.CMapParser <CMAP File>");
            System.exit(-1);
        }
        CMapParser cmapparser = new CMapParser();
        CMap cmap = cmapparser.parse(new FileInputStream(args[0]));
        System.out.println("Result:" + cmap);
    }

    private static final String BEGIN_CODESPACE_RANGE = "begincodespacerange";
    private static final String BEGIN_BASE_FONT_CHAR = "beginbfchar";
    private static final String BEGIN_BASE_FONT_RANGE = "beginbfrange";
    private static final String MARK_END_OF_DICTIONARY = ">>";
    private static final String MARK_END_OF_ARRAY = "]";
    private byte tokenParserByteBuffer[];
}

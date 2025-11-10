// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            RandomAccessFileOrArray

public class PRTokeniser
{

    public PRTokeniser(String s)
        throws IOException
    {
        file = new RandomAccessFileOrArray(s);
    }

    public PRTokeniser(byte abyte0[])
    {
        file = new RandomAccessFileOrArray(abyte0);
    }

    public PRTokeniser(RandomAccessFileOrArray randomaccessfileorarray)
    {
        file = randomaccessfileorarray;
    }

    public void seek(int i)
        throws IOException
    {
        file.seek(i);
    }

    public int getFilePointer()
        throws IOException
    {
        return file.getFilePointer();
    }

    public void close()
        throws IOException
    {
        file.close();
    }

    public int length()
        throws IOException
    {
        return file.length();
    }

    public int read()
        throws IOException
    {
        return file.read();
    }

    public RandomAccessFileOrArray getSafeFile()
    {
        return new RandomAccessFileOrArray(file);
    }

    public RandomAccessFileOrArray getFile()
    {
        return file;
    }

    public String readString(int i)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        do
        {
            if(i-- <= 0)
                break;
            int j = file.read();
            if(j == -1)
                break;
            stringbuffer.append((char)j);
        } while(true);
        return stringbuffer.toString();
    }

    public static final boolean isWhitespace(int i)
    {
        return i == 0 || i == 9 || i == 10 || i == 12 || i == 13 || i == 32;
    }

    public static final boolean isDelimiter(int i)
    {
        return i == 40 || i == 41 || i == 60 || i == 62 || i == 91 || i == 93 || i == 47 || i == 37;
    }

    public static final boolean isDelimiterWhitespace(int i)
    {
        return delims[i + 1];
    }

    public int getTokenType()
    {
        return type;
    }

    public String getStringValue()
    {
        return stringValue;
    }

    public int getReference()
    {
        return reference;
    }

    public int getGeneration()
    {
        return generation;
    }

    public void backOnePosition(int i)
    {
        if(i != -1)
            file.pushBack((byte)i);
    }

    public void throwError(String s)
        throws IOException
    {
        throw new IOException(s + " at file pointer " + file.getFilePointer());
    }

    public char checkPdfHeader()
        throws IOException
    {
        file.setStartOffset(0);
        String s = readString(1024);
        int i = s.indexOf("%PDF-");
        if(i < 0)
        {
            throw new IOException("PDF header signature not found.");
        } else
        {
            file.setStartOffset(i);
            return s.charAt(i + 7);
        }
    }

    public void checkFdfHeader()
        throws IOException
    {
        file.setStartOffset(0);
        String s = readString(1024);
        int i = s.indexOf("%FDF-1.2");
        if(i < 0)
        {
            throw new IOException("FDF header signature not found.");
        } else
        {
            file.setStartOffset(i);
            return;
        }
    }

    public int getStartxref()
        throws IOException
    {
        int i = Math.min(1024, file.length());
        int j = file.length() - i;
        file.seek(j);
        String s = readString(1024);
        int k = s.lastIndexOf("startxref");
        if(k < 0)
            throw new IOException("PDF startxref not found.");
        else
            return j + k;
    }

    public static int getHex(int i)
    {
        if(i >= 48 && i <= 57)
            return i - 48;
        if(i >= 65 && i <= 70)
            return (i - 65) + 10;
        if(i >= 97 && i <= 102)
            return (i - 97) + 10;
        else
            return -1;
    }

    public void nextValidToken()
        throws IOException
    {
        int i = 0;
        String s = null;
        String s1 = null;
        int j = 0;
label0:
        do
        {
            do
                if(!nextToken())
                    break label0;
            while(type == 4);
            switch(i)
            {
            case 0: // '\0'
                if(type != 1)
                    return;
                j = file.getFilePointer();
                s = stringValue;
                i++;
                break;

            case 1: // '\001'
                if(type != 1)
                {
                    file.seek(j);
                    type = 1;
                    stringValue = s;
                    return;
                }
                s1 = stringValue;
                i++;
                break;

            default:
                if(type != 10 || !stringValue.equals("R"))
                {
                    file.seek(j);
                    type = 1;
                    stringValue = s;
                    return;
                } else
                {
                    type = 9;
                    reference = Integer.parseInt(s);
                    generation = Integer.parseInt(s1);
                    return;
                }
            }
        } while(true);
        throwError("Unexpected end of file");
    }

    public boolean nextToken()
        throws IOException
    {
        StringBuffer stringbuffer = null;
        stringValue = "";
        int i = 0;
        do
            i = file.read();
        while(i != -1 && isWhitespace(i));
        if(i == -1)
            return false;
        switch(i)
        {
        case 91: // '['
            type = 5;
            break;

        case 93: // ']'
            type = 6;
            break;

        case 47: // '/'
            stringbuffer = new StringBuffer();
            type = 3;
            do
            {
                i = file.read();
                if(delims[i + 1])
                    break;
                if(i == 35)
                    i = (getHex(file.read()) << 4) + getHex(file.read());
                stringbuffer.append((char)i);
            } while(true);
            backOnePosition(i);
            break;

        case 62: // '>'
            i = file.read();
            if(i != 62)
                throwError("'>' not expected");
            type = 8;
            break;

        case 60: // '<'
            int j = file.read();
            if(j == 60)
            {
                type = 7;
            } else
            {
                stringbuffer = new StringBuffer();
                type = 2;
                hexString = true;
                int l = 0;
                do
                {
                    for(; isWhitespace(j); j = file.read());
                    if(j == 62)
                        break;
                    j = getHex(j);
                    if(j < 0)
                        break;
                    for(l = file.read(); isWhitespace(l); l = file.read());
                    if(l == 62)
                    {
                        i = j << 4;
                        stringbuffer.append((char)i);
                        break;
                    }
                    l = getHex(l);
                    if(l < 0)
                        break;
                    i = (j << 4) + l;
                    stringbuffer.append((char)i);
                    j = file.read();
                } while(true);
                if(j < 0 || l < 0)
                    throwError("Error reading string");
            }
            break;

        case 37: // '%'
            type = 4;
            do
                i = file.read();
            while(i != -1 && i != 13 && i != 10);
            break;

        case 40: // '('
            stringbuffer = new StringBuffer();
            type = 2;
            hexString = false;
            int k = 0;
            do
            {
                i = file.read();
                if(i == -1)
                    break;
                if(i == 40)
                    k++;
                else
                if(i == 41)
                    k--;
                else
                if(i == 92)
                {
                    boolean flag = false;
                    i = file.read();
                    switch(i)
                    {
                    case 110: // 'n'
                        i = 10;
                        break;

                    case 114: // 'r'
                        i = 13;
                        break;

                    case 116: // 't'
                        i = 9;
                        break;

                    case 98: // 'b'
                        i = 8;
                        break;

                    case 102: // 'f'
                        i = 12;
                        break;

                    case 13: // '\r'
                        flag = true;
                        i = file.read();
                        if(i != 10)
                            backOnePosition(i);
                        break;

                    case 10: // '\n'
                        flag = true;
                        break;

                    default:
                        if(i >= 48 && i <= 55)
                        {
                            int i1 = i - 48;
                            i = file.read();
                            if(i < 48 || i > 55)
                            {
                                backOnePosition(i);
                                i = i1;
                            } else
                            {
                                i1 = ((i1 << 3) + i) - 48;
                                i = file.read();
                                if(i < 48 || i > 55)
                                {
                                    backOnePosition(i);
                                    i = i1;
                                } else
                                {
                                    i1 = ((i1 << 3) + i) - 48;
                                    i = i1 & 0xff;
                                }
                            }
                        }
                        break;

                    case 40: // '('
                    case 41: // ')'
                    case 92: // '\\'
                        break;
                    }
                    if(flag)
                        continue;
                    if(i < 0)
                        break;
                } else
                if(i == 13)
                {
                    i = file.read();
                    if(i < 0)
                        break;
                    if(i != 10)
                    {
                        backOnePosition(i);
                        i = 10;
                    }
                }
                if(k == -1)
                    break;
                stringbuffer.append((char)i);
            } while(true);
            if(i == -1)
                throwError("Error reading string");
            break;

        default:
            stringbuffer = new StringBuffer();
            if(i == 45 || i == 43 || i == 46 || i >= 48 && i <= 57)
            {
                type = 1;
                do
                {
                    stringbuffer.append((char)i);
                    i = file.read();
                } while(i != -1 && (i >= 48 && i <= 57 || i == 46));
            } else
            {
                type = 10;
                do
                {
                    stringbuffer.append((char)i);
                    i = file.read();
                } while(!delims[i + 1]);
            }
            backOnePosition(i);
            break;
        }
        if(stringbuffer != null)
            stringValue = stringbuffer.toString();
        return true;
    }

    public int intValue()
    {
        return Integer.parseInt(stringValue);
    }

    public boolean readLineSegment(byte abyte0[])
        throws IOException
    {
        int i = -1;
        boolean flag = false;
        int j = 0;
        int k = abyte0.length;
        if(j < k)
            while(isWhitespace(i = read())) ;
        do
        {
            if(flag || j >= k)
                break;
            switch(i)
            {
            case -1: 
            case 10: // '\n'
                flag = true;
                break;

            case 13: // '\r'
                flag = true;
                int l = getFilePointer();
                if(read() != 10)
                    seek(l);
                break;

            default:
                abyte0[j++] = (byte)i;
                break;
            }
            if(flag || k <= j)
                break;
            i = read();
        } while(true);
        if(j >= k)
        {
            boolean flag1 = false;
            do
            {
                if(flag1)
                    break;
                switch(i = read())
                {
                case -1: 
                case 10: // '\n'
                    flag1 = true;
                    break;

                case 13: // '\r'
                    flag1 = true;
                    int i1 = getFilePointer();
                    if(read() != 10)
                        seek(i1);
                    break;
                }
            } while(true);
        }
        if(i == -1 && j == 0)
            return false;
        if(j + 2 <= k)
        {
            abyte0[j++] = 32;
            abyte0[j] = 88;
        }
        return true;
    }

    public static int[] checkObjectStart(byte abyte0[])
    {
        PRTokeniser prtokeniser;
        int i;
        int j;
        try
        {
            prtokeniser = new PRTokeniser(abyte0);
            boolean flag = false;
            boolean flag1 = false;
            if(!prtokeniser.nextToken() || prtokeniser.getTokenType() != 1)
                return null;
        }
        catch(Exception exception)
        {
            return null;
        }
        i = prtokeniser.intValue();
        if(!prtokeniser.nextToken() || prtokeniser.getTokenType() != 1)
            return null;
        j = prtokeniser.intValue();
        if(!prtokeniser.nextToken())
            return null;
        if(!prtokeniser.getStringValue().equals("obj"))
            return null;
        return (new int[] {
            i, j
        });
    }

    public boolean isHexString()
    {
        return hexString;
    }

    public static final int TK_NUMBER = 1;
    public static final int TK_STRING = 2;
    public static final int TK_NAME = 3;
    public static final int TK_COMMENT = 4;
    public static final int TK_START_ARRAY = 5;
    public static final int TK_END_ARRAY = 6;
    public static final int TK_START_DIC = 7;
    public static final int TK_END_DIC = 8;
    public static final int TK_REF = 9;
    public static final int TK_OTHER = 10;
    public static final boolean delims[] = {
        true, true, false, false, false, false, false, false, false, false, 
        true, true, false, true, true, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, true, false, false, false, false, true, false, 
        false, true, true, false, false, false, false, false, true, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, true, false, true, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, true, false, true, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false, false, false, false, 
        false, false, false, false, false, false, false
    };
    static final String EMPTY = "";
    protected RandomAccessFileOrArray file;
    protected int type;
    protected String stringValue;
    protected int reference;
    protected int generation;
    protected boolean hexString;

}

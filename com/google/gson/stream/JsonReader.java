// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonReader.java

package com.google.gson.stream;

import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.bind.JsonTreeReader;
import java.io.*;
import java.util.Arrays;

// Referenced classes of package com.google.gson.stream:
//            JsonScope, MalformedJsonException, JsonToken

public class JsonReader
    implements Closeable
{

    public JsonReader(Reader in)
    {
        lenient = false;
        pos = 0;
        limit = 0;
        lineNumber = 0;
        lineStart = 0;
        peeked = 0;
        stack = new int[32];
        stackSize = 0;
        stack[stackSize++] = 6;
        pathNames = new String[32];
        pathIndices = new int[32];
        if(in == null)
        {
            throw new NullPointerException("in == null");
        } else
        {
            this.in = in;
            return;
        }
    }

    public final void setLenient(boolean lenient)
    {
        this.lenient = lenient;
    }

    public final boolean isLenient()
    {
        return lenient;
    }

    public void beginArray()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 3)
        {
            push(1);
            pathIndices[stackSize - 1] = 0;
            peeked = 0;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected BEGIN_ARRAY but was ").append(peek()).append(locationString()).toString());
        }
    }

    public void endArray()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 4)
        {
            stackSize--;
            pathIndices[stackSize - 1]++;
            peeked = 0;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected END_ARRAY but was ").append(peek()).append(locationString()).toString());
        }
    }

    public void beginObject()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 1)
        {
            push(3);
            peeked = 0;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected BEGIN_OBJECT but was ").append(peek()).append(locationString()).toString());
        }
    }

    public void endObject()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 2)
        {
            stackSize--;
            pathNames[stackSize] = null;
            pathIndices[stackSize - 1]++;
            peeked = 0;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected END_OBJECT but was ").append(peek()).append(locationString()).toString());
        }
    }

    public boolean hasNext()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        return p != 2 && p != 4;
    }

    public JsonToken peek()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        switch(p)
        {
        case 1: // '\001'
            return JsonToken.BEGIN_OBJECT;

        case 2: // '\002'
            return JsonToken.END_OBJECT;

        case 3: // '\003'
            return JsonToken.BEGIN_ARRAY;

        case 4: // '\004'
            return JsonToken.END_ARRAY;

        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
            return JsonToken.NAME;

        case 5: // '\005'
        case 6: // '\006'
            return JsonToken.BOOLEAN;

        case 7: // '\007'
            return JsonToken.NULL;

        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
            return JsonToken.STRING;

        case 15: // '\017'
        case 16: // '\020'
            return JsonToken.NUMBER;

        case 17: // '\021'
            return JsonToken.END_DOCUMENT;
        }
        throw new AssertionError();
    }

    int doPeek()
        throws IOException
    {
        int peekStack = stack[stackSize - 1];
        int c;
        if(peekStack == 1)
            stack[stackSize - 1] = 2;
        else
        if(peekStack == 2)
        {
            c = nextNonWhitespace(true);
            switch(c)
            {
            case 93: // ']'
                return peeked = 4;

            case 59: // ';'
                checkLenient();
                break;

            default:
                throw syntaxError("Unterminated array");

            case 44: // ','
                break;
            }
        } else
        {
            if(peekStack == 3 || peekStack == 5)
            {
                stack[stackSize - 1] = 4;
                if(peekStack == 5)
                {
                    c = nextNonWhitespace(true);
                    switch(c)
                    {
                    case 125: // '}'
                        return peeked = 2;

                    case 59: // ';'
                        checkLenient();
                        break;

                    default:
                        throw syntaxError("Unterminated object");

                    case 44: // ','
                        break;
                    }
                }
                c = nextNonWhitespace(true);
                switch(c)
                {
                case 34: // '"'
                    return peeked = 13;

                case 39: // '\''
                    checkLenient();
                    return peeked = 12;

                case 125: // '}'
                    if(peekStack != 5)
                        return peeked = 2;
                    else
                        throw syntaxError("Expected name");
                }
                checkLenient();
                pos--;
                if(isLiteral((char)c))
                    return peeked = 14;
                else
                    throw syntaxError("Expected name");
            }
            if(peekStack == 4)
            {
                stack[stackSize - 1] = 5;
                c = nextNonWhitespace(true);
                switch(c)
                {
                case 61: // '='
                    checkLenient();
                    if((pos < limit || fillBuffer(1)) && buffer[pos] == '>')
                        pos++;
                    break;

                default:
                    throw syntaxError("Expected ':'");

                case 58: // ':'
                    break;
                }
            } else
            if(peekStack == 6)
            {
                if(lenient)
                    consumeNonExecutePrefix();
                stack[stackSize - 1] = 7;
            } else
            if(peekStack == 7)
            {
                c = nextNonWhitespace(false);
                if(c == -1)
                    return peeked = 17;
                checkLenient();
                pos--;
            } else
            if(peekStack == 8)
                throw new IllegalStateException("JsonReader is closed");
        }
        c = nextNonWhitespace(true);
        int result;
        switch(c)
        {
        case 93: // ']'
            if(peekStack == 1)
                return peeked = 4;
            // fall through

        case 44: // ','
        case 59: // ';'
            if(peekStack == 1 || peekStack == 2)
            {
                checkLenient();
                pos--;
                return peeked = 7;
            } else
            {
                throw syntaxError("Unexpected value");
            }

        case 39: // '\''
            checkLenient();
            return peeked = 8;

        case 34: // '"'
            return peeked = 9;

        case 91: // '['
            return peeked = 3;

        case 123: // '{'
            return peeked = 1;

        default:
            pos--;
            result = peekKeyword();
            break;
        }
        if(result != 0)
            return result;
        result = peekNumber();
        if(result != 0)
            return result;
        if(!isLiteral(buffer[pos]))
        {
            throw syntaxError("Expected value");
        } else
        {
            checkLenient();
            return peeked = 10;
        }
    }

    private int peekKeyword()
        throws IOException
    {
        char c = buffer[pos];
        String keyword;
        String keywordUpper;
        int peeking;
        if(c == 't' || c == 'T')
        {
            keyword = "true";
            keywordUpper = "TRUE";
            peeking = 5;
        } else
        if(c == 'f' || c == 'F')
        {
            keyword = "false";
            keywordUpper = "FALSE";
            peeking = 6;
        } else
        if(c == 'n' || c == 'N')
        {
            keyword = "null";
            keywordUpper = "NULL";
            peeking = 7;
        } else
        {
            return 0;
        }
        int length = keyword.length();
        for(int i = 1; i < length; i++)
        {
            if(pos + i >= limit && !fillBuffer(i + 1))
                return 0;
            c = buffer[pos + i];
            if(c != keyword.charAt(i) && c != keywordUpper.charAt(i))
                return 0;
        }

        if((pos + length < limit || fillBuffer(length + 1)) && isLiteral(buffer[pos + length]))
        {
            return 0;
        } else
        {
            pos += length;
            return peeked = peeking;
        }
    }

    private int peekNumber()
        throws IOException
    {
        char buffer[] = this.buffer;
        int p = pos;
        int l = limit;
        long value = 0L;
        boolean negative = false;
        boolean fitsInLong = true;
        int last = 0;
        int i = 0;
label0:
        do
        {
            if(p + i == l)
            {
                if(i == buffer.length)
                    return 0;
                if(!fillBuffer(i + 1))
                    break;
                p = pos;
                l = limit;
            }
            char c = buffer[p + i];
            switch(c)
            {
            case 45: // '-'
                if(last == 0)
                {
                    negative = true;
                    last = 1;
                    break;
                }
                if(last == 5)
                    last = 6;
                else
                    return 0;
                break;

            case 43: // '+'
                if(last == 5)
                    last = 6;
                else
                    return 0;
                break;

            case 69: // 'E'
            case 101: // 'e'
                if(last == 2 || last == 4)
                    last = 5;
                else
                    return 0;
                break;

            case 46: // '.'
                if(last == 2)
                    last = 3;
                else
                    return 0;
                break;

            default:
                if(c < '0' || c > '9')
                {
                    if(isLiteral(c))
                        return 0;
                    break label0;
                }
                if(last == 1 || last == 0)
                {
                    value = -(c - 48);
                    last = 2;
                    break;
                }
                if(last == 2)
                {
                    if(value == 0L)
                        return 0;
                    long newValue = value * 10L - (long)(c - 48);
                    fitsInLong &= value > 0xf333333333333334L || value == 0xf333333333333334L && newValue < value;
                    value = newValue;
                    break;
                }
                if(last == 3)
                {
                    last = 4;
                    break;
                }
                if(last == 5 || last == 6)
                    last = 7;
                break;
            }
            i++;
        } while(true);
        if(last == 2 && fitsInLong && (value != 0x8000000000000000L || negative) && (value != 0L || !negative))
        {
            peekedLong = negative ? value : -value;
            pos += i;
            return peeked = 15;
        }
        if(last == 2 || last == 4 || last == 7)
        {
            peekedNumberLength = i;
            return peeked = 16;
        } else
        {
            return 0;
        }
    }

    private boolean isLiteral(char c)
        throws IOException
    {
        switch(c)
        {
        case 35: // '#'
        case 47: // '/'
        case 59: // ';'
        case 61: // '='
        case 92: // '\\'
            checkLenient();
            // fall through

        case 9: // '\t'
        case 10: // '\n'
        case 12: // '\f'
        case 13: // '\r'
        case 32: // ' '
        case 44: // ','
        case 58: // ':'
        case 91: // '['
        case 93: // ']'
        case 123: // '{'
        case 125: // '}'
            return false;

        default:
            return true;
        }
    }

    public String nextName()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        String result;
        if(p == 14)
            result = nextUnquotedValue();
        else
        if(p == 12)
            result = nextQuotedValue('\'');
        else
        if(p == 13)
            result = nextQuotedValue('"');
        else
            throw new IllegalStateException((new StringBuilder()).append("Expected a name but was ").append(peek()).append(locationString()).toString());
        peeked = 0;
        pathNames[stackSize - 1] = result;
        return result;
    }

    public String nextString()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        String result;
        if(p == 10)
            result = nextUnquotedValue();
        else
        if(p == 8)
            result = nextQuotedValue('\'');
        else
        if(p == 9)
            result = nextQuotedValue('"');
        else
        if(p == 11)
        {
            result = peekedString;
            peekedString = null;
        } else
        if(p == 15)
            result = Long.toString(peekedLong);
        else
        if(p == 16)
        {
            result = new String(buffer, pos, peekedNumberLength);
            pos += peekedNumberLength;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected a string but was ").append(peek()).append(locationString()).toString());
        }
        peeked = 0;
        pathIndices[stackSize - 1]++;
        return result;
    }

    public boolean nextBoolean()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 5)
        {
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return true;
        }
        if(p == 6)
        {
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return false;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected a boolean but was ").append(peek()).append(locationString()).toString());
        }
    }

    public void nextNull()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 7)
        {
            peeked = 0;
            pathIndices[stackSize - 1]++;
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected null but was ").append(peek()).append(locationString()).toString());
        }
    }

    public double nextDouble()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 15)
        {
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return (double)peekedLong;
        }
        if(p == 16)
        {
            peekedString = new String(buffer, pos, peekedNumberLength);
            pos += peekedNumberLength;
        } else
        if(p == 8 || p == 9)
            peekedString = nextQuotedValue(p != 8 ? '"' : '\'');
        else
        if(p == 10)
            peekedString = nextUnquotedValue();
        else
        if(p != 11)
            throw new IllegalStateException((new StringBuilder()).append("Expected a double but was ").append(peek()).append(locationString()).toString());
        peeked = 11;
        double result = Double.parseDouble(peekedString);
        if(!lenient && (Double.isNaN(result) || Double.isInfinite(result)))
        {
            throw new MalformedJsonException((new StringBuilder()).append("JSON forbids NaN and infinities: ").append(result).append(locationString()).toString());
        } else
        {
            peekedString = null;
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return result;
        }
    }

    public long nextLong()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        if(p == 15)
        {
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return peekedLong;
        }
        if(p == 16)
        {
            peekedString = new String(buffer, pos, peekedNumberLength);
            pos += peekedNumberLength;
        } else
        if(p == 8 || p == 9 || p == 10)
        {
            if(p == 10)
                peekedString = nextUnquotedValue();
            else
                peekedString = nextQuotedValue(p != 8 ? '"' : '\'');
            try
            {
                long result = Long.parseLong(peekedString);
                peeked = 0;
                pathIndices[stackSize - 1]++;
                return result;
            }
            catch(NumberFormatException numberformatexception) { }
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected a long but was ").append(peek()).append(locationString()).toString());
        }
        peeked = 11;
        double asDouble = Double.parseDouble(peekedString);
        long result = (long)asDouble;
        if((double)result != asDouble)
        {
            throw new NumberFormatException((new StringBuilder()).append("Expected a long but was ").append(peekedString).append(locationString()).toString());
        } else
        {
            peekedString = null;
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return result;
        }
    }

    private String nextQuotedValue(char quote)
        throws IOException
    {
        char buffer[] = this.buffer;
        StringBuilder builder = null;
        do
        {
            int p = pos;
            int l = limit;
            int start = p;
            do
            {
                if(p >= l)
                    break;
                int c = buffer[p++];
                if(c == quote)
                {
                    pos = p;
                    int len = p - start - 1;
                    if(builder == null)
                    {
                        return new String(buffer, start, len);
                    } else
                    {
                        builder.append(buffer, start, len);
                        return builder.toString();
                    }
                }
                if(c == 92)
                {
                    pos = p;
                    int len = p - start - 1;
                    if(builder == null)
                    {
                        int estimatedLength = (len + 1) * 2;
                        builder = new StringBuilder(Math.max(estimatedLength, 16));
                    }
                    builder.append(buffer, start, len);
                    builder.append(readEscapeCharacter());
                    p = pos;
                    l = limit;
                    start = p;
                } else
                if(c == 10)
                {
                    lineNumber++;
                    lineStart = p;
                }
            } while(true);
            if(builder == null)
            {
                int estimatedLength = (p - start) * 2;
                builder = new StringBuilder(Math.max(estimatedLength, 16));
            }
            builder.append(buffer, start, p - start);
            pos = p;
        } while(fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private String nextUnquotedValue()
        throws IOException
    {
        StringBuilder builder = null;
        int i = 0;
label0:
        do
        {
            if(pos + i < limit)
            {
                switch(buffer[pos + i])
                {
                case 9: // '\t'
                case 10: // '\n'
                case 12: // '\f'
                case 13: // '\r'
                case 32: // ' '
                case 44: // ','
                case 58: // ':'
                case 91: // '['
                case 93: // ']'
                case 123: // '{'
                case 125: // '}'
                    break label0;

                case 35: // '#'
                case 47: // '/'
                case 59: // ';'
                case 61: // '='
                case 92: // '\\'
                    checkLenient();
                    break label0;

                default:
                    i++;
                    break;
                }
                continue;
            }
            if(i < buffer.length)
            {
                if(!fillBuffer(i + 1))
                    break;
                continue;
            }
            if(builder == null)
                builder = new StringBuilder(Math.max(i, 16));
            builder.append(buffer, pos, i);
            pos += i;
            i = 0;
            if(!fillBuffer(1))
                break;
        } while(true);
        String result = null != builder ? builder.append(buffer, pos, i).toString() : new String(buffer, pos, i);
        pos += i;
        return result;
    }

    private void skipQuotedValue(char quote)
        throws IOException
    {
        char buffer[] = this.buffer;
        do
        {
            int p = pos;
            int l = limit;
            do
            {
                if(p >= l)
                    break;
                int c = buffer[p++];
                if(c == quote)
                {
                    pos = p;
                    return;
                }
                if(c == 92)
                {
                    pos = p;
                    readEscapeCharacter();
                    p = pos;
                    l = limit;
                } else
                if(c == 10)
                {
                    lineNumber++;
                    lineStart = p;
                }
            } while(true);
            pos = p;
        } while(fillBuffer(1));
        throw syntaxError("Unterminated string");
    }

    private void skipUnquotedValue()
        throws IOException
    {
        do
        {
            int i = 0;
            do
            {
                if(pos + i >= limit)
                    break;
                switch(buffer[pos + i])
                {
                case 35: // '#'
                case 47: // '/'
                case 59: // ';'
                case 61: // '='
                case 92: // '\\'
                    checkLenient();
                    // fall through

                case 9: // '\t'
                case 10: // '\n'
                case 12: // '\f'
                case 13: // '\r'
                case 32: // ' '
                case 44: // ','
                case 58: // ':'
                case 91: // '['
                case 93: // ']'
                case 123: // '{'
                case 125: // '}'
                    pos += i;
                    return;

                default:
                    i++;
                    break;
                }
            } while(true);
            pos += i;
        } while(fillBuffer(1));
    }

    public int nextInt()
        throws IOException
    {
        int p = peeked;
        if(p == 0)
            p = doPeek();
        int result;
        if(p == 15)
        {
            result = (int)peekedLong;
            if(peekedLong != (long)result)
            {
                throw new NumberFormatException((new StringBuilder()).append("Expected an int but was ").append(peekedLong).append(locationString()).toString());
            } else
            {
                peeked = 0;
                pathIndices[stackSize - 1]++;
                return result;
            }
        }
        if(p == 16)
        {
            peekedString = new String(buffer, pos, peekedNumberLength);
            pos += peekedNumberLength;
        } else
        if(p == 8 || p == 9 || p == 10)
        {
            if(p == 10)
                peekedString = nextUnquotedValue();
            else
                peekedString = nextQuotedValue(p != 8 ? '"' : '\'');
            try
            {
                result = Integer.parseInt(peekedString);
                peeked = 0;
                pathIndices[stackSize - 1]++;
                return result;
            }
            catch(NumberFormatException numberformatexception) { }
        } else
        {
            throw new IllegalStateException((new StringBuilder()).append("Expected an int but was ").append(peek()).append(locationString()).toString());
        }
        peeked = 11;
        double asDouble = Double.parseDouble(peekedString);
        result = (int)asDouble;
        if((double)result != asDouble)
        {
            throw new NumberFormatException((new StringBuilder()).append("Expected an int but was ").append(peekedString).append(locationString()).toString());
        } else
        {
            peekedString = null;
            peeked = 0;
            pathIndices[stackSize - 1]++;
            return result;
        }
    }

    public void close()
        throws IOException
    {
        peeked = 0;
        stack[0] = 8;
        stackSize = 1;
        in.close();
    }

    public void skipValue()
        throws IOException
    {
        int count = 0;
        do
        {
            int p = peeked;
            if(p == 0)
                p = doPeek();
            if(p == 3)
            {
                push(1);
                count++;
            } else
            if(p == 1)
            {
                push(3);
                count++;
            } else
            if(p == 4)
            {
                stackSize--;
                count--;
            } else
            if(p == 2)
            {
                stackSize--;
                count--;
            } else
            if(p == 14 || p == 10)
                skipUnquotedValue();
            else
            if(p == 8 || p == 12)
                skipQuotedValue('\'');
            else
            if(p == 9 || p == 13)
                skipQuotedValue('"');
            else
            if(p == 16)
                pos += peekedNumberLength;
            peeked = 0;
        } while(count != 0);
        pathIndices[stackSize - 1]++;
        pathNames[stackSize - 1] = "null";
    }

    private void push(int newTop)
    {
        if(stackSize == stack.length)
        {
            int newLength = stackSize * 2;
            stack = Arrays.copyOf(stack, newLength);
            pathIndices = Arrays.copyOf(pathIndices, newLength);
            pathNames = (String[])Arrays.copyOf(pathNames, newLength);
        }
        stack[stackSize++] = newTop;
    }

    private boolean fillBuffer(int minimum)
        throws IOException
    {
        char buffer[] = this.buffer;
        lineStart -= pos;
        if(limit != pos)
        {
            limit -= pos;
            System.arraycopy(buffer, pos, buffer, 0, limit);
        } else
        {
            limit = 0;
        }
        pos = 0;
        int total;
        while((total = in.read(buffer, limit, buffer.length - limit)) != -1) 
        {
            limit += total;
            if(lineNumber == 0 && lineStart == 0 && limit > 0 && buffer[0] == '\uFEFF')
            {
                pos++;
                lineStart++;
                minimum++;
            }
            if(limit >= minimum)
                return true;
        }
        return false;
    }

    private int nextNonWhitespace(boolean throwOnEof)
        throws IOException
    {
        char buffer[] = this.buffer;
        int p = pos;
        int l = limit;
        do
        {
            if(p == l)
            {
                pos = p;
                if(!fillBuffer(1))
                    break;
                p = pos;
                l = limit;
            }
            int c = buffer[p++];
            if(c == 10)
            {
                lineNumber++;
                lineStart = p;
            } else
            if(c != 32 && c != 13 && c != 9)
                if(c == 47)
                {
                    pos = p;
                    if(p == l)
                    {
                        pos--;
                        boolean charsLoaded = fillBuffer(2);
                        pos++;
                        if(!charsLoaded)
                            return c;
                    }
                    checkLenient();
                    char peek = buffer[pos];
                    switch(peek)
                    {
                    case 42: // '*'
                        pos++;
                        if(!skipTo("*/"))
                            throw syntaxError("Unterminated comment");
                        p = pos + 2;
                        l = limit;
                        break;

                    case 47: // '/'
                        pos++;
                        skipToEndOfLine();
                        p = pos;
                        l = limit;
                        break;

                    default:
                        return c;
                    }
                } else
                if(c == 35)
                {
                    pos = p;
                    checkLenient();
                    skipToEndOfLine();
                    p = pos;
                    l = limit;
                } else
                {
                    pos = p;
                    return c;
                }
        } while(true);
        if(throwOnEof)
            throw new EOFException((new StringBuilder()).append("End of input").append(locationString()).toString());
        else
            return -1;
    }

    private void checkLenient()
        throws IOException
    {
        if(!lenient)
            throw syntaxError("Use JsonReader.setLenient(true) to accept malformed JSON");
        else
            return;
    }

    private void skipToEndOfLine()
        throws IOException
    {
        char c;
        do
        {
            if(pos >= limit && !fillBuffer(1))
                break;
            c = buffer[pos++];
            if(c != '\n')
                continue;
            lineNumber++;
            lineStart = pos;
            break;
        } while(c != '\r');
    }

    private boolean skipTo(String toFind)
        throws IOException
    {
label0:
        for(int length = toFind.length(); pos + length <= limit || fillBuffer(length); pos++)
        {
            if(buffer[pos] == '\n')
            {
                lineNumber++;
                lineStart = pos + 1;
                continue;
            }
            for(int c = 0; c < length; c++)
                if(buffer[pos + c] != toFind.charAt(c))
                    continue label0;

            return true;
        }

        return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getClass().getSimpleName()).append(locationString()).toString();
    }

    String locationString()
    {
        int line = lineNumber + 1;
        int column = (pos - lineStart) + 1;
        return (new StringBuilder()).append(" at line ").append(line).append(" column ").append(column).append(" path ").append(getPath()).toString();
    }

    public String getPath()
    {
        StringBuilder result = (new StringBuilder()).append('$');
        int i = 0;
        for(int size = stackSize; i < size; i++)
            switch(stack[i])
            {
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            default:
                break;

            case 1: // '\001'
            case 2: // '\002'
                result.append('[').append(pathIndices[i]).append(']');
                break;

            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
                result.append('.');
                if(pathNames[i] != null)
                    result.append(pathNames[i]);
                break;
            }

        return result.toString();
    }

    private char readEscapeCharacter()
        throws IOException
    {
        if(pos == limit && !fillBuffer(1))
            throw syntaxError("Unterminated escape sequence");
        char escaped = buffer[pos++];
        switch(escaped)
        {
        case 117: // 'u'
            if(pos + 4 > limit && !fillBuffer(4))
                throw syntaxError("Unterminated escape sequence");
            char result = '\0';
            int i = pos;
            for(int end = i + 4; i < end; i++)
            {
                char c = buffer[i];
                result <<= '\004';
                if(c >= '0' && c <= '9')
                {
                    result += c - 48;
                    continue;
                }
                if(c >= 'a' && c <= 'f')
                {
                    result += (c - 97) + 10;
                    continue;
                }
                if(c >= 'A' && c <= 'F')
                    result += (c - 65) + 10;
                else
                    throw new NumberFormatException((new StringBuilder()).append("\\u").append(new String(buffer, pos, 4)).toString());
            }

            pos += 4;
            return result;

        case 116: // 't'
            return '\t';

        case 98: // 'b'
            return '\b';

        case 110: // 'n'
            return '\n';

        case 114: // 'r'
            return '\r';

        case 102: // 'f'
            return '\f';

        case 10: // '\n'
            lineNumber++;
            lineStart = pos;
            // fall through

        case 34: // '"'
        case 39: // '\''
        case 47: // '/'
        case 92: // '\\'
            return escaped;

        default:
            throw syntaxError("Invalid escape sequence");
        }
    }

    private IOException syntaxError(String message)
        throws IOException
    {
        throw new MalformedJsonException((new StringBuilder()).append(message).append(locationString()).toString());
    }

    private void consumeNonExecutePrefix()
        throws IOException
    {
        nextNonWhitespace(true);
        pos--;
        int p = pos;
        if(p + 5 > limit && !fillBuffer(5))
            return;
        char buf[] = buffer;
        if(buf[p] != ')' || buf[p + 1] != ']' || buf[p + 2] != '}' || buf[p + 3] != '\'' || buf[p + 4] != '\n')
        {
            return;
        } else
        {
            pos += 5;
            return;
        }
    }

    private static final long MIN_INCOMPLETE_INTEGER = 0xf333333333333334L;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_EOF = 17;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private final Reader in;
    private boolean lenient;
    private final char buffer[] = new char[1024];
    private int pos;
    private int limit;
    private int lineNumber;
    private int lineStart;
    int peeked;
    private long peekedLong;
    private int peekedNumberLength;
    private String peekedString;
    private int stack[];
    private int stackSize;
    private String pathNames[];
    private int pathIndices[];

    static 
    {
        JsonReaderInternalAccess.INSTANCE = new JsonReaderInternalAccess() {

            public void promoteNameToValue(JsonReader reader)
                throws IOException
            {
                if(reader instanceof JsonTreeReader)
                {
                    ((JsonTreeReader)reader).promoteNameToValue();
                    return;
                }
                int p = reader.peeked;
                if(p == 0)
                    p = reader.doPeek();
                if(p == 13)
                    reader.peeked = 9;
                else
                if(p == 12)
                    reader.peeked = 8;
                else
                if(p == 14)
                    reader.peeked = 10;
                else
                    throw new IllegalStateException((new StringBuilder()).append("Expected a name but was ").append(reader.peek()).append(reader.locationString()).toString());
            }

        }
;
    }
}

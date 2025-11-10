// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatatypeConverterImpl.java

package com.sun.xml.bind;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.*;
import javax.xml.bind.DatatypeConverterInterface;
import javax.xml.datatype.*;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

// Referenced classes of package com.sun.xml.bind:
//            WhiteSpaceProcessor, Messages

/**
 * @deprecated Class DatatypeConverterImpl is deprecated
 */

public final class DatatypeConverterImpl
    implements DatatypeConverterInterface
{
    private static final class CalendarFormatter
    {

        public static String doFormat(String format, Calendar cal)
            throws IllegalArgumentException
        {
            int fidx = 0;
            int flen = format.length();
            StringBuilder buf = new StringBuilder();
label0:
            do
            {
                do
                {
                    if(fidx >= flen)
                        break label0;
                    char fch = format.charAt(fidx++);
                    if(fch == '%')
                        break;
                    buf.append(fch);
                } while(true);
                switch(format.charAt(fidx++))
                {
                case 89: // 'Y'
                    formatYear(cal, buf);
                    break;

                case 77: // 'M'
                    formatMonth(cal, buf);
                    break;

                case 68: // 'D'
                    formatDays(cal, buf);
                    break;

                case 104: // 'h'
                    formatHours(cal, buf);
                    break;

                case 109: // 'm'
                    formatMinutes(cal, buf);
                    break;

                case 115: // 's'
                    formatSeconds(cal, buf);
                    break;

                case 122: // 'z'
                    formatTimeZone(cal, buf);
                    break;

                default:
                    throw new InternalError();
                }
            } while(true);
            return buf.toString();
        }

        private static void formatYear(Calendar cal, StringBuilder buf)
        {
            int year = cal.get(1);
            String s;
            if(year <= 0)
                s = Integer.toString(1 - year);
            else
                s = Integer.toString(year);
            for(; s.length() < 4; s = (new StringBuilder()).append('0').append(s).toString());
            if(year <= 0)
                s = (new StringBuilder()).append('-').append(s).toString();
            buf.append(s);
        }

        private static void formatMonth(Calendar cal, StringBuilder buf)
        {
            formatTwoDigits(cal.get(2) + 1, buf);
        }

        private static void formatDays(Calendar cal, StringBuilder buf)
        {
            formatTwoDigits(cal.get(5), buf);
        }

        private static void formatHours(Calendar cal, StringBuilder buf)
        {
            formatTwoDigits(cal.get(11), buf);
        }

        private static void formatMinutes(Calendar cal, StringBuilder buf)
        {
            formatTwoDigits(cal.get(12), buf);
        }

        private static void formatSeconds(Calendar cal, StringBuilder buf)
        {
            formatTwoDigits(cal.get(13), buf);
            if(cal.isSet(14))
            {
                int n = cal.get(14);
                if(n != 0)
                {
                    String ms;
                    for(ms = Integer.toString(n); ms.length() < 3; ms = (new StringBuilder()).append('0').append(ms).toString());
                    buf.append('.');
                    buf.append(ms);
                }
            }
        }

        private static void formatTimeZone(Calendar cal, StringBuilder buf)
        {
            TimeZone tz = cal.getTimeZone();
            if(tz == null)
                return;
            int offset = tz.getOffset(cal.getTime().getTime());
            if(offset == 0)
            {
                buf.append('Z');
                return;
            }
            if(offset >= 0)
            {
                buf.append('+');
            } else
            {
                buf.append('-');
                offset *= -1;
            }
            offset /= 60000;
            formatTwoDigits(offset / 60, buf);
            buf.append(':');
            formatTwoDigits(offset % 60, buf);
        }

        private static void formatTwoDigits(int n, StringBuilder buf)
        {
            if(n < 10)
                buf.append('0');
            buf.append(n);
        }

        private CalendarFormatter()
        {
        }
    }


    protected DatatypeConverterImpl()
    {
    }

    public static BigInteger _parseInteger(CharSequence s)
    {
        return new BigInteger(removeOptionalPlus(WhiteSpaceProcessor.trim(s)).toString());
    }

    public static String _printInteger(BigInteger val)
    {
        return val.toString();
    }

    public static int _parseInt(CharSequence s)
    {
        int len = s.length();
        int sign = 1;
        int r = 0;
        for(int i = 0; i < len; i++)
        {
            char ch = s.charAt(i);
            if(WhiteSpaceProcessor.isWhiteSpace(ch))
                continue;
            if('0' <= ch && ch <= '9')
            {
                r = r * 10 + (ch - 48);
                continue;
            }
            if(ch == '-')
            {
                sign = -1;
                continue;
            }
            if(ch != '+')
                throw new NumberFormatException((new StringBuilder()).append("Not a number: ").append(s).toString());
        }

        return r * sign;
    }

    public static long _parseLong(CharSequence s)
    {
        return Long.parseLong(removeOptionalPlus(WhiteSpaceProcessor.trim(s)).toString());
    }

    public static short _parseShort(CharSequence s)
    {
        return (short)_parseInt(s);
    }

    public static String _printShort(short val)
    {
        return String.valueOf(val);
    }

    public static BigDecimal _parseDecimal(CharSequence content)
    {
        content = WhiteSpaceProcessor.trim(content);
        if(content.length() <= 0)
            return null;
        else
            return new BigDecimal(content.toString());
    }

    public static float _parseFloat(CharSequence _val)
    {
        String s = WhiteSpaceProcessor.trim(_val).toString();
        if(s.equals("NaN"))
            return (0.0F / 0.0F);
        if(s.equals("INF"))
            return (1.0F / 0.0F);
        if(s.equals("-INF"))
            return (-1.0F / 0.0F);
        if(s.length() == 0 || !isDigitOrPeriodOrSign(s.charAt(0)) || !isDigitOrPeriodOrSign(s.charAt(s.length() - 1)))
            throw new NumberFormatException();
        else
            return Float.parseFloat(s);
    }

    public static String _printFloat(float v)
    {
        if(Float.isNaN(v))
            return "NaN";
        if(v == (1.0F / 0.0F))
            return "INF";
        if(v == (-1.0F / 0.0F))
            return "-INF";
        else
            return String.valueOf(v);
    }

    public static double _parseDouble(CharSequence _val)
    {
        String val = WhiteSpaceProcessor.trim(_val).toString();
        if(val.equals("NaN"))
            return (0.0D / 0.0D);
        if(val.equals("INF"))
            return (1.0D / 0.0D);
        if(val.equals("-INF"))
            return (-1.0D / 0.0D);
        if(val.length() == 0 || !isDigitOrPeriodOrSign(val.charAt(0)) || !isDigitOrPeriodOrSign(val.charAt(val.length() - 1)))
            throw new NumberFormatException(val);
        else
            return Double.parseDouble(val);
    }

    public static Boolean _parseBoolean(CharSequence literal)
    {
        if(literal == null)
            return null;
        int i = 0;
        int len = literal.length();
        boolean value = false;
        if(literal.length() <= 0)
            return null;
        char ch;
        do
            ch = literal.charAt(i++);
        while(WhiteSpaceProcessor.isWhiteSpace(ch) && i < len);
        int strIndex = 0;
        switch(ch)
        {
        case 49: // '1'
            value = true;
            break;

        case 48: // '0'
            value = false;
            break;

        case 116: // 't'
            String strTrue = "rue";
            do
                ch = literal.charAt(i++);
            while(strTrue.charAt(strIndex++) == ch && i < len && strIndex < 3);
            if(strIndex == 3)
                value = true;
            else
                return Boolean.valueOf(false);
            break;

        case 102: // 'f'
            String strFalse = "alse";
            do
                ch = literal.charAt(i++);
            while(strFalse.charAt(strIndex++) == ch && i < len && strIndex < 4);
            if(strIndex == 4)
                value = false;
            else
                return Boolean.valueOf(false);
            break;
        }
        if(i < len)
            do
                ch = literal.charAt(i++);
            while(WhiteSpaceProcessor.isWhiteSpace(ch) && i < len);
        if(i == len)
            return Boolean.valueOf(value);
        else
            return null;
    }

    public static String _printBoolean(boolean val)
    {
        return val ? "true" : "false";
    }

    public static byte _parseByte(CharSequence literal)
    {
        return (byte)_parseInt(literal);
    }

    public static String _printByte(byte val)
    {
        return String.valueOf(val);
    }

    public static QName _parseQName(CharSequence text, NamespaceContext nsc)
    {
        int length = text.length();
        int start;
        for(start = 0; start < length && WhiteSpaceProcessor.isWhiteSpace(text.charAt(start)); start++);
        int end;
        for(end = length; end > start && WhiteSpaceProcessor.isWhiteSpace(text.charAt(end - 1)); end--);
        if(end == start)
            throw new IllegalArgumentException("input is empty");
        int idx;
        for(idx = start + 1; idx < end && text.charAt(idx) != ':'; idx++);
        String uri;
        String localPart;
        String prefix;
        if(idx == end)
        {
            uri = nsc.getNamespaceURI("");
            localPart = text.subSequence(start, end).toString();
            prefix = "";
        } else
        {
            prefix = text.subSequence(start, idx).toString();
            localPart = text.subSequence(idx + 1, end).toString();
            uri = nsc.getNamespaceURI(prefix);
            if(uri == null || uri.length() == 0)
                throw new IllegalArgumentException((new StringBuilder()).append("prefix ").append(prefix).append(" is not bound to a namespace").toString());
        }
        return new QName(uri, localPart, prefix);
    }

    public static GregorianCalendar _parseDateTime(CharSequence s)
    {
        String val = WhiteSpaceProcessor.trim(s).toString();
        return getDatatypeFactory().newXMLGregorianCalendar(val).toGregorianCalendar();
    }

    public static String _printDateTime(Calendar val)
    {
        return CalendarFormatter.doFormat("%Y-%M-%DT%h:%m:%s%z", val);
    }

    public static String _printDate(Calendar val)
    {
        return CalendarFormatter.doFormat((new StringBuilder("%Y-%M-%D")).append("%z").toString(), val);
    }

    public static String _printInt(int val)
    {
        return String.valueOf(val);
    }

    public static String _printLong(long val)
    {
        return String.valueOf(val);
    }

    public static String _printDecimal(BigDecimal val)
    {
        return val.toPlainString();
    }

    public static String _printDouble(double v)
    {
        if(Double.isNaN(v))
            return "NaN";
        if(v == (1.0D / 0.0D))
            return "INF";
        if(v == (-1.0D / 0.0D))
            return "-INF";
        else
            return String.valueOf(v);
    }

    public static String _printQName(QName val, NamespaceContext nsc)
    {
        String prefix = nsc.getPrefix(val.getNamespaceURI());
        String localPart = val.getLocalPart();
        String qname;
        if(prefix == null || prefix.length() == 0)
            qname = localPart;
        else
            qname = (new StringBuilder()).append(prefix).append(':').append(localPart).toString();
        return qname;
    }

    private static byte[] initDecodeMap()
    {
        byte map[] = new byte[128];
        for(int i = 0; i < 128; i++)
            map[i] = -1;

        for(int i = 65; i <= 90; i++)
            map[i] = (byte)(i - 65);

        for(int i = 97; i <= 122; i++)
            map[i] = (byte)((i - 97) + 26);

        for(int i = 48; i <= 57; i++)
            map[i] = (byte)((i - 48) + 52);

        map[43] = 62;
        map[47] = 63;
        map[61] = 127;
        return map;
    }

    private static int guessLength(String text)
    {
        int len = text.length();
        int j = len - 1;
        do
        {
            if(j < 0)
                break;
            byte code = decodeMap[text.charAt(j)];
            if(code != 127)
            {
                if(code == -1)
                    return (text.length() / 4) * 3;
                break;
            }
            j--;
        } while(true);
        j++;
        int padSize = len - j;
        if(padSize > 2)
            return (text.length() / 4) * 3;
        else
            return (text.length() / 4) * 3 - padSize;
    }

    public static byte[] _parseBase64Binary(String text)
    {
        int buflen = guessLength(text);
        byte out[] = new byte[buflen];
        int o = 0;
        int len = text.length();
        byte quadruplet[] = new byte[4];
        int q = 0;
        for(int i = 0; i < len; i++)
        {
            char ch = text.charAt(i);
            byte v = decodeMap[ch];
            if(v != -1)
                quadruplet[q++] = v;
            if(q != 4)
                continue;
            out[o++] = (byte)(quadruplet[0] << 2 | quadruplet[1] >> 4);
            if(quadruplet[2] != 127)
                out[o++] = (byte)(quadruplet[1] << 4 | quadruplet[2] >> 2);
            if(quadruplet[3] != 127)
                out[o++] = (byte)(quadruplet[2] << 6 | quadruplet[3]);
            q = 0;
        }

        if(buflen == o)
        {
            return out;
        } else
        {
            byte nb[] = new byte[o];
            System.arraycopy(out, 0, nb, 0, o);
            return nb;
        }
    }

    private static char[] initEncodeMap()
    {
        char map[] = new char[64];
        for(int i = 0; i < 26; i++)
            map[i] = (char)(65 + i);

        for(int i = 26; i < 52; i++)
            map[i] = (char)(97 + (i - 26));

        for(int i = 52; i < 62; i++)
            map[i] = (char)(48 + (i - 52));

        map[62] = '+';
        map[63] = '/';
        return map;
    }

    public static char encode(int i)
    {
        return encodeMap[i & 0x3f];
    }

    public static byte encodeByte(int i)
    {
        return (byte)encodeMap[i & 0x3f];
    }

    public static String _printBase64Binary(byte input[])
    {
        return _printBase64Binary(input, 0, input.length);
    }

    public static String _printBase64Binary(byte input[], int offset, int len)
    {
        char buf[] = new char[((len + 2) / 3) * 4];
        int ptr = _printBase64Binary(input, offset, len, buf, 0);
        if(!$assertionsDisabled && ptr != buf.length)
            throw new AssertionError();
        else
            return new String(buf);
    }

    public static int _printBase64Binary(byte input[], int offset, int len, char buf[], int ptr)
    {
        int remaining = len;
        int i;
        for(i = offset; remaining >= 3; i += 3)
        {
            buf[ptr++] = encode(input[i] >> 2);
            buf[ptr++] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[ptr++] = encode((input[i + 1] & 0xf) << 2 | input[i + 2] >> 6 & 3);
            buf[ptr++] = encode(input[i + 2] & 0x3f);
            remaining -= 3;
        }

        if(remaining == 1)
        {
            buf[ptr++] = encode(input[i] >> 2);
            buf[ptr++] = encode((input[i] & 3) << 4);
            buf[ptr++] = '=';
            buf[ptr++] = '=';
        }
        if(remaining == 2)
        {
            buf[ptr++] = encode(input[i] >> 2);
            buf[ptr++] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[ptr++] = encode((input[i + 1] & 0xf) << 2);
            buf[ptr++] = '=';
        }
        return ptr;
    }

    public static void _printBase64Binary(byte input[], int offset, int len, XMLStreamWriter output)
        throws XMLStreamException
    {
        int remaining = len;
        char buf[] = new char[4];
        int i;
        for(i = offset; remaining >= 3; i += 3)
        {
            buf[0] = encode(input[i] >> 2);
            buf[1] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[2] = encode((input[i + 1] & 0xf) << 2 | input[i + 2] >> 6 & 3);
            buf[3] = encode(input[i + 2] & 0x3f);
            output.writeCharacters(buf, 0, 4);
            remaining -= 3;
        }

        if(remaining == 1)
        {
            buf[0] = encode(input[i] >> 2);
            buf[1] = encode((input[i] & 3) << 4);
            buf[2] = '=';
            buf[3] = '=';
            output.writeCharacters(buf, 0, 4);
        }
        if(remaining == 2)
        {
            buf[0] = encode(input[i] >> 2);
            buf[1] = encode((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[2] = encode((input[i + 1] & 0xf) << 2);
            buf[3] = '=';
            output.writeCharacters(buf, 0, 4);
        }
    }

    public static int _printBase64Binary(byte input[], int offset, int len, byte out[], int ptr)
    {
        byte buf[] = out;
        int remaining = len;
        int i;
        for(i = offset; remaining >= 3; i += 3)
        {
            buf[ptr++] = encodeByte(input[i] >> 2);
            buf[ptr++] = encodeByte((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[ptr++] = encodeByte((input[i + 1] & 0xf) << 2 | input[i + 2] >> 6 & 3);
            buf[ptr++] = encodeByte(input[i + 2] & 0x3f);
            remaining -= 3;
        }

        if(remaining == 1)
        {
            buf[ptr++] = encodeByte(input[i] >> 2);
            buf[ptr++] = encodeByte((input[i] & 3) << 4);
            buf[ptr++] = 61;
            buf[ptr++] = 61;
        }
        if(remaining == 2)
        {
            buf[ptr++] = encodeByte(input[i] >> 2);
            buf[ptr++] = encodeByte((input[i] & 3) << 4 | input[i + 1] >> 4 & 0xf);
            buf[ptr++] = encodeByte((input[i + 1] & 0xf) << 2);
            buf[ptr++] = 61;
        }
        return ptr;
    }

    private static CharSequence removeOptionalPlus(CharSequence s)
    {
        int len = s.length();
        if(len <= 1 || s.charAt(0) != '+')
            return s;
        s = s.subSequence(1, len);
        char ch = s.charAt(0);
        if('0' <= ch && ch <= '9')
            return s;
        if('.' == ch)
            return s;
        else
            throw new NumberFormatException();
    }

    private static boolean isDigitOrPeriodOrSign(char ch)
    {
        if('0' <= ch && ch <= '9')
            return true;
        return ch == '+' || ch == '-' || ch == '.';
    }

    public static DatatypeFactory getDatatypeFactory()
    {
        ClassLoader tccl = (ClassLoader)AccessController.doPrivileged(new PrivilegedAction() {

            public ClassLoader run()
            {
                return Thread.currentThread().getContextClassLoader();
            }

            public volatile Object run()
            {
                return run();
            }

        }
);
        DatatypeFactory df = (DatatypeFactory)DF_CACHE.get(tccl);
        if(df == null)
            synchronized(com/sun/xml/bind/DatatypeConverterImpl)
            {
                df = (DatatypeFactory)DF_CACHE.get(tccl);
                if(df == null)
                {
                    try
                    {
                        df = DatatypeFactory.newInstance();
                    }
                    catch(DatatypeConfigurationException e)
                    {
                        throw new Error(Messages.FAILED_TO_INITIALE_DATATYPE_FACTORY.format(new Object[0]), e);
                    }
                    DF_CACHE.put(tccl, df);
                }
            }
        return df;
    }

    /**
     * @deprecated Method parseString is deprecated
     */

    public String parseString(String lexicalXSDString)
    {
        return lexicalXSDString;
    }

    /**
     * @deprecated Method parseInteger is deprecated
     */

    public BigInteger parseInteger(String lexicalXSDInteger)
    {
        return _parseInteger(lexicalXSDInteger);
    }

    /**
     * @deprecated Method printInteger is deprecated
     */

    public String printInteger(BigInteger val)
    {
        return _printInteger(val);
    }

    /**
     * @deprecated Method parseInt is deprecated
     */

    public int parseInt(String s)
    {
        return _parseInt(s);
    }

    /**
     * @deprecated Method parseLong is deprecated
     */

    public long parseLong(String lexicalXSLong)
    {
        return _parseLong(lexicalXSLong);
    }

    /**
     * @deprecated Method parseShort is deprecated
     */

    public short parseShort(String lexicalXSDShort)
    {
        return _parseShort(lexicalXSDShort);
    }

    /**
     * @deprecated Method printShort is deprecated
     */

    public String printShort(short val)
    {
        return _printShort(val);
    }

    /**
     * @deprecated Method parseDecimal is deprecated
     */

    public BigDecimal parseDecimal(String content)
    {
        return _parseDecimal(content);
    }

    /**
     * @deprecated Method parseFloat is deprecated
     */

    public float parseFloat(String lexicalXSDFloat)
    {
        return _parseFloat(lexicalXSDFloat);
    }

    /**
     * @deprecated Method printFloat is deprecated
     */

    public String printFloat(float v)
    {
        return _printFloat(v);
    }

    /**
     * @deprecated Method parseDouble is deprecated
     */

    public double parseDouble(String lexicalXSDDouble)
    {
        return _parseDouble(lexicalXSDDouble);
    }

    /**
     * @deprecated Method parseBoolean is deprecated
     */

    public boolean parseBoolean(String lexicalXSDBoolean)
    {
        Boolean b = _parseBoolean(lexicalXSDBoolean);
        return b != null ? b.booleanValue() : false;
    }

    /**
     * @deprecated Method printBoolean is deprecated
     */

    public String printBoolean(boolean val)
    {
        return val ? "true" : "false";
    }

    /**
     * @deprecated Method parseByte is deprecated
     */

    public byte parseByte(String lexicalXSDByte)
    {
        return _parseByte(lexicalXSDByte);
    }

    /**
     * @deprecated Method printByte is deprecated
     */

    public String printByte(byte val)
    {
        return _printByte(val);
    }

    /**
     * @deprecated Method parseQName is deprecated
     */

    public QName parseQName(String lexicalXSDQName, NamespaceContext nsc)
    {
        return _parseQName(lexicalXSDQName, nsc);
    }

    /**
     * @deprecated Method parseDateTime is deprecated
     */

    public Calendar parseDateTime(String lexicalXSDDateTime)
    {
        return _parseDateTime(lexicalXSDDateTime);
    }

    /**
     * @deprecated Method printDateTime is deprecated
     */

    public String printDateTime(Calendar val)
    {
        return _printDateTime(val);
    }

    /**
     * @deprecated Method parseBase64Binary is deprecated
     */

    public byte[] parseBase64Binary(String lexicalXSDBase64Binary)
    {
        return _parseBase64Binary(lexicalXSDBase64Binary);
    }

    /**
     * @deprecated Method parseHexBinary is deprecated
     */

    public byte[] parseHexBinary(String s)
    {
        int len = s.length();
        if(len % 2 != 0)
            throw new IllegalArgumentException((new StringBuilder()).append("hexBinary needs to be even-length: ").append(s).toString());
        byte out[] = new byte[len / 2];
        for(int i = 0; i < len; i += 2)
        {
            int h = hexToBin(s.charAt(i));
            int l = hexToBin(s.charAt(i + 1));
            if(h == -1 || l == -1)
                throw new IllegalArgumentException((new StringBuilder()).append("contains illegal character for hexBinary: ").append(s).toString());
            out[i / 2] = (byte)(h * 16 + l);
        }

        return out;
    }

    /**
     * @deprecated Method hexToBin is deprecated
     */

    private static int hexToBin(char ch)
    {
        if('0' <= ch && ch <= '9')
            return ch - 48;
        if('A' <= ch && ch <= 'F')
            return (ch - 65) + 10;
        if('a' <= ch && ch <= 'f')
            return (ch - 97) + 10;
        else
            return -1;
    }

    /**
     * @deprecated Method printHexBinary is deprecated
     */

    public String printHexBinary(byte data[])
    {
        StringBuilder r = new StringBuilder(data.length * 2);
        byte abyte0[] = data;
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
        {
            byte b = abyte0[j];
            r.append(hexCode[b >> 4 & 0xf]);
            r.append(hexCode[b & 0xf]);
        }

        return r.toString();
    }

    /**
     * @deprecated Method parseUnsignedInt is deprecated
     */

    public long parseUnsignedInt(String lexicalXSDUnsignedInt)
    {
        return _parseLong(lexicalXSDUnsignedInt);
    }

    /**
     * @deprecated Method printUnsignedInt is deprecated
     */

    public String printUnsignedInt(long val)
    {
        return _printLong(val);
    }

    /**
     * @deprecated Method parseUnsignedShort is deprecated
     */

    public int parseUnsignedShort(String lexicalXSDUnsignedShort)
    {
        return _parseInt(lexicalXSDUnsignedShort);
    }

    /**
     * @deprecated Method parseTime is deprecated
     */

    public Calendar parseTime(String lexicalXSDTime)
    {
        return getDatatypeFactory().newXMLGregorianCalendar(lexicalXSDTime).toGregorianCalendar();
    }

    /**
     * @deprecated Method printTime is deprecated
     */

    public String printTime(Calendar val)
    {
        return CalendarFormatter.doFormat("%h:%m:%s%z", val);
    }

    /**
     * @deprecated Method parseDate is deprecated
     */

    public Calendar parseDate(String lexicalXSDDate)
    {
        return getDatatypeFactory().newXMLGregorianCalendar(lexicalXSDDate).toGregorianCalendar();
    }

    /**
     * @deprecated Method printDate is deprecated
     */

    public String printDate(Calendar val)
    {
        return _printDate(val);
    }

    /**
     * @deprecated Method parseAnySimpleType is deprecated
     */

    public String parseAnySimpleType(String lexicalXSDAnySimpleType)
    {
        return lexicalXSDAnySimpleType;
    }

    /**
     * @deprecated Method printString is deprecated
     */

    public String printString(String val)
    {
        return val;
    }

    /**
     * @deprecated Method printInt is deprecated
     */

    public String printInt(int val)
    {
        return _printInt(val);
    }

    /**
     * @deprecated Method printLong is deprecated
     */

    public String printLong(long val)
    {
        return _printLong(val);
    }

    /**
     * @deprecated Method printDecimal is deprecated
     */

    public String printDecimal(BigDecimal val)
    {
        return _printDecimal(val);
    }

    /**
     * @deprecated Method printDouble is deprecated
     */

    public String printDouble(double v)
    {
        return _printDouble(v);
    }

    /**
     * @deprecated Method printQName is deprecated
     */

    public String printQName(QName val, NamespaceContext nsc)
    {
        return _printQName(val, nsc);
    }

    /**
     * @deprecated Method printBase64Binary is deprecated
     */

    public String printBase64Binary(byte val[])
    {
        return _printBase64Binary(val);
    }

    /**
     * @deprecated Method printUnsignedShort is deprecated
     */

    public String printUnsignedShort(int val)
    {
        return String.valueOf(val);
    }

    /**
     * @deprecated Method printAnySimpleType is deprecated
     */

    public String printAnySimpleType(String val)
    {
        return val;
    }

    /**
     * @deprecated Field theInstance is deprecated
     */
    public static final DatatypeConverterInterface theInstance = new DatatypeConverterImpl();
    private static final byte decodeMap[] = initDecodeMap();
    private static final byte PADDING = 127;
    private static final char encodeMap[] = initEncodeMap();
    private static final Map DF_CACHE = Collections.synchronizedMap(new WeakHashMap());
    /**
     * @deprecated Field hexCode is deprecated
     */
    private static final char hexCode[] = "0123456789ABCDEF".toCharArray();
    static final boolean $assertionsDisabled = !com/sun/xml/bind/DatatypeConverterImpl.desiredAssertionStatus();

}

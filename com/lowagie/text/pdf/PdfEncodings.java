// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            ExtraEncoding, IntHashtable, BaseFont

public class PdfEncodings
{
    private static class SymbolTTConversion
        implements ExtraEncoding
    {

        public byte[] charToByte(char c, String s)
        {
            if((c & 0xff00) == 0 || (c & 0xff00) == 61440)
                return (new byte[] {
                    (byte)c
                });
            else
                return new byte[0];
        }

        public byte[] charToByte(String s, String s1)
        {
            char ac[] = s.toCharArray();
            byte abyte0[] = new byte[ac.length];
            int i = 0;
            int j = ac.length;
            for(int k = 0; k < j; k++)
            {
                char c = ac[k];
                if((c & 0xff00) == 0 || (c & 0xff00) == 61440)
                    abyte0[i++] = (byte)c;
            }

            if(i == j)
            {
                return abyte0;
            } else
            {
                byte abyte1[] = new byte[i];
                System.arraycopy(abyte0, 0, abyte1, 0, i);
                return abyte1;
            }
        }

        public String byteToChar(byte abyte0[], String s)
        {
            return null;
        }

        private SymbolTTConversion()
        {
        }

    }

    private static class SymbolConversion
        implements ExtraEncoding
    {

        public byte[] charToByte(String s, String s1)
        {
            char ac[] = s.toCharArray();
            byte abyte0[] = new byte[ac.length];
            int i = 0;
            int j = ac.length;
            for(int k = 0; k < j; k++)
            {
                char c = ac[k];
                byte byte0 = (byte)translation.get(c);
                if(byte0 != 0)
                    abyte0[i++] = byte0;
            }

            if(i == j)
            {
                return abyte0;
            } else
            {
                byte abyte1[] = new byte[i];
                System.arraycopy(abyte0, 0, abyte1, 0, i);
                return abyte1;
            }
        }

        public byte[] charToByte(char c, String s)
        {
            byte byte0 = (byte)translation.get(c);
            if(byte0 != 0)
                return (new byte[] {
                    byte0
                });
            else
                return new byte[0];
        }

        public String byteToChar(byte abyte0[], String s)
        {
            return null;
        }

        private static final IntHashtable t1;
        private static final IntHashtable t2;
        private IntHashtable translation;
        private static final char table1[] = {
            ' ', '!', '\u2200', '#', '\u2203', '%', '&', '\u220B', '(', ')', 
            '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', 
            '4', '5', '6', '7', '8', '9', ':', ';', '<', '=', 
            '>', '?', '\u2245', '\u0391', '\u0392', '\u03A7', '\u0394', '\u0395', '\u03A6', '\u0393', 
            '\u0397', '\u0399', '\u03D1', '\u039A', '\u039B', '\u039C', '\u039D', '\u039F', '\u03A0', '\u0398', 
            '\u03A1', '\u03A3', '\u03A4', '\u03A5', '\u03C2', '\u03A9', '\u039E', '\u03A8', '\u0396', '[', 
            '\u2234', ']', '\u22A5', '_', '\u0305', '\u03B1', '\u03B2', '\u03C7', '\u03B4', '\u03B5', 
            '\u03D5', '\u03B3', '\u03B7', '\u03B9', '\u03C6', '\u03BA', '\u03BB', '\u03BC', '\u03BD', '\u03BF', 
            '\u03C0', '\u03B8', '\u03C1', '\u03C3', '\u03C4', '\u03C5', '\u03D6', '\u03C9', '\u03BE', '\u03C8', 
            '\u03B6', '{', '|', '}', '~', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\u20AC', '\u03D2', 
            '\u2032', '\u2264', '\u2044', '\u221E', '\u0192', '\u2663', '\u2666', '\u2665', '\u2660', '\u2194', 
            '\u2190', '\u2191', '\u2192', '\u2193', '\260', '\261', '\u2033', '\u2265', '\327', '\u221D', 
            '\u2202', '\u2022', '\367', '\u2260', '\u2261', '\u2248', '\u2026', '\u2502', '\u2500', '\u21B5', 
            '\u2135', '\u2111', '\u211C', '\u2118', '\u2297', '\u2295', '\u2205', '\u2229', '\u222A', '\u2283', 
            '\u2287', '\u2284', '\u2282', '\u2286', '\u2208', '\u2209', '\u2220', '\u2207', '\256', '\251', 
            '\u2122', '\u220F', '\u221A', '\u2022', '\254', '\u2227', '\u2228', '\u21D4', '\u21D0', '\u21D1', 
            '\u21D2', '\u21D3', '\u25CA', '\u2329', '\0', '\0', '\0', '\u2211', '\u239B', '\u239C', 
            '\u239D', '\u23A1', '\u23A2', '\u23A3', '\u23A7', '\u23A8', '\u23A9', '\u23AA', '\0', '\u232A', 
            '\u222B', '\u2320', '\u23AE', '\u2321', '\u239E', '\u239F', '\u23A0', '\u23A4', '\u23A5', '\u23A6', 
            '\u23AB', '\u23AC', '\u23AD', '\0'
        };
        private static final char table2[] = {
            ' ', '\u2701', '\u2702', '\u2703', '\u2704', '\u260E', '\u2706', '\u2707', '\u2708', '\u2709', 
            '\u261B', '\u261E', '\u270C', '\u270D', '\u270E', '\u270F', '\u2710', '\u2711', '\u2712', '\u2713', 
            '\u2714', '\u2715', '\u2716', '\u2717', '\u2718', '\u2719', '\u271A', '\u271B', '\u271C', '\u271D', 
            '\u271E', '\u271F', '\u2720', '\u2721', '\u2722', '\u2723', '\u2724', '\u2725', '\u2726', '\u2727', 
            '\u2605', '\u2729', '\u272A', '\u272B', '\u272C', '\u272D', '\u272E', '\u272F', '\u2730', '\u2731', 
            '\u2732', '\u2733', '\u2734', '\u2735', '\u2736', '\u2737', '\u2738', '\u2739', '\u273A', '\u273B', 
            '\u273C', '\u273D', '\u273E', '\u273F', '\u2740', '\u2741', '\u2742', '\u2743', '\u2744', '\u2745', 
            '\u2746', '\u2747', '\u2748', '\u2749', '\u274A', '\u274B', '\u25CF', '\u274D', '\u25A0', '\u274F', 
            '\u2750', '\u2751', '\u2752', '\u25B2', '\u25BC', '\u25C6', '\u2756', '\u25D7', '\u2758', '\u2759', 
            '\u275A', '\u275B', '\u275C', '\u275D', '\u275E', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', 
            '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\0', '\u2761', 
            '\u2762', '\u2763', '\u2764', '\u2765', '\u2766', '\u2767', '\u2663', '\u2666', '\u2665', '\u2660', 
            '\u2460', '\u2461', '\u2462', '\u2463', '\u2464', '\u2465', '\u2466', '\u2467', '\u2468', '\u2469', 
            '\u2776', '\u2777', '\u2778', '\u2779', '\u277A', '\u277B', '\u277C', '\u277D', '\u277E', '\u277F', 
            '\u2780', '\u2781', '\u2782', '\u2783', '\u2784', '\u2785', '\u2786', '\u2787', '\u2788', '\u2789', 
            '\u278A', '\u278B', '\u278C', '\u278D', '\u278E', '\u278F', '\u2790', '\u2791', '\u2792', '\u2793', 
            '\u2794', '\u2192', '\u2194', '\u2195', '\u2798', '\u2799', '\u279A', '\u279B', '\u279C', '\u279D', 
            '\u279E', '\u279F', '\u27A0', '\u27A1', '\u27A2', '\u27A3', '\u27A4', '\u27A5', '\u27A6', '\u27A7', 
            '\u27A8', '\u27A9', '\u27AA', '\u27AB', '\u27AC', '\u27AD', '\u27AE', '\u27AF', '\0', '\u27B1', 
            '\u27B2', '\u27B3', '\u27B4', '\u27B5', '\u27B6', '\u27B7', '\u27B8', '\u27B9', '\u27BA', '\u27BB', 
            '\u27BC', '\u27BD', '\u27BE', '\0'
        };

        static 
        {
            t1 = new IntHashtable();
            t2 = new IntHashtable();
            for(int i = 0; i < table1.length; i++)
            {
                char c = table1[i];
                if(c != 0)
                    t1.put(c, i + 32);
            }

            for(int j = 0; j < table2.length; j++)
            {
                char c1 = table2[j];
                if(c1 != 0)
                    t2.put(c1, j + 32);
            }

        }

        SymbolConversion(boolean flag)
        {
            if(flag)
                translation = t1;
            else
                translation = t2;
        }
    }

    private static class Cp437Conversion
        implements ExtraEncoding
    {

        public byte[] charToByte(String s, String s1)
        {
            char ac[] = s.toCharArray();
            byte abyte0[] = new byte[ac.length];
            int i = 0;
            int j = ac.length;
            for(int k = 0; k < j; k++)
            {
                char c = ac[k];
                if(c < '\200')
                {
                    abyte0[i++] = (byte)c;
                    continue;
                }
                byte byte0 = (byte)c2b.get(c);
                if(byte0 != 0)
                    abyte0[i++] = byte0;
            }

            if(i == j)
            {
                return abyte0;
            } else
            {
                byte abyte1[] = new byte[i];
                System.arraycopy(abyte0, 0, abyte1, 0, i);
                return abyte1;
            }
        }

        public byte[] charToByte(char c, String s)
        {
            if(c < '\200')
                return (new byte[] {
                    (byte)c
                });
            byte byte0 = (byte)c2b.get(c);
            if(byte0 != 0)
                return (new byte[] {
                    byte0
                });
            else
                return new byte[0];
        }

        public String byteToChar(byte abyte0[], String s)
        {
            int i = abyte0.length;
            char ac[] = new char[i];
            int j = 0;
            for(int k = 0; k < i; k++)
            {
                int l = abyte0[k] & 0xff;
                if(l < 32)
                    continue;
                if(l < 128)
                {
                    ac[j++] = (char)l;
                } else
                {
                    char c = table[l - 128];
                    ac[j++] = c;
                }
            }

            return new String(ac, 0, j);
        }

        private static IntHashtable c2b;
        private static final char table[] = {
            '\307', '\374', '\351', '\342', '\344', '\340', '\345', '\347', '\352', '\353', 
            '\350', '\357', '\356', '\354', '\304', '\305', '\311', '\346', '\306', '\364', 
            '\366', '\362', '\373', '\371', '\377', '\326', '\334', '\242', '\243', '\245', 
            '\u20A7', '\u0192', '\341', '\355', '\363', '\372', '\361', '\321', '\252', '\272', 
            '\277', '\u2310', '\254', '\275', '\274', '\241', '\253', '\273', '\u2591', '\u2592', 
            '\u2593', '\u2502', '\u2524', '\u2561', '\u2562', '\u2556', '\u2555', '\u2563', '\u2551', '\u2557', 
            '\u255D', '\u255C', '\u255B', '\u2510', '\u2514', '\u2534', '\u252C', '\u251C', '\u2500', '\u253C', 
            '\u255E', '\u255F', '\u255A', '\u2554', '\u2569', '\u2566', '\u2560', '\u2550', '\u256C', '\u2567', 
            '\u2568', '\u2564', '\u2565', '\u2559', '\u2558', '\u2552', '\u2553', '\u256B', '\u256A', '\u2518', 
            '\u250C', '\u2588', '\u2584', '\u258C', '\u2590', '\u2580', '\u03B1', '\337', '\u0393', '\u03C0', 
            '\u03A3', '\u03C3', '\265', '\u03C4', '\u03A6', '\u0398', '\u03A9', '\u03B4', '\u221E', '\u03C6', 
            '\u03B5', '\u2229', '\u2261', '\261', '\u2265', '\u2264', '\u2320', '\u2321', '\367', '\u2248', 
            '\260', '\u2219', '\267', '\u221A', '\u207F', '\262', '\u25A0', '\240'
        };

        static 
        {
            c2b = new IntHashtable();
            for(int i = 0; i < table.length; i++)
                c2b.put(table[i], i + 128);

        }

        private Cp437Conversion()
        {
        }

    }

    private static class WingdingsConversion
        implements ExtraEncoding
    {

        public byte[] charToByte(char c, String s)
        {
            if(c == ' ')
                return (new byte[] {
                    (byte)c
                });
            if(c >= '\u2701' && c <= '\u27BE')
            {
                byte byte0 = table[c - 9984];
                if(byte0 != 0)
                    return (new byte[] {
                        byte0
                    });
            }
            return new byte[0];
        }

        public byte[] charToByte(String s, String s1)
        {
            char ac[] = s.toCharArray();
            byte abyte0[] = new byte[ac.length];
            int i = 0;
            int j = ac.length;
            for(int k = 0; k < j; k++)
            {
                char c = ac[k];
                if(c == ' ')
                {
                    abyte0[i++] = (byte)c;
                    continue;
                }
                if(c < '\u2701' || c > '\u27BE')
                    continue;
                byte byte0 = table[c - 9984];
                if(byte0 != 0)
                    abyte0[i++] = byte0;
            }

            if(i == j)
            {
                return abyte0;
            } else
            {
                byte abyte1[] = new byte[i];
                System.arraycopy(abyte0, 0, abyte1, 0, i);
                return abyte1;
            }
        }

        public String byteToChar(byte abyte0[], String s)
        {
            return null;
        }

        private static final byte table[] = {
            0, 35, 34, 0, 0, 0, 41, 62, 81, 42, 
            0, 0, 65, 63, 0, 0, 0, 0, 0, -4, 
            0, 0, 0, -5, 0, 0, 0, 0, 0, 0, 
            86, 0, 88, 89, 0, 0, 0, 0, 0, 0, 
            0, 0, -75, 0, 0, 0, 0, 0, -74, 0, 
            0, 0, -83, -81, -84, 0, 0, 0, 0, 0, 
            0, 0, 0, 124, 123, 0, 0, 0, 84, 0, 
            0, 0, 0, 0, 0, 0, 0, -90, 0, 0, 
            0, 113, 114, 0, 0, 0, 117, 0, 0, 0, 
            0, 0, 0, 125, 126, 0, 0, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, -116, -115, 
            -114, -113, -112, -111, -110, -109, -108, -107, -127, -126, 
            -125, -124, -123, -122, -121, -120, -119, -118, -116, -115, 
            -114, -113, -112, -111, -110, -109, -108, -107, -24, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, -24, -40, 0, 0, -60, -58, 0, 0, -16, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, -36, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0
        };


        private WingdingsConversion()
        {
        }

    }


    public PdfEncodings()
    {
    }

    public static final byte[] convertToBytes(String s, String s1)
    {
        if(s == null)
            return new byte[0];
        if(s1 == null || s1.length() == 0)
        {
            int i = s.length();
            byte abyte0[] = new byte[i];
            for(int j = 0; j < i; j++)
                abyte0[j] = (byte)s.charAt(j);

            return abyte0;
        }
        ExtraEncoding extraencoding = (ExtraEncoding)extraEncodings.get(s1.toLowerCase());
        if(extraencoding != null)
        {
            byte abyte1[] = extraencoding.charToByte(s, s1);
            if(abyte1 != null)
                return abyte1;
        }
        IntHashtable inthashtable = null;
        if(s1.equals("Cp1252"))
            inthashtable = winansi;
        else
        if(s1.equals("PDF"))
            inthashtable = pdfEncoding;
        if(inthashtable != null)
        {
            char ac[] = s.toCharArray();
            int k = ac.length;
            int i1 = 0;
            byte abyte3[] = new byte[k];
            boolean flag = false;
            for(int i2 = 0; i2 < k; i2++)
            {
                char c1 = ac[i2];
                int k1;
                if(c1 < '\200' || c1 > '\240' && c1 <= '\377')
                    k1 = c1;
                else
                    k1 = inthashtable.get(c1);
                if(k1 != 0)
                    abyte3[i1++] = (byte)k1;
            }

            if(i1 == k)
            {
                return abyte3;
            } else
            {
                byte abyte4[] = new byte[i1];
                System.arraycopy(abyte3, 0, abyte4, 0, i1);
                return abyte4;
            }
        }
        if(s1.equals("UnicodeBig"))
        {
            char ac1[] = s.toCharArray();
            int l = ac1.length;
            byte abyte2[] = new byte[ac1.length * 2 + 2];
            abyte2[0] = -2;
            abyte2[1] = -1;
            int j1 = 2;
            for(int l1 = 0; l1 < l; l1++)
            {
                char c = ac1[l1];
                abyte2[j1++] = (byte)(c >> 8);
                abyte2[j1++] = (byte)(c & 0xff);
            }

            return abyte2;
        }
        try
        {
            return s.getBytes(s1);
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            throw new ExceptionConverter(unsupportedencodingexception);
        }
    }

    public static final byte[] convertToBytes(char c, String s)
    {
        if(s == null || s.length() == 0)
            return (new byte[] {
                (byte)c
            });
        ExtraEncoding extraencoding = (ExtraEncoding)extraEncodings.get(s.toLowerCase());
        if(extraencoding != null)
        {
            byte abyte0[] = extraencoding.charToByte(c, s);
            if(abyte0 != null)
                return abyte0;
        }
        IntHashtable inthashtable = null;
        if(s.equals("Cp1252"))
            inthashtable = winansi;
        else
        if(s.equals("PDF"))
            inthashtable = pdfEncoding;
        if(inthashtable != null)
        {
            int i = 0;
            if(c < '\200' || c > '\240' && c <= '\377')
                i = c;
            else
                i = inthashtable.get(c);
            if(i != 0)
                return (new byte[] {
                    (byte)i
                });
            else
                return new byte[0];
        }
        if(s.equals("UnicodeBig"))
        {
            byte abyte1[] = new byte[4];
            abyte1[0] = -2;
            abyte1[1] = -1;
            abyte1[2] = (byte)(c >> 8);
            abyte1[3] = (byte)(c & 0xff);
            return abyte1;
        }
        try
        {
            return String.valueOf(c).getBytes(s);
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            throw new ExceptionConverter(unsupportedencodingexception);
        }
    }

    public static final String convertToString(byte abyte0[], String s)
    {
        if(abyte0 == null)
            return "";
        if(s == null || s.length() == 0)
        {
            char ac[] = new char[abyte0.length];
            for(int i = 0; i < abyte0.length; i++)
                ac[i] = (char)(abyte0[i] & 0xff);

            return new String(ac);
        }
        ExtraEncoding extraencoding = (ExtraEncoding)extraEncodings.get(s.toLowerCase());
        if(extraencoding != null)
        {
            String s1 = extraencoding.byteToChar(abyte0, s);
            if(s1 != null)
                return s1;
        }
        char ac1[] = null;
        if(s.equals("Cp1252"))
            ac1 = winansiByteToChar;
        else
        if(s.equals("PDF"))
            ac1 = pdfEncodingByteToChar;
        if(ac1 != null)
        {
            int j = abyte0.length;
            char ac2[] = new char[j];
            for(int k = 0; k < j; k++)
                ac2[k] = ac1[abyte0[k] & 0xff];

            return new String(ac2);
        }
        try
        {
            return new String(abyte0, s);
        }
        catch(UnsupportedEncodingException unsupportedencodingexception)
        {
            throw new ExceptionConverter(unsupportedencodingexception);
        }
    }

    public static boolean isPdfDocEncoding(String s)
    {
        if(s == null)
            return true;
        int i = s.length();
        for(int j = 0; j < i; j++)
        {
            char c = s.charAt(j);
            if(c >= '\200' && (c <= '\240' || c > '\377') && !pdfEncoding.containsKey(c))
                return false;
        }

        return true;
    }

    public static void clearCmap(String s)
    {
        synchronized(cmaps)
        {
            if(s.length() == 0)
                cmaps.clear();
            else
                cmaps.remove(s);
        }
    }

    public static void loadCmap(String s, byte abyte0[][])
    {
        try
        {
            char ac[][] = (char[][])null;
            synchronized(cmaps)
            {
                ac = (char[][])cmaps.get(s);
            }
            if(ac == null)
            {
                char ac1[][] = readCmap(s, abyte0);
                synchronized(cmaps)
                {
                    cmaps.put(s, ac1);
                }
            }
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static String convertCmap(String s, byte abyte0[])
    {
        return convertCmap(s, abyte0, 0, abyte0.length);
    }

    public static String convertCmap(String s, byte abyte0[], int i, int j)
    {
        try
        {
            char ac[][] = (char[][])null;
            synchronized(cmaps)
            {
                ac = (char[][])cmaps.get(s);
            }
            if(ac == null)
            {
                ac = readCmap(s, (byte[][])(byte[][])null);
                synchronized(cmaps)
                {
                    cmaps.put(s, ac);
                }
            }
            return decodeSequence(abyte0, i, j, ac);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    static String decodeSequence(byte abyte0[], int i, int j, char ac[][])
    {
        StringBuffer stringbuffer = new StringBuffer();
        int k = i + j;
        int l = 0;
        for(int i1 = i; i1 < k; i1++)
        {
            int j1 = abyte0[i1] & 0xff;
            char ac1[] = ac[l];
            int k1 = ac1[j1];
            if((k1 & 0x8000) == 0)
            {
                stringbuffer.append((char)k1);
                l = 0;
            } else
            {
                l = k1 & 0x7fff;
            }
        }

        return stringbuffer.toString();
    }

    static char[][] readCmap(String s, byte abyte0[][])
        throws IOException
    {
        ArrayList arraylist = new ArrayList();
        arraylist.add(new char[256]);
        readCmap(s, arraylist);
        if(abyte0 != null)
        {
            for(int i = 0; i < abyte0.length; i++)
                encodeSequence(abyte0[i].length, abyte0[i], '\u7FFF', arraylist);

        }
        char ac[][] = new char[arraylist.size()][];
        return (char[][])arraylist.toArray(ac);
    }

    static void readCmap(String s, ArrayList arraylist)
        throws IOException
    {
        String s1 = "com/lowagie/text/pdf/fonts/cmaps/" + s;
        InputStream inputstream = BaseFont.getResourceStream(s1);
        if(inputstream == null)
        {
            throw new IOException("The Cmap " + s + " was not found.");
        } else
        {
            encodeStream(inputstream, arraylist);
            inputstream.close();
            return;
        }
    }

    static void encodeStream(InputStream inputstream, ArrayList arraylist)
        throws IOException
    {
        BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(inputstream, "iso-8859-1"));
        Object obj = null;
        int i = 0;
        byte abyte0[] = new byte[7];
        do
        {
            String s;
            if((s = bufferedreader.readLine()) == null)
                break;
            if(s.length() >= 6)
                switch(i)
                {
                default:
                    break;

                case 0: // '\0'
                    if(s.indexOf("begincidrange") >= 0)
                    {
                        i = 1;
                        break;
                    }
                    if(s.indexOf("begincidchar") >= 0)
                    {
                        i = 2;
                        break;
                    }
                    if(s.indexOf("usecmap") >= 0)
                    {
                        StringTokenizer stringtokenizer = new StringTokenizer(s);
                        String s1 = stringtokenizer.nextToken();
                        readCmap(s1.substring(1), arraylist);
                    }
                    break;

                case 1: // '\001'
                    if(s.indexOf("endcidrange") >= 0)
                    {
                        i = 0;
                    } else
                    {
                        StringTokenizer stringtokenizer1 = new StringTokenizer(s);
                        String s2 = stringtokenizer1.nextToken();
                        int j = s2.length() / 2 - 1;
                        long l = Long.parseLong(s2.substring(1, s2.length() - 1), 16);
                        s2 = stringtokenizer1.nextToken();
                        long l2 = Long.parseLong(s2.substring(1, s2.length() - 1), 16);
                        s2 = stringtokenizer1.nextToken();
                        int j1 = Integer.parseInt(s2);
                        long l3 = l;
                        while(l3 <= l2) 
                        {
                            breakLong(l3, j, abyte0);
                            encodeSequence(j, abyte0, (char)j1, arraylist);
                            j1++;
                            l3++;
                        }
                    }
                    break;

                case 2: // '\002'
                    if(s.indexOf("endcidchar") >= 0)
                    {
                        i = 0;
                    } else
                    {
                        StringTokenizer stringtokenizer2 = new StringTokenizer(s);
                        String s3 = stringtokenizer2.nextToken();
                        int k = s3.length() / 2 - 1;
                        long l1 = Long.parseLong(s3.substring(1, s3.length() - 1), 16);
                        s3 = stringtokenizer2.nextToken();
                        int i1 = Integer.parseInt(s3);
                        breakLong(l1, k, abyte0);
                        encodeSequence(k, abyte0, (char)i1, arraylist);
                    }
                    break;
                }
        } while(true);
    }

    static void breakLong(long l, int i, byte abyte0[])
    {
        for(int j = 0; j < i; j++)
            abyte0[j] = (byte)(int)(l >> (i - 1 - j) * 8);

    }

    static void encodeSequence(int i, byte abyte0[], char c, ArrayList arraylist)
    {
        i--;
        int j = 0;
        for(int k = 0; k < i; k++)
        {
            char ac1[] = (char[])arraylist.get(j);
            int i1 = abyte0[k] & 0xff;
            char c2 = ac1[i1];
            if(c2 != 0 && (c2 & 0x8000) == 0)
                throw new RuntimeException("Inconsistent mapping.");
            if(c2 == 0)
            {
                arraylist.add(new char[256]);
                c2 = (char)(arraylist.size() - 1 | 0x8000);
                ac1[i1] = c2;
            }
            j = c2 & 0x7fff;
        }

        char ac[] = (char[])arraylist.get(j);
        int l = abyte0[i] & 0xff;
        char c1 = ac[l];
        if((c1 & 0x8000) != 0)
        {
            throw new RuntimeException("Inconsistent mapping.");
        } else
        {
            ac[l] = c;
            return;
        }
    }

    public static void addExtraEncoding(String s, ExtraEncoding extraencoding)
    {
        synchronized(extraEncodings)
        {
            HashMap hashmap1 = (HashMap)extraEncodings.clone();
            hashmap1.put(s.toLowerCase(), extraencoding);
            extraEncodings = hashmap1;
        }
    }

    protected static final int CIDNONE = 0;
    protected static final int CIDRANGE = 1;
    protected static final int CIDCHAR = 2;
    static final char winansiByteToChar[] = {
        '\0', '\001', '\002', '\003', '\004', '\005', '\006', '\007', '\b', '\t', 
        '\n', '\013', '\f', '\r', '\016', '\017', '\020', '\021', '\022', '\023', 
        '\024', '\025', '\026', '\027', '\030', '\031', '\032', '\033', '\034', '\035', 
        '\036', '\037', ' ', '!', '"', '#', '$', '%', '&', '\'', 
        '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', 
        '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', 
        '<', '=', '>', '?', '@', 'A', 'B', 'C', 'D', 'E', 
        'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 
        'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 
        'Z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 
        'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 
        'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 
        'x', 'y', 'z', '{', '|', '}', '~', '\177', '\u20AC', '\uFFFD', 
        '\u201A', '\u0192', '\u201E', '\u2026', '\u2020', '\u2021', '\u02C6', '\u2030', '\u0160', '\u2039', 
        '\u0152', '\uFFFD', '\u017D', '\uFFFD', '\uFFFD', '\u2018', '\u2019', '\u201C', '\u201D', '\u2022', 
        '\u2013', '\u2014', '\u02DC', '\u2122', '\u0161', '\u203A', '\u0153', '\uFFFD', '\u017E', '\u0178', 
        '\240', '\241', '\242', '\243', '\244', '\245', '\246', '\247', '\250', '\251', 
        '\252', '\253', '\254', '\255', '\256', '\257', '\260', '\261', '\262', '\263', 
        '\264', '\265', '\266', '\267', '\270', '\271', '\272', '\273', '\274', '\275', 
        '\276', '\277', '\300', '\301', '\302', '\303', '\304', '\305', '\306', '\307', 
        '\310', '\311', '\312', '\313', '\314', '\315', '\316', '\317', '\320', '\321', 
        '\322', '\323', '\324', '\325', '\326', '\327', '\330', '\331', '\332', '\333', 
        '\334', '\335', '\336', '\337', '\340', '\341', '\342', '\343', '\344', '\345', 
        '\346', '\347', '\350', '\351', '\352', '\353', '\354', '\355', '\356', '\357', 
        '\360', '\361', '\362', '\363', '\364', '\365', '\366', '\367', '\370', '\371', 
        '\372', '\373', '\374', '\375', '\376', '\377'
    };
    static final char pdfEncodingByteToChar[] = {
        '\0', '\001', '\002', '\003', '\004', '\005', '\006', '\007', '\b', '\t', 
        '\n', '\013', '\f', '\r', '\016', '\017', '\020', '\021', '\022', '\023', 
        '\024', '\025', '\026', '\027', '\030', '\031', '\032', '\033', '\034', '\035', 
        '\036', '\037', ' ', '!', '"', '#', '$', '%', '&', '\'', 
        '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', 
        '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', 
        '<', '=', '>', '?', '@', 'A', 'B', 'C', 'D', 'E', 
        'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 
        'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 
        'Z', '[', '\\', ']', '^', '_', '`', 'a', 'b', 'c', 
        'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 
        'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 
        'x', 'y', 'z', '{', '|', '}', '~', '\177', '\u2022', '\u2020', 
        '\u2021', '\u2026', '\u2014', '\u2013', '\u0192', '\u2044', '\u2039', '\u203A', '\u2212', '\u2030', 
        '\u201E', '\u201C', '\u201D', '\u2018', '\u2019', '\u201A', '\u2122', '\uFB01', '\uFB02', '\u0141', 
        '\u0152', '\u0160', '\u0178', '\u017D', '\u0131', '\u0142', '\u0153', '\u0161', '\u017E', '\uFFFD', 
        '\u20AC', '\241', '\242', '\243', '\244', '\245', '\246', '\247', '\250', '\251', 
        '\252', '\253', '\254', '\255', '\256', '\257', '\260', '\261', '\262', '\263', 
        '\264', '\265', '\266', '\267', '\270', '\271', '\272', '\273', '\274', '\275', 
        '\276', '\277', '\300', '\301', '\302', '\303', '\304', '\305', '\306', '\307', 
        '\310', '\311', '\312', '\313', '\314', '\315', '\316', '\317', '\320', '\321', 
        '\322', '\323', '\324', '\325', '\326', '\327', '\330', '\331', '\332', '\333', 
        '\334', '\335', '\336', '\337', '\340', '\341', '\342', '\343', '\344', '\345', 
        '\346', '\347', '\350', '\351', '\352', '\353', '\354', '\355', '\356', '\357', 
        '\360', '\361', '\362', '\363', '\364', '\365', '\366', '\367', '\370', '\371', 
        '\372', '\373', '\374', '\375', '\376', '\377'
    };
    static final IntHashtable winansi;
    static final IntHashtable pdfEncoding;
    static HashMap extraEncodings = new HashMap();
    static final HashMap cmaps = new HashMap();
    public static final byte CRLF_CID_NEWLINE[][] = {
        {
            10
        }, {
            13, 10
        }
    };

    static 
    {
        winansi = new IntHashtable();
        pdfEncoding = new IntHashtable();
        for(int i = 128; i < 161; i++)
        {
            char c = winansiByteToChar[i];
            if(c != '\uFFFD')
                winansi.put(c, i);
        }

        for(int j = 128; j < 161; j++)
        {
            char c1 = pdfEncodingByteToChar[j];
            if(c1 != '\uFFFD')
                pdfEncoding.put(c1, j);
        }

        addExtraEncoding("Wingdings", new WingdingsConversion());
        addExtraEncoding("Symbol", new SymbolConversion(true));
        addExtraEncoding("ZapfDingbats", new SymbolConversion(false));
        addExtraEncoding("SymbolTT", new SymbolTTConversion());
        addExtraEncoding("Cp437", new Cp437Conversion());
    }
}

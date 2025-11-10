// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.stream;

import java.io.File;
import java.io.UnsupportedEncodingException;

class FilePathToURI
{

    FilePathToURI()
    {
    }

    public static String filepath2URI(String s)
    {
        if(s == null)
            return null;
        char c = File.separatorChar;
        s = s.replace(c, '/');
        int i = s.length();
        StringBuffer stringbuffer = new StringBuffer(i * 3);
        stringbuffer.append("file://");
        if(i >= 2 && s.charAt(1) == ':')
        {
            char c1 = Character.toUpperCase(s.charAt(0));
            if(c1 >= 'A' && c1 <= 'Z')
                stringbuffer.append('/');
        }
        int i1;
        for(i1 = 0; i1 < i; i1++)
        {
            int k = s.charAt(i1);
            if(k >= 128)
                break;
            if(gNeedEscaping[k])
            {
                stringbuffer.append('%');
                stringbuffer.append(gAfterEscaping1[k]);
                stringbuffer.append(gAfterEscaping2[k]);
            } else
            {
                stringbuffer.append((char)k);
            }
        }

        if(i1 < i)
        {
            byte abyte0[] = null;
            try
            {
                abyte0 = s.substring(i1).getBytes("UTF-8");
            }
            catch(UnsupportedEncodingException unsupportedencodingexception)
            {
                return s;
            }
            int j = abyte0.length;
            for(int j1 = 0; j1 < j; j1++)
            {
                byte byte0 = abyte0[j1];
                if(byte0 < 0)
                {
                    int l = byte0 + 256;
                    stringbuffer.append('%');
                    stringbuffer.append(gHexChs[l >> 4]);
                    stringbuffer.append(gHexChs[l & 0xf]);
                } else
                if(gNeedEscaping[byte0])
                {
                    stringbuffer.append('%');
                    stringbuffer.append(gAfterEscaping1[byte0]);
                    stringbuffer.append(gAfterEscaping2[byte0]);
                } else
                {
                    stringbuffer.append((char)byte0);
                }
            }

        }
        return stringbuffer.toString();
    }

    private static boolean gNeedEscaping[];
    private static char gAfterEscaping1[];
    private static char gAfterEscaping2[];
    private static char gHexChs[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        'A', 'B', 'C', 'D', 'E', 'F'
    };

    static 
    {
        gNeedEscaping = new boolean[128];
        gAfterEscaping1 = new char[128];
        gAfterEscaping2 = new char[128];
        for(int i = 0; i <= 31; i++)
        {
            gNeedEscaping[i] = true;
            gAfterEscaping1[i] = gHexChs[i >> 4];
            gAfterEscaping2[i] = gHexChs[i & 0xf];
        }

        gNeedEscaping[127] = true;
        gAfterEscaping1[127] = '7';
        gAfterEscaping2[127] = 'F';
        char ac[] = {
            ' ', '<', '>', '#', '%', '"', '{', '}', '|', '\\', 
            '^', '~', '[', ']', '`'
        };
        int j = ac.length;
        for(int k = 0; k < j; k++)
        {
            char c = ac[k];
            gNeedEscaping[c] = true;
            gAfterEscaping1[c] = gHexChs[c >> 4];
            gAfterEscaping2[c] = gHexChs[c & 0xf];
        }

    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf.hyphenation:
//            TernaryTree, ByteVector, SimplePatternParser, Hyphenation, 
//            PatternConsumer, CharVector

public class HyphenationTree extends TernaryTree
    implements PatternConsumer
{

    public HyphenationTree()
    {
        stoplist = new HashMap(23);
        classmap = new TernaryTree();
        vspace = new ByteVector();
        vspace.alloc(1);
    }

    protected int packValues(String s)
    {
        int j = s.length();
        int k = (j & 1) != 1 ? (j >> 1) + 1 : (j >> 1) + 2;
        int l = vspace.alloc(k);
        byte abyte0[] = vspace.getArray();
        for(int i = 0; i < j; i++)
        {
            int i1 = i >> 1;
            byte byte0 = (byte)((s.charAt(i) - 48) + 1 & 0xf);
            if((i & 1) == 1)
                abyte0[i1 + l] = (byte)(abyte0[i1 + l] | byte0);
            else
                abyte0[i1 + l] = (byte)(byte0 << 4);
        }

        abyte0[(k - 1) + l] = 0;
        return l;
    }

    protected String unpackValues(int i)
    {
        StringBuffer stringbuffer = new StringBuffer();
        byte byte0 = vspace.get(i++);
        do
        {
            if(byte0 == 0)
                break;
            char c = (char)(((byte0 >>> 4) - 1) + 48);
            stringbuffer.append(c);
            c = (char)(byte0 & 0xf);
            if(c == 0)
                break;
            c = (char)((c - 1) + 48);
            stringbuffer.append(c);
            byte0 = vspace.get(i++);
        } while(true);
        return stringbuffer.toString();
    }

    public void loadSimplePatterns(InputStream inputstream)
    {
        SimplePatternParser simplepatternparser = new SimplePatternParser();
        ivalues = new TernaryTree();
        simplepatternparser.parse(inputstream, this);
        trimToSize();
        vspace.trimToSize();
        classmap.trimToSize();
        ivalues = null;
    }

    public String findPattern(String s)
    {
        int i = super.find(s);
        if(i >= 0)
            return unpackValues(i);
        else
            return "";
    }

    protected int hstrcmp(char ac[], int i, char ac1[], int j)
    {
        for(; ac[i] == ac1[j]; j++)
        {
            if(ac[i] == 0)
                return 0;
            i++;
        }

        if(ac1[j] == 0)
            return 0;
        else
            return ac[i] - ac1[j];
    }

    protected byte[] getValues(int i)
    {
        StringBuffer stringbuffer = new StringBuffer();
        byte byte0 = vspace.get(i++);
        do
        {
            if(byte0 == 0)
                break;
            char c = (char)((byte0 >>> 4) - 1);
            stringbuffer.append(c);
            c = (char)(byte0 & 0xf);
            if(c == 0)
                break;
            c--;
            stringbuffer.append(c);
            byte0 = vspace.get(i++);
        } while(true);
        byte abyte0[] = new byte[stringbuffer.length()];
        for(int j = 0; j < abyte0.length; j++)
            abyte0[j] = (byte)stringbuffer.charAt(j);

        return abyte0;
    }

    protected void searchPatterns(char ac[], int i, byte abyte0[])
    {
        int j = i;
        char c2 = ac[j];
        char c = root;
label0:
        do
        {
            if(c <= 0 || c >= sc.length)
                break;
            if(sc[c] == '\uFFFF')
            {
                if(hstrcmp(ac, j, kv.getArray(), lo[c]) == 0)
                {
                    byte abyte1[] = getValues(eq[c]);
                    int k = i;
                    for(int i1 = 0; i1 < abyte1.length; i1++)
                    {
                        if(k < abyte0.length && abyte1[i1] > abyte0[k])
                            abyte0[k] = abyte1[i1];
                        k++;
                    }

                }
                return;
            }
            int l = c2 - sc[c];
            if(l == 0)
            {
                if(c2 == 0)
                    break;
                c2 = ac[++j];
                c = eq[c];
                char c1 = c;
                do
                {
                    if(c1 <= 0 || c1 >= sc.length || sc[c1] == '\uFFFF')
                        continue label0;
                    if(sc[c1] == 0)
                    {
                        byte abyte2[] = getValues(eq[c1]);
                        int j1 = i;
                        int k1 = 0;
                        while(k1 < abyte2.length) 
                        {
                            if(j1 < abyte0.length && abyte2[k1] > abyte0[j1])
                                abyte0[j1] = abyte2[k1];
                            j1++;
                            k1++;
                        }
                        continue label0;
                    }
                    c1 = lo[c1];
                } while(true);
            }
            c = l >= 0 ? hi[c] : lo[c];
        } while(true);
    }

    public Hyphenation hyphenate(String s, int i, int j)
    {
        char ac[] = s.toCharArray();
        return hyphenate(ac, 0, ac.length, i, j);
    }

    public Hyphenation hyphenate(char ac[], int i, int j, int k, int l)
    {
        char ac1[] = new char[j + 3];
        char ac2[] = new char[2];
        int i2 = 0;
        int j2 = j;
        boolean flag = false;
        for(int i1 = 1; i1 <= j; i1++)
        {
            ac2[0] = ac[(i + i1) - 1];
            int k2 = classmap.find(ac2, 0);
            if(k2 < 0)
            {
                if(i1 == 1 + i2)
                    i2++;
                else
                    flag = true;
                j2--;
                continue;
            }
            if(!flag)
                ac1[i1 - i2] = (char)k2;
            else
                return null;
        }

        j = j2;
        if(j < k + l)
            return null;
        int ai[] = new int[j + 1];
        int l2 = 0;
        String s = new String(ac1, 1, j);
        if(stoplist.containsKey(s))
        {
            ArrayList arraylist = (ArrayList)stoplist.get(s);
            int i3 = 0;
            for(int j1 = 0; j1 < arraylist.size(); j1++)
            {
                Object obj = arraylist.get(j1);
                if(obj instanceof String)
                {
                    i3 += ((String)obj).length();
                    if(i3 >= k && i3 < j - l)
                        ai[l2++] = i3 + i2;
                }
            }

        } else
        {
            ac1[0] = '.';
            ac1[j + 1] = '.';
            ac1[j + 2] = '\0';
            byte abyte0[] = new byte[j + 3];
            for(int k1 = 0; k1 < j + 1; k1++)
                searchPatterns(ac1, k1, abyte0);

            for(int l1 = 0; l1 < j; l1++)
                if((abyte0[l1 + 1] & 1) == 1 && l1 >= k && l1 <= j - l)
                    ai[l2++] = l1 + i2;

        }
        if(l2 > 0)
        {
            int ai1[] = new int[l2];
            System.arraycopy(ai, 0, ai1, 0, l2);
            return new Hyphenation(new String(ac, i, j), ai1);
        } else
        {
            return null;
        }
    }

    public void addClass(String s)
    {
        if(s.length() > 0)
        {
            char c = s.charAt(0);
            char ac[] = new char[2];
            ac[1] = '\0';
            for(int i = 0; i < s.length(); i++)
            {
                ac[0] = s.charAt(i);
                classmap.insert(ac, 0, c);
            }

        }
    }

    public void addException(String s, ArrayList arraylist)
    {
        stoplist.put(s, arraylist);
    }

    public void addPattern(String s, String s1)
    {
        int i = ivalues.find(s1);
        if(i <= 0)
        {
            i = packValues(s1);
            ivalues.insert(s1, (char)i);
        }
        insert(s, (char)i);
    }

    public void printStats()
    {
        System.out.println("Value space size = " + Integer.toString(vspace.length()));
        super.printStats();
    }

    private static final long serialVersionUID = 0x944361669cea8548L;
    protected ByteVector vspace;
    protected HashMap stoplist;
    protected TernaryTree classmap;
    private transient TernaryTree ivalues;
}

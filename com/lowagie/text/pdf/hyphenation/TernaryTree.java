// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import java.io.PrintStream;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.Stack;

// Referenced classes of package com.lowagie.text.pdf.hyphenation:
//            CharVector

public class TernaryTree
    implements Cloneable, Serializable
{
    public class Iterator
        implements Enumeration
    {
        private class Item
            implements Cloneable
        {

            public Object clone()
            {
                return new Item(parent, child);
            }

            char parent;
            char child;

            public Item()
            {
                super();
                parent = '\0';
                child = '\0';
            }

            public Item(char c, char c1)
            {
                super();
                parent = c;
                child = c1;
            }
        }


        public void rewind()
        {
            ns.removeAllElements();
            ks.setLength(0);
            cur = root;
            run();
        }

        public Object nextElement()
        {
            String s = curkey;
            cur = up();
            run();
            return s;
        }

        public char getValue()
        {
            if(cur >= 0)
                return eq[cur];
            else
                return '\0';
        }

        public boolean hasMoreElements()
        {
            return cur != -1;
        }

        private int up()
        {
            Item item = new Item();
            char c = '\0';
            if(ns.empty())
                return -1;
            if(cur != 0 && sc[cur] == 0)
                return lo[cur];
            do
            {
                for(boolean flag = true; flag;)
                {
                    Item item1 = (Item)ns.pop();
                    item1.child++;
                    switch(item1.child)
                    {
                    case 1: // '\001'
                        if(sc[item1.parent] != 0)
                        {
                            c = eq[item1.parent];
                            ns.push(item1.clone());
                            ks.append(sc[item1.parent]);
                        } else
                        {
                            item1.child++;
                            ns.push(item1.clone());
                            c = hi[item1.parent];
                        }
                        flag = false;
                        break;

                    case 2: // '\002'
                        c = hi[item1.parent];
                        ns.push(item1.clone());
                        if(ks.length() > 0)
                            ks.setLength(ks.length() - 1);
                        flag = false;
                        break;

                    default:
                        if(ns.empty())
                            return -1;
                        flag = true;
                        break;
                    }
                }

                return c;
            } while(true);
        }

        private int run()
        {
            if(cur == -1)
                return -1;
            boolean flag = false;
            do
            {
                do
                {
                    if(cur == 0)
                        break;
                    if(sc[cur] == '\uFFFF')
                    {
                        flag = true;
                        break;
                    }
                    ns.push(new Item((char)cur, '\0'));
                    if(sc[cur] == 0)
                    {
                        flag = true;
                        break;
                    }
                    cur = lo[cur];
                } while(true);
                if(!flag)
                {
                    cur = up();
                    if(cur == -1)
                        return -1;
                } else
                {
                    StringBuffer stringbuffer = new StringBuffer(ks.toString());
                    if(sc[cur] == '\uFFFF')
                    {
                        for(int i = lo[cur]; kv.get(i) != 0; stringbuffer.append(kv.get(i++)));
                    }
                    curkey = stringbuffer.toString();
                    return 0;
                }
            } while(true);
        }

        int cur;
        String curkey;
        Stack ns;
        StringBuffer ks;

        public Iterator()
        {
            super();
            cur = -1;
            ns = new Stack();
            ks = new StringBuffer();
            rewind();
        }
    }


    TernaryTree()
    {
        init();
    }

    protected void init()
    {
        root = '\0';
        freenode = '\001';
        length = 0;
        lo = new char[2048];
        hi = new char[2048];
        eq = new char[2048];
        sc = new char[2048];
        kv = new CharVector();
    }

    public void insert(String s, char c)
    {
        int i = s.length() + 1;
        if(freenode + i > eq.length)
            redimNodeArrays(eq.length + 2048);
        char ac[] = new char[i--];
        s.getChars(0, i, ac, 0);
        ac[i] = '\0';
        root = insert(root, ac, 0, c);
    }

    public void insert(char ac[], int i, char c)
    {
        int j = strlen(ac) + 1;
        if(freenode + j > eq.length)
            redimNodeArrays(eq.length + 2048);
        root = insert(root, ac, i, c);
    }

    private char insert(char c, char ac[], int i, char c1)
    {
        int j = strlen(ac, i);
        if(c == 0)
        {
            c = freenode++;
            eq[c] = c1;
            length++;
            hi[c] = '\0';
            if(j > 0)
            {
                sc[c] = '\uFFFF';
                lo[c] = (char)kv.alloc(j + 1);
                strcpy(kv.getArray(), lo[c], ac, i);
            } else
            {
                sc[c] = '\0';
                lo[c] = '\0';
            }
            return c;
        }
        if(sc[c] == '\uFFFF')
        {
            char c2 = freenode++;
            lo[c2] = lo[c];
            eq[c2] = eq[c];
            lo[c] = '\0';
            if(j > 0)
            {
                sc[c] = kv.get(lo[c2]);
                eq[c] = c2;
                lo[c2]++;
                if(kv.get(lo[c2]) == 0)
                {
                    lo[c2] = '\0';
                    sc[c2] = '\0';
                    hi[c2] = '\0';
                } else
                {
                    sc[c2] = '\uFFFF';
                }
            } else
            {
                sc[c2] = '\uFFFF';
                hi[c] = c2;
                sc[c] = '\0';
                eq[c] = c1;
                length++;
                return c;
            }
        }
        char c3 = ac[i];
        if(c3 < sc[c])
            lo[c] = insert(lo[c], ac, i, c1);
        else
        if(c3 == sc[c])
        {
            if(c3 != 0)
                eq[c] = insert(eq[c], ac, i + 1, c1);
            else
                eq[c] = c1;
        } else
        {
            hi[c] = insert(hi[c], ac, i, c1);
        }
        return c;
    }

    public static int strcmp(char ac[], int i, char ac1[], int j)
    {
        for(; ac[i] == ac1[j]; j++)
        {
            if(ac[i] == 0)
                return 0;
            i++;
        }

        return ac[i] - ac1[j];
    }

    public static int strcmp(String s, char ac[], int i)
    {
        int l = s.length();
        int j;
        for(j = 0; j < l; j++)
        {
            int k = s.charAt(j) - ac[i + j];
            if(k != 0)
                return k;
            if(ac[i + j] == 0)
                return k;
        }

        if(ac[i + j] != 0)
            return -ac[i + j];
        else
            return 0;
    }

    public static void strcpy(char ac[], int i, char ac1[], int j)
    {
        for(; ac1[j] != 0; ac[i++] = ac1[j++]);
        ac[i] = '\0';
    }

    public static int strlen(char ac[], int i)
    {
        int j = 0;
        for(int k = i; k < ac.length && ac[k] != 0; k++)
            j++;

        return j;
    }

    public static int strlen(char ac[])
    {
        return strlen(ac, 0);
    }

    public int find(String s)
    {
        int i = s.length();
        char ac[] = new char[i + 1];
        s.getChars(0, i, ac, 0);
        ac[i] = '\0';
        return find(ac, 0);
    }

    public int find(char ac[], int i)
    {
        char c = root;
        int k = i;
        while(c != 0) 
        {
            if(sc[c] == '\uFFFF')
                if(strcmp(ac, k, kv.getArray(), lo[c]) == 0)
                    return eq[c];
                else
                    return -1;
            char c1 = ac[k];
            int j = c1 - sc[c];
            if(j == 0)
            {
                if(c1 == 0)
                    return eq[c];
                k++;
                c = eq[c];
            } else
            if(j < 0)
                c = lo[c];
            else
                c = hi[c];
        }
        return -1;
    }

    public boolean knows(String s)
    {
        return find(s) >= 0;
    }

    private void redimNodeArrays(int i)
    {
        int j = i >= lo.length ? lo.length : i;
        char ac[] = new char[i];
        System.arraycopy(lo, 0, ac, 0, j);
        lo = ac;
        ac = new char[i];
        System.arraycopy(hi, 0, ac, 0, j);
        hi = ac;
        ac = new char[i];
        System.arraycopy(eq, 0, ac, 0, j);
        eq = ac;
        ac = new char[i];
        System.arraycopy(sc, 0, ac, 0, j);
        sc = ac;
    }

    public int size()
    {
        return length;
    }

    public Object clone()
    {
        TernaryTree ternarytree = new TernaryTree();
        ternarytree.lo = (char[])lo.clone();
        ternarytree.hi = (char[])hi.clone();
        ternarytree.eq = (char[])eq.clone();
        ternarytree.sc = (char[])sc.clone();
        ternarytree.kv = (CharVector)kv.clone();
        ternarytree.root = root;
        ternarytree.freenode = freenode;
        ternarytree.length = length;
        return ternarytree;
    }

    protected void insertBalanced(String as[], char ac[], int i, int j)
    {
        if(j < 1)
        {
            return;
        } else
        {
            int k = j >> 1;
            insert(as[k + i], ac[k + i]);
            insertBalanced(as, ac, i, k);
            insertBalanced(as, ac, i + k + 1, j - k - 1);
            return;
        }
    }

    public void balance()
    {
        int i = 0;
        int j = length;
        String as[] = new String[j];
        char ac[] = new char[j];
        for(Iterator iterator = new Iterator(); iterator.hasMoreElements();)
        {
            ac[i] = iterator.getValue();
            as[i++] = (String)iterator.nextElement();
        }

        init();
        insertBalanced(as, ac, 0, j);
    }

    public void trimToSize()
    {
        balance();
        redimNodeArrays(freenode);
        CharVector charvector = new CharVector();
        charvector.alloc(1);
        TernaryTree ternarytree = new TernaryTree();
        compact(charvector, ternarytree, root);
        kv = charvector;
        kv.trimToSize();
    }

    private void compact(CharVector charvector, TernaryTree ternarytree, char c)
    {
        if(c == 0)
            return;
        if(sc[c] == '\uFFFF')
        {
            int i = ternarytree.find(kv.getArray(), lo[c]);
            if(i < 0)
            {
                i = charvector.alloc(strlen(kv.getArray(), lo[c]) + 1);
                strcpy(charvector.getArray(), i, kv.getArray(), lo[c]);
                ternarytree.insert(charvector.getArray(), i, (char)i);
            }
            lo[c] = (char)i;
        } else
        {
            compact(charvector, ternarytree, lo[c]);
            if(sc[c] != 0)
                compact(charvector, ternarytree, eq[c]);
            compact(charvector, ternarytree, hi[c]);
        }
    }

    public Enumeration keys()
    {
        return new Iterator();
    }

    public void printStats()
    {
        System.out.println("Number of keys = " + Integer.toString(length));
        System.out.println("Node count = " + Integer.toString(freenode));
        System.out.println("Key Array length = " + Integer.toString(kv.length()));
    }

    private static final long serialVersionUID = 0x49bcdeaf673c3056L;
    protected char lo[];
    protected char hi[];
    protected char eq[];
    protected char sc[];
    protected CharVector kv;
    protected char root;
    protected char freenode;
    protected int length;
    protected static final int BLOCK_SIZE = 2048;
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import com.lowagie.text.pdf.BaseFont;
import java.io.File;
import java.io.FileInputStream;
import java.util.Hashtable;

// Referenced classes of package com.lowagie.text.pdf.hyphenation:
//            HyphenationTree, Hyphenation

public class Hyphenator
{

    public Hyphenator(String s, String s1, int i, int j)
    {
        hyphenTree = null;
        remainCharCount = 2;
        pushCharCount = 2;
        hyphenTree = getHyphenationTree(s, s1);
        remainCharCount = i;
        pushCharCount = j;
    }

    public static HyphenationTree getHyphenationTree(String s, String s1)
    {
        String s2 = s;
        if(s1 != null && !s1.equals("none"))
            s2 = s2 + "_" + s1;
        if(hyphenTrees.containsKey(s2))
            return (HyphenationTree)hyphenTrees.get(s2);
        if(hyphenTrees.containsKey(s))
            return (HyphenationTree)hyphenTrees.get(s);
        HyphenationTree hyphenationtree = getResourceHyphenationTree(s2);
        if(hyphenationtree == null)
            hyphenationtree = getFileHyphenationTree(s2);
        if(hyphenationtree != null)
            hyphenTrees.put(s2, hyphenationtree);
        return hyphenationtree;
    }

    public static HyphenationTree getResourceHyphenationTree(String s)
    {
        java.io.InputStream inputstream;
        HyphenationTree hyphenationtree;
        try
        {
            inputstream = BaseFont.getResourceStream("com/lowagie/text/pdf/hyphenation/hyph/" + s + ".xml");
            if(inputstream == null && s.length() > 2)
                inputstream = BaseFont.getResourceStream("com/lowagie/text/pdf/hyphenation/hyph/" + s.substring(0, 2) + ".xml");
            if(inputstream == null)
                return null;
        }
        catch(Exception exception)
        {
            return null;
        }
        hyphenationtree = new HyphenationTree();
        hyphenationtree.loadSimplePatterns(inputstream);
        return hyphenationtree;
    }

    public static HyphenationTree getFileHyphenationTree(String s)
    {
        FileInputStream fileinputstream;
        File file;
        try
        {
            if(hyphenDir == null)
                return null;
        }
        catch(Exception exception)
        {
            return null;
        }
        fileinputstream = null;
        file = new File(hyphenDir, s + ".xml");
        if(file.canRead())
            fileinputstream = new FileInputStream(file);
        if(fileinputstream == null && s.length() > 2)
        {
            File file1 = new File(hyphenDir, s.substring(0, 2) + ".xml");
            if(file1.canRead())
                fileinputstream = new FileInputStream(file1);
        }
        if(fileinputstream == null)
            return null;
        HyphenationTree hyphenationtree = new HyphenationTree();
        hyphenationtree.loadSimplePatterns(fileinputstream);
        return hyphenationtree;
    }

    public static Hyphenation hyphenate(String s, String s1, String s2, int i, int j)
    {
        HyphenationTree hyphenationtree = getHyphenationTree(s, s1);
        if(hyphenationtree == null)
            return null;
        else
            return hyphenationtree.hyphenate(s2, i, j);
    }

    public static Hyphenation hyphenate(String s, String s1, char ac[], int i, int j, int k, int l)
    {
        HyphenationTree hyphenationtree = getHyphenationTree(s, s1);
        if(hyphenationtree == null)
            return null;
        else
            return hyphenationtree.hyphenate(ac, i, j, k, l);
    }

    public void setMinRemainCharCount(int i)
    {
        remainCharCount = i;
    }

    public void setMinPushCharCount(int i)
    {
        pushCharCount = i;
    }

    public void setLanguage(String s, String s1)
    {
        hyphenTree = getHyphenationTree(s, s1);
    }

    public Hyphenation hyphenate(char ac[], int i, int j)
    {
        if(hyphenTree == null)
            return null;
        else
            return hyphenTree.hyphenate(ac, i, j, remainCharCount, pushCharCount);
    }

    public Hyphenation hyphenate(String s)
    {
        if(hyphenTree == null)
            return null;
        else
            return hyphenTree.hyphenate(s, remainCharCount, pushCharCount);
    }

    public static String getHyphenDir()
    {
        return hyphenDir;
    }

    public static void setHyphenDir(String s)
    {
        hyphenDir = s;
    }

    private static Hashtable hyphenTrees = new Hashtable();
    private HyphenationTree hyphenTree;
    private int remainCharCount;
    private int pushCharCount;
    private static final String defaultHyphLocation = "com/lowagie/text/pdf/hyphenation/hyph/";
    private static String hyphenDir = "";

}

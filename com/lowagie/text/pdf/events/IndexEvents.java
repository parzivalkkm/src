// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.events;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;
import java.util.*;

public class IndexEvents extends PdfPageEventHelper
{
    public class Entry
    {

        public String getIn1()
        {
            return in1;
        }

        public String getIn2()
        {
            return in2;
        }

        public String getIn3()
        {
            return in3;
        }

        public String getTag()
        {
            return tag;
        }

        public int getPageNumber()
        {
            int i = -1;
            Integer integer = (Integer)indextag.get(tag);
            if(integer != null)
                i = integer.intValue();
            return i;
        }

        public void addPageNumberAndTag(int i, String s)
        {
            pagenumbers.add(new Integer(i));
            tags.add(s);
        }

        public String getKey()
        {
            return in1 + "!" + in2 + "!" + in3;
        }

        public List getPagenumbers()
        {
            return pagenumbers;
        }

        public List getTags()
        {
            return tags;
        }

        public String toString()
        {
            StringBuffer stringbuffer = new StringBuffer();
            stringbuffer.append(in1).append(' ');
            stringbuffer.append(in2).append(' ');
            stringbuffer.append(in3).append(' ');
            for(int i = 0; i < pagenumbers.size(); i++)
                stringbuffer.append(pagenumbers.get(i)).append(' ');

            return stringbuffer.toString();
        }

        private String in1;
        private String in2;
        private String in3;
        private String tag;
        private List pagenumbers;
        private List tags;

        public Entry(String s, String s1, String s2, String s3)
        {
            super();
            pagenumbers = new ArrayList();
            tags = new ArrayList();
            in1 = s;
            in2 = s1;
            in3 = s2;
            tag = s3;
        }
    }


    public IndexEvents()
    {
        indextag = new TreeMap();
        indexcounter = 0L;
        indexentry = new ArrayList();
        comparator = new Comparator() {

            public int compare(Object obj, Object obj1)
            {
                Entry entry = (Entry)obj;
                Entry entry1 = (Entry)obj1;
                int i = 0;
                if(entry.getIn1() != null && entry1.getIn1() != null && (i = entry.getIn1().compareToIgnoreCase(entry1.getIn1())) == 0 && entry.getIn2() != null && entry1.getIn2() != null && (i = entry.getIn2().compareToIgnoreCase(entry1.getIn2())) == 0 && entry.getIn3() != null && entry1.getIn3() != null)
                    i = entry.getIn3().compareToIgnoreCase(entry1.getIn3());
                return i;
            }

            
            {
                super();
            }
        }
;
    }

    public void onGenericTag(PdfWriter pdfwriter, Document document, Rectangle rectangle, String s)
    {
        indextag.put(s, new Integer(pdfwriter.getPageNumber()));
    }

    public Chunk create(String s, String s1, String s2, String s3)
    {
        Chunk chunk = new Chunk(s);
        String s4 = "idx_" + indexcounter++;
        chunk.setGenericTag(s4);
        chunk.setLocalDestination(s4);
        Entry entry = new Entry(s1, s2, s3, s4);
        indexentry.add(entry);
        return chunk;
    }

    public Chunk create(String s, String s1)
    {
        return create(s, s1, "", "");
    }

    public Chunk create(String s, String s1, String s2)
    {
        return create(s, s1, s2, "");
    }

    public void create(Chunk chunk, String s, String s1, String s2)
    {
        String s3 = "idx_" + indexcounter++;
        chunk.setGenericTag(s3);
        chunk.setLocalDestination(s3);
        Entry entry = new Entry(s, s1, s2, s3);
        indexentry.add(entry);
    }

    public void create(Chunk chunk, String s)
    {
        create(chunk, s, "", "");
    }

    public void create(Chunk chunk, String s, String s1)
    {
        create(chunk, s, s1, "");
    }

    public void setComparator(Comparator comparator1)
    {
        comparator = comparator1;
    }

    public List getSortedEntries()
    {
        HashMap hashmap = new HashMap();
        for(int i = 0; i < indexentry.size(); i++)
        {
            Entry entry = (Entry)indexentry.get(i);
            String s = entry.getKey();
            Entry entry1 = (Entry)hashmap.get(s);
            if(entry1 != null)
            {
                entry1.addPageNumberAndTag(entry.getPageNumber(), entry.getTag());
            } else
            {
                entry.addPageNumberAndTag(entry.getPageNumber(), entry.getTag());
                hashmap.put(s, entry);
            }
        }

        ArrayList arraylist = new ArrayList(hashmap.values());
        Collections.sort(arraylist, comparator);
        return arraylist;
    }

    private Map indextag;
    private long indexcounter;
    private List indexentry;
    private Comparator comparator;

}

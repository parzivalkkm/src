// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortableCSVString.java

package soot.jimple.toolkits.ide;


public class SortableCSVString
    implements Comparable
{

    public SortableCSVString(String str, int pos)
    {
        value = str;
        position = pos;
    }

    public int compareTo(SortableCSVString anotherString)
    {
        String subString = value.substring(0, value.indexOf(';'));
        String anotherSubString = anotherString.value.substring(0, anotherString.value.indexOf(';'));
        int result = subString.compareTo(anotherSubString);
        if(result == 0)
        {
            if(position < anotherString.position)
                return -1;
            return position <= anotherString.position ? 0 : 1;
        } else
        {
            return result;
        }
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((SortableCSVString)obj);
    }

    String value;
    int position;
}

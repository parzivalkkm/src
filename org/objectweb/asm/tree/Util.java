// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;

final class Util
{

    private Util()
    {
    }

    static List add(List list, Object element)
    {
        List newList = ((List) (list != null ? list : ((List) (new ArrayList(1)))));
        newList.add(element);
        return newList;
    }

    static List asArrayList(int length)
    {
        List list = new ArrayList(length);
        for(int i = 0; i < length; i++)
            list.add(null);

        return list;
    }

    static List asArrayList(Object array[])
    {
        if(array == null)
            return new ArrayList();
        ArrayList list = new ArrayList(array.length);
        Object aobj[] = array;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object t = aobj[j];
            list.add(t);
        }

        return list;
    }

    static List asArrayList(byte byteArray[])
    {
        if(byteArray == null)
            return new ArrayList();
        ArrayList byteList = new ArrayList(byteArray.length);
        byte abyte0[] = byteArray;
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
        {
            byte b = abyte0[j];
            byteList.add(Byte.valueOf(b));
        }

        return byteList;
    }

    static List asArrayList(boolean booleanArray[])
    {
        if(booleanArray == null)
            return new ArrayList();
        ArrayList booleanList = new ArrayList(booleanArray.length);
        boolean aflag[] = booleanArray;
        int i = aflag.length;
        for(int j = 0; j < i; j++)
        {
            boolean b = aflag[j];
            booleanList.add(Boolean.valueOf(b));
        }

        return booleanList;
    }

    static List asArrayList(short shortArray[])
    {
        if(shortArray == null)
            return new ArrayList();
        ArrayList shortList = new ArrayList(shortArray.length);
        short aword0[] = shortArray;
        int i = aword0.length;
        for(int j = 0; j < i; j++)
        {
            short s = aword0[j];
            shortList.add(Short.valueOf(s));
        }

        return shortList;
    }

    static List asArrayList(char charArray[])
    {
        if(charArray == null)
            return new ArrayList();
        ArrayList charList = new ArrayList(charArray.length);
        char ac[] = charArray;
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            charList.add(Character.valueOf(c));
        }

        return charList;
    }

    static List asArrayList(int intArray[])
    {
        if(intArray == null)
            return new ArrayList();
        ArrayList intList = new ArrayList(intArray.length);
        int ai[] = intArray;
        int j = ai.length;
        for(int k = 0; k < j; k++)
        {
            int i = ai[k];
            intList.add(Integer.valueOf(i));
        }

        return intList;
    }

    static List asArrayList(float floatArray[])
    {
        if(floatArray == null)
            return new ArrayList();
        ArrayList floatList = new ArrayList(floatArray.length);
        float af[] = floatArray;
        int i = af.length;
        for(int j = 0; j < i; j++)
        {
            float f = af[j];
            floatList.add(Float.valueOf(f));
        }

        return floatList;
    }

    static List asArrayList(long longArray[])
    {
        if(longArray == null)
            return new ArrayList();
        ArrayList longList = new ArrayList(longArray.length);
        long al[] = longArray;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long l = al[j];
            longList.add(Long.valueOf(l));
        }

        return longList;
    }

    static List asArrayList(double doubleArray[])
    {
        if(doubleArray == null)
            return new ArrayList();
        ArrayList doubleList = new ArrayList(doubleArray.length);
        double ad[] = doubleArray;
        int i = ad.length;
        for(int j = 0; j < i; j++)
        {
            double d = ad[j];
            doubleList.add(Double.valueOf(d));
        }

        return doubleList;
    }

    static List asArrayList(int length, Object array[])
    {
        List list = new ArrayList(length);
        for(int i = 0; i < length; i++)
            list.add(array[i]);

        return list;
    }
}

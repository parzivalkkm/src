// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


final class Item
{

    Item()
    {
    }

    Item(int l)
    {
        a = l;
    }

    Item(int l, Item item)
    {
        a = l;
        b = item.b;
        c = item.c;
        d = item.d;
        g = item.g;
        h = item.h;
        i = item.i;
        j = item.j;
    }

    void a(int l)
    {
        b = 3;
        c = l;
        j = 0x7fffffff & b + l;
    }

    void a(long l)
    {
        b = 5;
        d = l;
        j = 0x7fffffff & b + (int)l;
    }

    void a(float f)
    {
        b = 4;
        c = Float.floatToRawIntBits(f);
        j = 0x7fffffff & b + (int)f;
    }

    void a(double d1)
    {
        b = 6;
        d = Double.doubleToRawLongBits(d1);
        j = 0x7fffffff & b + (int)d1;
    }

    void a(int l, String s, String s1, String s2)
    {
        b = l;
        g = s;
        h = s1;
        i = s2;
        switch(l)
        {
        case 7: // '\007'
            c = 0;
            // fall through

        case 1: // '\001'
        case 8: // '\b'
        case 16: // '\020'
        case 30: // '\036'
            j = 0x7fffffff & l + s.hashCode();
            return;

        case 12: // '\f'
            j = 0x7fffffff & l + s.hashCode() * s1.hashCode();
            return;

        default:
            j = 0x7fffffff & l + s.hashCode() * s1.hashCode() * s2.hashCode();
            return;
        }
    }

    void a(String s, String s1, int l)
    {
        b = 18;
        d = l;
        g = s;
        h = s1;
        j = 0x7fffffff & 18 + l * g.hashCode() * h.hashCode();
    }

    void a(int l, int i1)
    {
        b = 33;
        c = l;
        j = i1;
    }

    boolean a(Item item)
    {
        switch(b)
        {
        case 1: // '\001'
        case 7: // '\007'
        case 8: // '\b'
        case 16: // '\020'
        case 30: // '\036'
            return item.g.equals(g);

        case 5: // '\005'
        case 6: // '\006'
        case 32: // ' '
            return item.d == d;

        case 3: // '\003'
        case 4: // '\004'
            return item.c == c;

        case 31: // '\037'
            return item.c == c && item.g.equals(g);

        case 12: // '\f'
            return item.g.equals(g) && item.h.equals(h);

        case 18: // '\022'
            return item.d == d && item.g.equals(g) && item.h.equals(h);

        case 2: // '\002'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 17: // '\021'
        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        default:
            return item.g.equals(g) && item.h.equals(h) && item.i.equals(i);
        }
    }

    int a;
    int b;
    int c;
    long d;
    String g;
    String h;
    String i;
    int j;
    Item k;
}

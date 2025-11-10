// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EasterSundayRule.java

package org.jfree.date;


// Referenced classes of package org.jfree.date:
//            AnnualDateRule, SerialDate

public class EasterSundayRule extends AnnualDateRule
{

    public EasterSundayRule()
    {
    }

    public SerialDate getDate(int year)
    {
        int g = year % 19;
        int c = year / 100;
        int h = ((c - c / 4 - (8 * c + 13) / 25) + 19 * g + 15) % 30;
        int i = h - (h / 28) * (1 - ((((h / 28) * 29) / (h + 1)) * (21 - g)) / 11);
        int j = (((year + year / 4 + i + 2) - c) + c / 4) % 7;
        int l = i - j;
        int month = 3 + (l + 40) / 44;
        int day = (l + 28) - 31 * (month / 4);
        return SerialDate.createInstance(day, month, year);
    }
}

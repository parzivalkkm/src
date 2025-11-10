// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISODateIO.java

package org.graphstream.util.time;

import java.text.ParseException;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package org.graphstream.util.time:
//            ISODateComponent

public class ISODateIO
{

    public ISODateIO()
        throws ParseException
    {
        this("%K");
    }

    public ISODateIO(String format)
        throws ParseException
    {
        setFormat(format);
    }

    public Pattern getPattern()
    {
        return pattern;
    }

    protected LinkedList findComponents(String format)
        throws ParseException
    {
        LinkedList components = new LinkedList();
        int offset = 0;
        do
        {
            if(offset >= format.length())
                break;
            if(format.charAt(offset) == '%')
            {
                boolean found = false;
                for(int i = 0; !found && i < KNOWN_COMPONENTS.length; i++)
                {
                    if(!format.startsWith(KNOWN_COMPONENTS[i].getDirective(), offset))
                        continue;
                    found = true;
                    if(KNOWN_COMPONENTS[i].isAlias())
                    {
                        LinkedList sub = findComponents(KNOWN_COMPONENTS[i].getReplacement());
                        components.addAll(sub);
                    } else
                    {
                        components.addLast(KNOWN_COMPONENTS[i]);
                    }
                    offset += KNOWN_COMPONENTS[i].getDirective().length();
                }

                if(!found)
                    throw new ParseException("unknown identifier", offset);
            } else
            {
                int from = offset;
                for(; offset < format.length() && format.charAt(offset) != '%'; offset++);
                components.addLast(new ISODateComponent.TextComponent(format.substring(from, offset)));
            }
        } while(true);
        return components;
    }

    protected void buildRegularExpression()
    {
        String pattern = "";
        for(int i = 0; i < components.size(); i++)
        {
            Object c = components.get(i);
            String regexValue;
            if(c instanceof ISODateComponent)
                regexValue = ((ISODateComponent)c).getReplacement();
            else
                regexValue = c.toString();
            pattern = (new StringBuilder()).append(pattern).append("(").append(regexValue).append(")").toString();
        }

        this.pattern = Pattern.compile(pattern);
    }

    public void setFormat(String format)
        throws ParseException
    {
        components = findComponents(format);
        buildRegularExpression();
    }

    public Calendar parse(String time)
    {
        Calendar cal = Calendar.getInstance();
        Matcher match = pattern.matcher(time);
        if(match.matches())
        {
            for(int i = 0; i < components.size(); i++)
                ((ISODateComponent)components.get(i)).set(match.group(i + 1), cal);

        } else
        {
            return null;
        }
        return cal;
    }

    public String toString(Calendar calendar)
    {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0; i < components.size(); i++)
            buffer.append(((ISODateComponent)components.get(i)).get(calendar));

        return buffer.toString();
    }

    private static final ISODateComponent KNOWN_COMPONENTS[];
    protected LinkedList components;
    protected Pattern pattern;

    static 
    {
        KNOWN_COMPONENTS = (new ISODateComponent[] {
            ISODateComponent.ABBREVIATED_WEEKDAY_NAME, ISODateComponent.FULL_WEEKDAY_NAME, ISODateComponent.ABBREVIATED_MONTH_NAME, ISODateComponent.FULL_MONTH_NAME, ISODateComponent.LOCALE_DATE_AND_TIME, ISODateComponent.CENTURY, ISODateComponent.DAY_OF_MONTH_2_DIGITS, ISODateComponent.DATE, ISODateComponent.DAY_OF_MONTH, ISODateComponent.DATE_ISO8601, 
            ISODateComponent.WEEK_BASED_YEAR_2_DIGITS, ISODateComponent.WEEK_BASED_YEAR_4_DIGITS, ISODateComponent.ABBREVIATED_MONTH_NAME_ALIAS, ISODateComponent.HOUR_OF_DAY, ISODateComponent.HOUR, ISODateComponent.DAY_OF_YEAR, ISODateComponent.MILLISECOND, ISODateComponent.EPOCH, ISODateComponent.MONTH, ISODateComponent.MINUTE, 
            ISODateComponent.NEW_LINE, ISODateComponent.AM_PM, ISODateComponent.LOCALE_CLOCK_TIME_12_HOUR, ISODateComponent.HOUR_AND_MINUTE, ISODateComponent.SECOND, ISODateComponent.TABULATION, ISODateComponent.TIME_ISO8601, ISODateComponent.DAY_OF_WEEK_1_7, ISODateComponent.WEEK_OF_YEAR_FROM_SUNDAY, ISODateComponent.WEEK_NUMBER_ISO8601, 
            ISODateComponent.DAY_OF_WEEK_0_6, ISODateComponent.WEEK_OF_YEAR_FROM_MONDAY, ISODateComponent.LOCALE_DATE_REPRESENTATION, ISODateComponent.LOCALE_TIME_REPRESENTATION, ISODateComponent.YEAR_2_DIGITS, ISODateComponent.YEAR_4_DIGITS, ISODateComponent.UTC_OFFSET, ISODateComponent.LOCALE_TIME_ZONE_NAME, ISODateComponent.PERCENT
        });
    }
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISO8601Utils.java

package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.*;

public class ISO8601Utils
{

    public ISO8601Utils()
    {
    }

    public static String format(Date date)
    {
        return format(date, false, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean millis)
    {
        return format(date, millis, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean millis, TimeZone tz)
    {
        Calendar calendar = new GregorianCalendar(tz, Locale.US);
        calendar.setTime(date);
        int capacity = "yyyy-MM-ddThh:mm:ss".length();
        capacity += millis ? ".sss".length() : 0;
        capacity += tz.getRawOffset() != 0 ? "+hh:mm".length() : "Z".length();
        StringBuilder formatted = new StringBuilder(capacity);
        padInt(formatted, calendar.get(1), "yyyy".length());
        formatted.append('-');
        padInt(formatted, calendar.get(2) + 1, "MM".length());
        formatted.append('-');
        padInt(formatted, calendar.get(5), "dd".length());
        formatted.append('T');
        padInt(formatted, calendar.get(11), "hh".length());
        formatted.append(':');
        padInt(formatted, calendar.get(12), "mm".length());
        formatted.append(':');
        padInt(formatted, calendar.get(13), "ss".length());
        if(millis)
        {
            formatted.append('.');
            padInt(formatted, calendar.get(14), "sss".length());
        }
        int offset = tz.getOffset(calendar.getTimeInMillis());
        if(offset != 0)
        {
            int hours = Math.abs(offset / 60000 / 60);
            int minutes = Math.abs((offset / 60000) % 60);
            formatted.append(offset >= 0 ? '+' : '-');
            padInt(formatted, hours, "hh".length());
            formatted.append(':');
            padInt(formatted, minutes, "mm".length());
        } else
        {
            formatted.append('Z');
        }
        return formatted.toString();
    }

    public static Date parse(String date, ParsePosition pos)
        throws ParseException
    {
        Exception fail = null;
        int offset;
        int year;
        int month;
        int day;
        int hour;
        int minutes;
        int seconds;
        int milliseconds;
        boolean hasT;
        offset = pos.getIndex();
        year = parseInt(date, offset += 4, offset);
        if(checkOffset(date, offset, '-'))
            offset++;
        month = parseInt(date, offset += 2, offset);
        if(checkOffset(date, offset, '-'))
            offset++;
        day = parseInt(date, offset += 2, offset);
        hour = 0;
        minutes = 0;
        seconds = 0;
        milliseconds = 0;
        hasT = checkOffset(date, offset, 'T');
        if(!hasT && date.length() <= offset)
        {
            Calendar calendar = new GregorianCalendar(year, month - 1, day);
            pos.setIndex(offset);
            return calendar.getTime();
        }
        try
        {
            if(hasT)
            {
                hour = parseInt(date, offset += 2, offset);
                if(checkOffset(date, offset, ':'))
                    offset++;
                minutes = parseInt(date, offset += 2, offset);
                if(checkOffset(date, offset, ':'))
                    offset++;
                if(date.length() > offset)
                {
                    char c = date.charAt(offset);
                    if(c != 'Z' && c != '+' && c != '-')
                    {
                        seconds = parseInt(date, offset += 2, offset);
                        if(seconds > 59 && seconds < 63)
                            seconds = 59;
                        if(checkOffset(date, offset, '.'))
                        {
                            offset++;
                            int endOffset = indexOfNonDigit(date, offset + 1);
                            int parseEndOffset = Math.min(endOffset, offset + 3);
                            int fraction = parseInt(date, offset, parseEndOffset);
                            switch(parseEndOffset - offset)
                            {
                            case 2: // '\002'
                                milliseconds = fraction * 10;
                                break;

                            case 1: // '\001'
                                milliseconds = fraction * 100;
                                break;

                            default:
                                milliseconds = fraction;
                                break;
                            }
                            offset = endOffset;
                        }
                    }
                }
            }
            if(date.length() <= offset)
                throw new IllegalArgumentException("No time zone indicator");
            TimeZone timezone = null;
            char timezoneIndicator = date.charAt(offset);
            if(timezoneIndicator == 'Z')
            {
                timezone = TIMEZONE_UTC;
                offset++;
            } else
            if(timezoneIndicator == '+' || timezoneIndicator == '-')
            {
                String timezoneOffset = date.substring(offset);
                timezoneOffset = timezoneOffset.length() < 5 ? (new StringBuilder()).append(timezoneOffset).append("00").toString() : timezoneOffset;
                offset += timezoneOffset.length();
                if("+0000".equals(timezoneOffset) || "+00:00".equals(timezoneOffset))
                {
                    timezone = TIMEZONE_UTC;
                } else
                {
                    String timezoneId = (new StringBuilder()).append("GMT").append(timezoneOffset).toString();
                    timezone = TimeZone.getTimeZone(timezoneId);
                    String act = timezone.getID();
                    if(!act.equals(timezoneId))
                    {
                        String cleaned = act.replace(":", "");
                        if(!cleaned.equals(timezoneId))
                            throw new IndexOutOfBoundsException((new StringBuilder()).append("Mismatching time zone indicator: ").append(timezoneId).append(" given, resolves to ").append(timezone.getID()).toString());
                    }
                }
            } else
            {
                throw new IndexOutOfBoundsException((new StringBuilder()).append("Invalid time zone indicator '").append(timezoneIndicator).append("'").toString());
            }
            Calendar calendar = new GregorianCalendar(timezone);
            calendar.setLenient(false);
            calendar.set(1, year);
            calendar.set(2, month - 1);
            calendar.set(5, day);
            calendar.set(11, hour);
            calendar.set(12, minutes);
            calendar.set(13, seconds);
            calendar.set(14, milliseconds);
            pos.setIndex(offset);
            return calendar.getTime();
        }
        catch(IndexOutOfBoundsException e)
        {
            fail = e;
        }
        catch(NumberFormatException e)
        {
            fail = e;
        }
        catch(IllegalArgumentException e)
        {
            fail = e;
        }
        String input = date != null ? (new StringBuilder()).append('"').append(date).append('"').toString() : null;
        String msg = fail.getMessage();
        if(msg == null || msg.isEmpty())
            msg = (new StringBuilder()).append("(").append(fail.getClass().getName()).append(")").toString();
        ParseException ex = new ParseException((new StringBuilder()).append("Failed to parse date [").append(input).append("]: ").append(msg).toString(), pos.getIndex());
        ex.initCause(fail);
        throw ex;
    }

    private static boolean checkOffset(String value, int offset, char expected)
    {
        return offset < value.length() && value.charAt(offset) == expected;
    }

    private static int parseInt(String value, int beginIndex, int endIndex)
        throws NumberFormatException
    {
        if(beginIndex < 0 || endIndex > value.length() || beginIndex > endIndex)
            throw new NumberFormatException(value);
        int i = beginIndex;
        int result = 0;
        if(i < endIndex)
        {
            int digit = Character.digit(value.charAt(i++), 10);
            if(digit < 0)
                throw new NumberFormatException((new StringBuilder()).append("Invalid number: ").append(value.substring(beginIndex, endIndex)).toString());
            result = -digit;
        }
        while(i < endIndex) 
        {
            int digit = Character.digit(value.charAt(i++), 10);
            if(digit < 0)
                throw new NumberFormatException((new StringBuilder()).append("Invalid number: ").append(value.substring(beginIndex, endIndex)).toString());
            result *= 10;
            result -= digit;
        }
        return -result;
    }

    private static void padInt(StringBuilder buffer, int value, int length)
    {
        String strValue = Integer.toString(value);
        for(int i = length - strValue.length(); i > 0; i--)
            buffer.append('0');

        buffer.append(strValue);
    }

    private static int indexOfNonDigit(String string, int offset)
    {
        for(int i = offset; i < string.length(); i++)
        {
            char c = string.charAt(i);
            if(c < '0' || c > '9')
                return i;
        }

        return string.length();
    }

    private static final String UTC_ID = "UTC";
    private static final TimeZone TIMEZONE_UTC = TimeZone.getTimeZone("UTC");

}

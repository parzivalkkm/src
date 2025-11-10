// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.xml.simpleparser.SimpleXMLDocHandler;
import com.lowagie.text.xml.simpleparser.SimpleXMLParser;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.hyphenation:
//            Hyphen, PatternConsumer

public class SimplePatternParser
    implements SimpleXMLDocHandler, PatternConsumer
{

    public SimplePatternParser()
    {
        token = new StringBuffer();
        hyphenChar = '-';
    }

    public void parse(InputStream inputstream, PatternConsumer patternconsumer)
    {
        consumer = patternconsumer;
        try
        {
            SimpleXMLParser.parse(this, inputstream);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        try
        {
            inputstream.close();
        }
        catch(Exception exception1) { }
        break MISSING_BLOCK_LABEL_45;
        Exception exception2;
        exception2;
        try
        {
            inputstream.close();
        }
        catch(Exception exception3) { }
        throw exception2;
    }

    protected static String getPattern(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i = s.length();
        for(int j = 0; j < i; j++)
            if(!Character.isDigit(s.charAt(j)))
                stringbuffer.append(s.charAt(j));

        return stringbuffer.toString();
    }

    protected ArrayList normalizeException(ArrayList arraylist)
    {
        ArrayList arraylist1 = new ArrayList();
        for(int i = 0; i < arraylist.size(); i++)
        {
            Object obj = arraylist.get(i);
            if(obj instanceof String)
            {
                String s = (String)obj;
                StringBuffer stringbuffer = new StringBuffer();
                for(int j = 0; j < s.length(); j++)
                {
                    char c = s.charAt(j);
                    if(c != hyphenChar)
                    {
                        stringbuffer.append(c);
                    } else
                    {
                        arraylist1.add(stringbuffer.toString());
                        stringbuffer.setLength(0);
                        char ac[] = new char[1];
                        ac[0] = hyphenChar;
                        arraylist1.add(new Hyphen(new String(ac), null, null));
                    }
                }

                if(stringbuffer.length() > 0)
                    arraylist1.add(stringbuffer.toString());
            } else
            {
                arraylist1.add(obj);
            }
        }

        return arraylist1;
    }

    protected String getExceptionWord(ArrayList arraylist)
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < arraylist.size(); i++)
        {
            Object obj = arraylist.get(i);
            if(obj instanceof String)
            {
                stringbuffer.append((String)obj);
                continue;
            }
            if(((Hyphen)obj).noBreak != null)
                stringbuffer.append(((Hyphen)obj).noBreak);
        }

        return stringbuffer.toString();
    }

    protected static String getInterletterValues(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s1 = s + "a";
        int i = s1.length();
        for(int j = 0; j < i; j++)
        {
            char c = s1.charAt(j);
            if(Character.isDigit(c))
            {
                stringbuffer.append(c);
                j++;
            } else
            {
                stringbuffer.append('0');
            }
        }

        return stringbuffer.toString();
    }

    public void endDocument()
    {
    }

    public void endElement(String s)
    {
        if(token.length() > 0)
        {
            String s1 = token.toString();
            switch(currElement)
            {
            case 1: // '\001'
                consumer.addClass(s1);
                break;

            case 2: // '\002'
                exception.add(s1);
                exception = normalizeException(exception);
                consumer.addException(getExceptionWord(exception), (ArrayList)exception.clone());
                break;

            case 3: // '\003'
                consumer.addPattern(getPattern(s1), getInterletterValues(s1));
                break;
            }
            if(currElement != 4)
                token.setLength(0);
        }
        if(currElement == 4)
            currElement = 2;
        else
            currElement = 0;
    }

    public void startDocument()
    {
    }

    public void startElement(String s, HashMap hashmap)
    {
        if(s.equals("hyphen-char"))
        {
            String s1 = (String)hashmap.get("value");
            if(s1 != null && s1.length() == 1)
                hyphenChar = s1.charAt(0);
        } else
        if(s.equals("classes"))
            currElement = 1;
        else
        if(s.equals("patterns"))
            currElement = 3;
        else
        if(s.equals("exceptions"))
        {
            currElement = 2;
            exception = new ArrayList();
        } else
        if(s.equals("hyphen"))
        {
            if(token.length() > 0)
                exception.add(token.toString());
            exception.add(new Hyphen((String)hashmap.get("pre"), (String)hashmap.get("no"), (String)hashmap.get("post")));
            currElement = 4;
        }
        token.setLength(0);
    }

    public void text(String s)
    {
        StringTokenizer stringtokenizer = new StringTokenizer(s);
        do
        {
            if(!stringtokenizer.hasMoreTokens())
                break;
            String s1 = stringtokenizer.nextToken();
            switch(currElement)
            {
            case 1: // '\001'
                consumer.addClass(s1);
                break;

            case 2: // '\002'
                exception.add(s1);
                exception = normalizeException(exception);
                consumer.addException(getExceptionWord(exception), (ArrayList)exception.clone());
                exception.clear();
                break;

            case 3: // '\003'
                consumer.addPattern(getPattern(s1), getInterletterValues(s1));
                break;
            }
        } while(true);
    }

    public void addClass(String s)
    {
        System.out.println("class: " + s);
    }

    public void addException(String s, ArrayList arraylist)
    {
        System.out.println("exception: " + s + " : " + arraylist.toString());
    }

    public void addPattern(String s, String s1)
    {
        System.out.println("pattern: " + s + " : " + s1);
    }

    public static void main(String args[])
        throws Exception
    {
        try
        {
            if(args.length > 0)
            {
                SimplePatternParser simplepatternparser = new SimplePatternParser();
                simplepatternparser.parse(new FileInputStream(args[0]), simplepatternparser);
            }
        }
        catch(Exception exception1)
        {
            exception1.printStackTrace();
        }
    }

    int currElement;
    PatternConsumer consumer;
    StringBuffer token;
    ArrayList exception;
    char hyphenChar;
    SimpleXMLParser parser;
    static final int ELEM_CLASSES = 1;
    static final int ELEM_EXCEPTIONS = 2;
    static final int ELEM_PATTERNS = 3;
    static final int ELEM_HYPHEN = 4;
}

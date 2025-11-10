// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.xml.simpleparser.SimpleXMLDocHandler;
import com.lowagie.text.xml.simpleparser.SimpleXMLParser;
import java.io.*;
import java.util.*;

public class XfdfReader
    implements SimpleXMLDocHandler
{

    public XfdfReader(String s)
        throws IOException
    {
        foundRoot = false;
        fieldNames = new Stack();
        fieldValues = new Stack();
        FileInputStream fileinputstream = null;
        try
        {
            fileinputstream = new FileInputStream(s);
            SimpleXMLParser.parse(this, fileinputstream);
        }
        finally
        {
            try
            {
                if(fileinputstream != null)
                    fileinputstream.close();
            }
            catch(Exception exception1) { }
        }
    }

    public XfdfReader(byte abyte0[])
        throws IOException
    {
        foundRoot = false;
        fieldNames = new Stack();
        fieldValues = new Stack();
        SimpleXMLParser.parse(this, new ByteArrayInputStream(abyte0));
    }

    public HashMap getFields()
    {
        return fields;
    }

    public String getField(String s)
    {
        return (String)fields.get(s);
    }

    public String getFieldValue(String s)
    {
        String s1 = (String)fields.get(s);
        if(s1 == null)
            return null;
        else
            return s1;
    }

    public List getListValues(String s)
    {
        return (List)listFields.get(s);
    }

    public String getFileSpec()
    {
        return fileSpec;
    }

    public void startElement(String s, HashMap hashmap)
    {
        if(!foundRoot)
        {
            if(!s.equals("xfdf"))
                throw new RuntimeException("Root element is not Bookmark.");
            foundRoot = true;
        }
        if(!s.equals("xfdf"))
            if(s.equals("f"))
                fileSpec = (String)hashmap.get("href");
            else
            if(s.equals("fields"))
            {
                fields = new HashMap();
                listFields = new HashMap();
            } else
            if(s.equals("field"))
            {
                String s1 = (String)hashmap.get("name");
                fieldNames.push(s1);
            } else
            if(s.equals("value"))
                fieldValues.push("");
    }

    public void endElement(String s)
    {
        if(s.equals("value"))
        {
            String s1 = "";
            for(int i = 0; i < fieldNames.size(); i++)
                s1 = s1 + "." + (String)fieldNames.elementAt(i);

            if(s1.startsWith("."))
                s1 = s1.substring(1);
            String s2 = (String)fieldValues.pop();
            String s3 = (String)fields.put(s1, s2);
            if(s3 != null)
            {
                Object obj = (List)listFields.get(s1);
                if(obj == null)
                {
                    obj = new ArrayList();
                    ((List) (obj)).add(s3);
                }
                ((List) (obj)).add(s2);
                listFields.put(s1, obj);
            }
        } else
        if(s.equals("field") && !fieldNames.isEmpty())
            fieldNames.pop();
    }

    public void startDocument()
    {
        fileSpec = "";
    }

    public void endDocument()
    {
    }

    public void text(String s)
    {
        if(fieldNames.isEmpty() || fieldValues.isEmpty())
        {
            return;
        } else
        {
            String s1 = (String)fieldValues.pop();
            s1 = s1 + s;
            fieldValues.push(s1);
            return;
        }
    }

    private boolean foundRoot;
    private Stack fieldNames;
    private Stack fieldValues;
    HashMap fields;
    protected HashMap listFields;
    String fileSpec;
}

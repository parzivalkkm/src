// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GMLContext.java

package org.graphstream.stream.file.gml;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;

class KeyValues extends HashMap
{

    KeyValues()
    {
    }

    public void print()
    {
        System.err.printf("%s:%n", new Object[] {
            key
        });
        String k;
        for(Iterator i$ = keySet().iterator(); i$.hasNext(); System.err.printf("    %s: %s%n", new Object[] {
    k, get(k)
}))
            k = (String)i$.next();

    }

    public String optString(String key)
        throws IOException
    {
        Object o = get(key);
        if(o == null)
            return null;
        if(o instanceof Number)
            o = o.toString();
        if(!(o instanceof String))
        {
            throw new IOException(String.format("%d:%d: expecting a string or number value for tag %s, got a list of values", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        } else
        {
            remove(key);
            return (String)o;
        }
    }

    protected String reqString(String key)
        throws IOException
    {
        Object o = get(key);
        if(o == null)
            throw new IOException(String.format("%d:%d: expecting a tag %s but none found", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        if(!(o instanceof String))
        {
            throw new IOException(String.format("%d:%d: expecting a string or number value for tag %s, got a list of values", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        } else
        {
            remove(key);
            return (String)o;
        }
    }

    protected String reqStringOrNumber(String key)
        throws IOException
    {
        Object o = get(key);
        if(o == null)
            throw new IOException(String.format("%d:%d: expecting a tag %s but none found", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        if(!(o instanceof String) && !(o instanceof Number))
            throw new IOException(String.format("%d:%d: expecting a string or number value for tag %s, got a list of values", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        remove(key);
        if(o instanceof Number)
            o = o.toString();
        return (String)o;
    }

    protected double reqNumber(String key)
        throws IOException
    {
        Object o = get(key);
        double v = 0.0D;
        if(o == null)
            throw new IOException(String.format("%d:%d: expecting a tag %s but none found", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        if(!(o instanceof String))
            throw new IOException(String.format("%d:%d expecting a string or number value for tag %s, got a list of values", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        try
        {
            remove(key);
            v = Double.parseDouble((String)o);
        }
        catch(NumberFormatException e)
        {
            throw new IOException(String.format("%d:%d: expecting a number value for tag %s, got a string", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        }
        return v;
    }

    protected KeyValues optKeyValues(String key)
        throws IOException
    {
        Object o = get(key);
        if(o == null)
            return null;
        if(!(o instanceof KeyValues))
        {
            throw new IOException(String.format("%d:%d: expecting a list of values for tag %s, got a string or number", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        } else
        {
            remove(key);
            return (KeyValues)o;
        }
    }

    protected KeyValues reqKeyValues(String key)
        throws IOException
    {
        Object o = get(key);
        if(o == null)
            throw new IOException(String.format("%d:%d: expecting a tag %s but none found", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        if(!(o instanceof KeyValues))
        {
            throw new IOException(String.format("%d:%d: expecting a list of values for tag %s, got a string or number", new Object[] {
                Integer.valueOf(line), Integer.valueOf(column), key
            }));
        } else
        {
            remove(key);
            return (KeyValues)o;
        }
    }

    protected void error(String message)
        throws IOException
    {
        throw new IOException(String.format("%d:%d: %s", new Object[] {
            Integer.valueOf(line), Integer.valueOf(column), message
        }));
    }

    private static final long serialVersionUID = 0x522a084d3a2dc44cL;
    public String key;
    public int line;
    public int column;
}

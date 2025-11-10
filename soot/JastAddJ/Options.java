// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Options.java

package soot.JastAddJ;

import java.io.*;
import java.util.*;

public class Options
{
    static class Option
    {

        public String name;
        public boolean hasValue;
        public boolean isCollection;

        public Option(String name, boolean hasValue, boolean isCollection)
        {
            this.name = name;
            this.hasValue = hasValue;
            this.isCollection = isCollection;
        }
    }


    public Options()
    {
        options = new HashMap();
        optionDescriptions = new HashMap();
        files = new HashSet();
    }

    public Collection files()
    {
        return files;
    }

    public void initOptions()
    {
        options = new HashMap();
        optionDescriptions = new HashMap();
        files = new HashSet();
    }

    public void addKeyOption(String name)
    {
        if(optionDescriptions.containsKey(name))
        {
            throw new Error((new StringBuilder()).append("Command line definition error: option description for ").append(name).append(" is multiply declared").toString());
        } else
        {
            optionDescriptions.put(name, new Option(name, false, false));
            return;
        }
    }

    public void addKeyValueOption(String name)
    {
        if(optionDescriptions.containsKey(name))
        {
            throw new Error((new StringBuilder()).append("Command line definition error: option description for ").append(name).append(" is multiply declared").toString());
        } else
        {
            optionDescriptions.put(name, new Option(name, true, false));
            return;
        }
    }

    public void addKeyCollectionOption(String name)
    {
        if(optionDescriptions.containsKey(name))
        {
            throw new Error((new StringBuilder()).append("Command line definition error: option description for ").append(name).append(" is multiply declared").toString());
        } else
        {
            optionDescriptions.put(name, new Option(name, true, true));
            return;
        }
    }

    public void addOptionDescription(String name, boolean value)
    {
        if(optionDescriptions.containsKey(name))
        {
            throw new Error((new StringBuilder()).append("Command line definition error: option description for ").append(name).append(" is multiply declared").toString());
        } else
        {
            optionDescriptions.put(name, new Option(name, value, false));
            return;
        }
    }

    public void addOptionDescription(String name, boolean value, boolean isCollection)
    {
        if(optionDescriptions.containsKey(name))
        {
            throw new Error((new StringBuilder()).append("Command line definition error: option description for ").append(name).append(" is multiply declared").toString());
        } else
        {
            optionDescriptions.put(name, new Option(name, value, isCollection));
            return;
        }
    }

    public void addOptions(String args[])
    {
        for(int i = 0; i < args.length; i++)
        {
            String arg = args[i];
            if(arg.startsWith("@"))
            {
                try
                {
                    String fileName = arg.substring(1, arg.length());
                    FileReader r = new FileReader(fileName);
                    StreamTokenizer tokenizer = new StreamTokenizer(r);
                    tokenizer.resetSyntax();
                    tokenizer.whitespaceChars(32, 32);
                    tokenizer.whitespaceChars(9, 9);
                    tokenizer.whitespaceChars(12, 12);
                    tokenizer.whitespaceChars(10, 10);
                    tokenizer.whitespaceChars(13, 13);
                    tokenizer.wordChars(33, 255);
                    ArrayList list = new ArrayList();
                    for(int next = tokenizer.nextToken(); next != -1; next = tokenizer.nextToken())
                        if(next == -3)
                            list.add(tokenizer.sval);

                    String newArgs[] = new String[list.size()];
                    int index = 0;
                    for(Iterator iter = list.iterator(); iter.hasNext();)
                    {
                        newArgs[index] = (String)iter.next();
                        index++;
                    }

                    addOptions(newArgs);
                    r.close();
                }
                catch(FileNotFoundException e)
                {
                    System.err.println((new StringBuilder()).append("File not found: ").append(arg.substring(1)).toString());
                }
                catch(IOException e)
                {
                    System.err.println((new StringBuilder()).append("Exception: ").append(e.getMessage()).toString());
                }
                continue;
            }
            if(arg.startsWith("-"))
            {
                if(!optionDescriptions.containsKey(arg))
                    throw new Error((new StringBuilder()).append("Command line argument error: option ").append(arg).append(" is not defined").toString());
                Option o = (Option)optionDescriptions.get(arg);
                if(!o.isCollection && options.containsKey(arg))
                    throw new Error((new StringBuilder()).append("Command line argument error: option ").append(arg).append(" is multiply defined").toString());
                if(o.hasValue && !o.isCollection)
                {
                    String value = null;
                    if(i + 1 > args.length - 1)
                        throw new Error((new StringBuilder()).append("Command line argument error: value missing for key ").append(arg).toString());
                    value = args[i + 1];
                    if(value.startsWith("-"))
                        throw new Error((new StringBuilder()).append("Command line argument error: value missing for key ").append(arg).toString());
                    i++;
                    options.put(arg, value);
                    continue;
                }
                if(o.hasValue && o.isCollection)
                {
                    String value = null;
                    if(i + 1 > args.length - 1)
                        throw new Error((new StringBuilder()).append("Command line argument error: value missing for key ").append(arg).toString());
                    value = args[i + 1];
                    if(value.startsWith("-"))
                        throw new Error((new StringBuilder()).append("Command line argument error: value missing for key ").append(arg).toString());
                    i++;
                    Collection c = (Collection)options.get(arg);
                    if(c == null)
                        c = new ArrayList();
                    c.add(value);
                    options.put(arg, c);
                } else
                {
                    options.put(arg, null);
                }
            } else
            {
                files.add(arg);
            }
        }

    }

    public boolean hasOption(String name)
    {
        return options.containsKey(name);
    }

    public void setOption(String name)
    {
        options.put(name, null);
    }

    public boolean hasValueForOption(String name)
    {
        return options.containsKey(name) && options.get(name) != null;
    }

    public String getValueForOption(String name)
    {
        if(!hasValueForOption(name))
            throw new Error((new StringBuilder()).append("Command line argument error: key ").append(name).append(" does not have a value").toString());
        else
            return (String)options.get(name);
    }

    public void setValueForOption(String value, String option)
    {
        options.put(option, value);
    }

    public Collection getValueCollectionForOption(String name)
    {
        if(!hasValueForOption(name))
            throw new Error((new StringBuilder()).append("Command line argument error: key ").append(name).append(" does not have a value").toString());
        else
            return (Collection)options.get(name);
    }

    public boolean verbose()
    {
        return hasOption("-verbose");
    }

    private Map options;
    private Map optionDescriptions;
    private HashSet files;
}

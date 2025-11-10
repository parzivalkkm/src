// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Environment.java

package org.graphstream.util;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Environment
    implements Cloneable
{

    public Environment()
    {
        configFileName = "config";
        configFileRead = false;
        parameters = new Hashtable();
    }

    public static Environment getGlobalEnvironment()
    {
        if(GLOBAL_ENV == null)
            GLOBAL_ENV = new Environment();
        return GLOBAL_ENV;
    }

    public boolean isLocked()
    {
        return locked;
    }

    public String getParameter(String parameter)
    {
        String p = (String)parameters.get(parameter);
        return p != null ? p : "";
    }

    public boolean hasParameter(String parameter)
    {
        return parameters.get(parameter) != null;
    }

    public boolean getBooleanParameter(String parameter)
    {
        int val = getBooleanParameteri(parameter);
        return val == 1;
    }

    public int getBooleanParameteri(String parameter)
    {
        String p = (String)parameters.get(parameter);
        if(p != null)
        {
            p = p.toLowerCase();
            if(p.equals("1"))
                return 1;
            if(p.equals("true"))
                return 1;
            if(p.equals("on"))
                return 1;
            return !p.equals("yes") ? 0 : 1;
        } else
        {
            return -1;
        }
    }

    public double getNumberParameter(String parameter)
    {
        String p = (String)parameters.get(parameter);
        if(p != null)
            try
            {
                return Double.parseDouble(p);
            }
            catch(NumberFormatException e)
            {
                return 0.0D;
            }
        else
            return 0.0D;
    }

    public int getParameterCount()
    {
        return parameters.size();
    }

    public Set getParametersKeySet()
    {
        return parameters.keySet();
    }

    public Environment clone()
    {
        Environment e = new Environment();
        e.configFileName = configFileName;
        e.configFileRead = configFileRead;
        e.locked = locked;
        String key;
        for(Iterator i$ = parameters.keySet().iterator(); i$.hasNext(); e.parameters.put(key, parameters.get(key)))
            key = (String)i$.next();

        return e;
    }

    public void setParameter(String parameter, String value)
    {
        if(!locked)
            parameters.put(parameter, value);
        else
        if(parameters.get(parameter) != null)
            parameters.put(parameter, value);
    }

    public void lockEnvironment(boolean on)
    {
        locked = on;
    }

    public void initializeFieldsOf(Object object)
    {
        Method methods[] = object.getClass().getMethods();
        Method arr$[] = methods;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Method method = arr$[i$];
            if(!method.getName().startsWith("set"))
                continue;
            Class types[] = method.getParameterTypes();
            if(types.length != 1)
                continue;
            String name = (new StringBuilder()).append(method.getName().substring(3, 4).toLowerCase()).append(method.getName().substring(4)).toString();
            String value = (String)parameters.get(name);
            if(value != null)
                invokeSetMethod(object, method, types, name, value);
        }

    }

    public transient void initializeFieldsOf(Object object, String fieldList[])
    {
        Method methods[] = object.getClass().getMethods();
        HashSet names = new HashSet();
        String arr$[] = fieldList;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String s = arr$[i$];
            names.add(s);
        }

        arr$ = methods;
        len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Method method = arr$[i$];
            if(!method.getName().startsWith("set"))
                continue;
            Class types[] = method.getParameterTypes();
            if(types.length != 1)
                continue;
            String name = (new StringBuilder()).append(method.getName().substring(3, 4).toLowerCase()).append(method.getName().substring(4)).toString();
            if(!names.contains(name))
                continue;
            String value = (String)parameters.get(name);
            if(value != null)
                invokeSetMethod(object, method, types, name, value);
        }

    }

    protected void initializeFieldsOf(Object object, Collection fieldList)
    {
        Method methods[] = object.getClass().getMethods();
        Method arr$[] = methods;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Method method = arr$[i$];
            if(!method.getName().startsWith("set"))
                continue;
            Class types[] = method.getParameterTypes();
            if(types.length != 1)
                continue;
            String name = method.getName().substring(3).toLowerCase();
            if(!fieldList.contains(name))
                continue;
            String value = (String)parameters.get(name);
            if(value != null)
                invokeSetMethod(object, method, types, name, value);
        }

    }

    protected void invokeSetMethod(Object object, Method method, Class types[], String name, String value)
    {
        try
        {
            if(types[0] == Long.TYPE)
                try
                {
                    long val = Long.parseLong(value);
                    method.invoke(object, new Object[] {
                        new Long(val)
                    });
                }
                catch(NumberFormatException e)
                {
                    logger.warning(String.format("cannot set '%s' to the value '%s', values is not a long%n", new Object[] {
                        method.toString(), value
                    }));
                }
            else
            if(types[0] == Integer.TYPE)
                try
                {
                    int val = (int)Double.parseDouble(value);
                    method.invoke(object, new Object[] {
                        new Integer(val)
                    });
                }
                catch(NumberFormatException e)
                {
                    logger.warning(String.format("cannot set '%s' to the value '%s', values is not a int%n", new Object[] {
                        method.toString(), value
                    }));
                }
            else
            if(types[0] == Double.TYPE)
                try
                {
                    double val = Double.parseDouble(value);
                    method.invoke(object, new Object[] {
                        new Double(val)
                    });
                }
                catch(NumberFormatException e)
                {
                    logger.warning(String.format("cannot set '%s' to the value '%s', values is not a double%n", new Object[] {
                        method.toString(), value
                    }));
                }
            else
            if(types[0] == Float.TYPE)
                try
                {
                    float val = Float.parseFloat(value);
                    method.invoke(object, new Object[] {
                        new Float(val)
                    });
                }
                catch(NumberFormatException e)
                {
                    logger.warning(String.format("cannot set '%s' to the value '%s', values is not a float%n", new Object[] {
                        method.toString(), value
                    }));
                }
            else
            if(types[0] == Boolean.TYPE)
                try
                {
                    boolean val = false;
                    value = value.toLowerCase();
                    if(value.equals("1") || value.equals("true") || value.equals("yes") || value.equals("on"))
                        val = true;
                    method.invoke(object, new Object[] {
                        new Boolean(val)
                    });
                }
                catch(NumberFormatException e)
                {
                    logger.warning(String.format("cannot set '%s' to the value '%s', values is not a boolean%n", new Object[] {
                        method.toString(), value
                    }));
                }
            else
            if(types[0] == java/lang/String)
                method.invoke(object, new Object[] {
                    value
                });
            else
                logger.warning(String.format("cannot match parameter '%s' and the method '%s'%n", new Object[] {
                    value, method.toString()
                }));
        }
        catch(InvocationTargetException ite)
        {
            logger.warning(String.format("cannot invoke method '%s' : invocation targer error : %s%n", new Object[] {
                method.toString(), ite.getMessage()
            }));
        }
        catch(IllegalAccessException iae)
        {
            logger.warning(String.format("cannot invoke method '%s' : illegal access error : %s%n", new Object[] {
                method.toString(), iae.getMessage()
            }));
        }
    }

    public void printParameters(PrintStream out)
    {
        out.println(toString());
    }

    public void printParameters()
    {
        printParameters(System.out);
    }

    public String toString()
    {
        return parameters.toString();
    }

    public void readCommandLine(String args[])
    {
        readCommandLine(args, null);
    }

    public void readCommandLine(String args[], Collection trashcan)
    {
        String arr$[] = args;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String arg = arr$[i$];
            boolean startsWithMinus = arg.startsWith("-");
            int equalPos = arg.indexOf('=');
            String value = "true";
            if(equalPos >= 0)
            {
                value = arg.substring(equalPos + 1);
                if(startsWithMinus)
                    arg = arg.substring(1, equalPos);
                else
                    arg = arg.substring(0, equalPos);
                parameters.put(arg, value);
                continue;
            }
            if(startsWithMinus)
            {
                arg = arg.substring(1);
                parameters.put(arg, value);
            } else
            {
                readConfigFile(arg, trashcan);
            }
        }

    }

    protected void readConfigFile(String filename, Collection trashcan)
    {
        int count = 0;
        try
        {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            do
            {
                String str;
                if((str = br.readLine()) == null)
                    break;
                count++;
                if(str.length() > 0 && !str.substring(0, 1).equals("#"))
                {
                    String val[] = str.split("=");
                    if(val.length != 2)
                    {
                        if(val.length == 1)
                        {
                            parameters.put(val[0].trim(), "true");
                        } else
                        {
                            logger.warning(String.format("Something is wrong with the configuration file \"%s\"near line %d :\n %s", new Object[] {
                                filename, Integer.valueOf(count), str
                            }));
                            if(trashcan != null)
                                trashcan.add(str);
                        }
                    } else
                    {
                        String s0 = val[0].trim();
                        String s1 = val[1].trim();
                        parameters.put(s0, s1);
                    }
                }
            } while(true);
        }
        catch(FileNotFoundException fnfe)
        {
            System.err.printf("Tried to open \"%s\" as a config file: file not found.%n", new Object[] {
                filename
            });
            if(trashcan != null)
                trashcan.add(filename);
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
            System.exit(0);
        }
    }

    public void writeParameterFile(String fileName)
        throws IOException
    {
        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
        Set ks = parameters.keySet();
        for(Iterator i$ = ks.iterator(); i$.hasNext(); bw.newLine())
        {
            String key = (String)i$.next();
            bw.write((new StringBuilder()).append(key).append(" = ").append((String)parameters.get(key)).toString());
        }

        bw.close();
    }

    protected void readConfigurationFile()
    {
        try
        {
            readParameterFile(configFileName);
            configFileRead = true;
        }
        catch(IOException ioe)
        {
            logger.log(Level.WARNING, String.format("%-5s : %s : %s\n", new Object[] {
                "Warning", "Environment", "Something wrong while reading the configuration file."
            }), ioe);
        }
    }

    public void readParameterFile(String fileName)
        throws IOException
    {
        int count = 0;
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        do
        {
            String str;
            if((str = br.readLine()) == null)
                break;
            count++;
            if(str.length() > 0 && !str.startsWith("#"))
            {
                String val[] = str.split("=");
                if(val.length != 2)
                {
                    logger.warning(String.format("%-5s : %s : %s\n", new Object[] {
                        "Warn", "Environment", (new StringBuilder()).append("Something is wrong in your configuration file near line ").append(count).append(" : \n").append(Arrays.toString(val)).toString()
                    }));
                } else
                {
                    String s0 = val[0].trim();
                    String s1 = val[1].trim();
                    setParameter(s0, s1);
                }
            }
        } while(true);
        br.close();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/util/Environment.getSimpleName());
    protected String configFileName;
    protected boolean configFileRead;
    protected Hashtable parameters;
    protected boolean locked;
    public static Environment GLOBAL_ENV;

}

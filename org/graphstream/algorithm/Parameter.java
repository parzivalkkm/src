// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parameter.java

package org.graphstream.algorithm;

import java.io.*;
import java.lang.reflect.*;
import java.util.*;

// Referenced classes of package org.graphstream.algorithm:
//            DefineParameter, InvalidParameterException, MissingParameterException

public class Parameter
{
    public static class ParametersProcessor
    {

        private void init(Object obj)
        {
            fields = new HashMap();
            params = new HashMap();
            definedParameters = new HashMap();
            if(obj.getClass().isArray())
            {
                Object objects[] = (Object[])(Object[])obj;
                Object arr$[] = objects;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Object o = arr$[i$];
                    buildFields(o);
                }

            } else
            {
                buildFields(obj);
            }
        }

        public void process()
            throws InvalidParameterException, MissingParameterException
        {
            checkNonOptionalParameters();
            LinkedList remainingParameters = new LinkedList(params.keySet());
            Iterator i$ = fields.keySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Field f = (Field)i$.next();
                DefineParameter dp = (DefineParameter)f.getAnnotation(org/graphstream/algorithm/DefineParameter);
                if(params.containsKey(dp.name()))
                {
                    try
                    {
                        f.setAccessible(true);
                    }
                    catch(Exception e) { }
                    Object value = params.get(dp.name());
                    setValue(dp, f, value);
                    remainingParameters.remove(dp.name());
                }
            } while(true);
            if(remainingParameters.size() > 0)
            {
                String uneatenParams = "";
                for(Iterator i$ = remainingParameters.iterator(); i$.hasNext();)
                {
                    String s = (String)i$.next();
                    uneatenParams = (new StringBuilder()).append(uneatenParams).append(String.format("%s\"%s\"", new Object[] {
                        uneatenParams.length() <= 0 ? "" : ", ", s
                    })).toString();
                }

                throw new InvalidParameterException("some parameters does not exist : %s", new Object[] {
                    uneatenParams
                });
            } else
            {
                return;
            }
        }

        protected void buildFields(Object obj)
        {
            for(Class cls = obj.getClass(); cls != java/lang/Object; cls = cls.getSuperclass())
            {
                Field clsFields[] = cls.getDeclaredFields();
                if(clsFields == null)
                    continue;
                Field arr$[] = clsFields;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Field f = arr$[i$];
                    DefineParameter dp = (DefineParameter)f.getAnnotation(org/graphstream/algorithm/DefineParameter);
                    if(dp != null)
                    {
                        fields.put(f, obj);
                        definedParameters.put(dp.name(), f);
                    }
                }

            }

        }

        protected transient void buildParametersMap(Parameter parameters[])
        {
            Parameter arr$[] = parameters;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                Parameter p = arr$[i$];
                params.put(p.getKey(), p.getValue());
            }

        }

        protected void buildParametersMap(Properties prop)
        {
            Iterator i$ = prop.stringPropertyNames().iterator();
label0:
            do
            {
                if(i$.hasNext())
                {
                    String key = (String)i$.next();
                    Field f = (Field)definedParameters.get(key);
                    String v = prop.getProperty(key);
                    Class type = f.getType();
                    if(type.equals(java/lang/String))
                    {
                        params.put(key, v);
                        continue;
                    }
                    if(type.equals(java/lang/Double) || type.equals(Double.TYPE))
                    {
                        params.put(key, Double.valueOf(v));
                        continue;
                    }
                    if(type.equals(java/lang/Float) || type.equals(Float.TYPE))
                    {
                        params.put(key, Float.valueOf(v));
                        continue;
                    }
                    if(type.equals(java/lang/Integer) || type.equals(Integer.TYPE))
                    {
                        params.put(key, Integer.valueOf(v));
                        continue;
                    }
                    if(type.equals(java/lang/Long) || type.equals(Long.TYPE))
                    {
                        params.put(key, Long.valueOf(v));
                        continue;
                    }
                    if(type.equals(java/lang/Boolean) || type.equals(Boolean.TYPE))
                    {
                        params.put(key, Boolean.valueOf(v));
                        continue;
                    }
                    if(type.isEnum())
                    {
                        Class e = type;
                        Enum arr$[] = (Enum[])e.getEnumConstants();
                        int len$ = arr$.length;
                        int i$ = 0;
                        do
                        {
                            if(i$ >= len$)
                                continue label0;
                            Enum en = arr$[i$];
                            if(en.name().equals(v))
                            {
                                params.put(key, en);
                                continue label0;
                            }
                            i$++;
                        } while(true);
                    } else
                    {
                        throw new UnsupportedOperationException(type.getName());
                    }
                }
                return;
            } while(true);
        }

        protected void setValue(DefineParameter dp, Field f, Object value)
            throws InvalidParameterException
        {
            checkValue(dp, f, value);
            Object env = fields.get(f);
            callBeforeSetTrigger(dp, f, value);
            if(dp.setter().length() == 0)
                try
                {
                    f.set(env, value);
                }
                catch(IllegalArgumentException e)
                {
                    throw new InvalidParameterException("invalid value type for %s, %s expected", new Object[] {
                        dp.name(), f.getType().getName()
                    });
                }
                catch(IllegalAccessException e)
                {
                    throw new InvalidParameterException("parameter value can not be set. maybe a permission problem", new Object[0]);
                }
            else
                callSetter(dp, f, value);
            callAfterSetTrigger(dp, f, value);
        }

        protected void checkValue(DefineParameter dp, Field f, Object value)
            throws InvalidParameterException
        {
            boolean isNumber = value instanceof Number;
            if(dp.type() != java/lang/Object && !dp.type().isAssignableFrom(value.getClass()))
                throw new InvalidParameterException("invalid parameter type, should be %s", new Object[] {
                    dp.type().getName()
                });
            if(!Double.isNaN(dp.min()) || !Double.isNaN(dp.max()))
            {
                if(!isNumber)
                    throw new InvalidParameterException("min or max defined but value is not a number for %s", new Object[] {
                        dp.name()
                    });
                Number n = (Number)value;
                if(dp.min() != (0.0D / 0.0D) && n.doubleValue() < dp.min())
                    throw new InvalidParameterException(String.format("bad value for \"%s\", %f < min", new Object[] {
                        dp.name(), Double.valueOf(n.doubleValue())
                    }), new Object[0]);
                if(dp.max() != (0.0D / 0.0D) && n.doubleValue() > dp.max())
                    throw new InvalidParameterException(String.format("bad value for \"%s\", %f > max", new Object[] {
                        dp.name(), Double.valueOf(n.doubleValue())
                    }), new Object[0]);
            }
            if(dp.strings().length > 0)
            {
                if(value.getClass() != java/lang/String)
                    throw new InvalidParameterException("value should be a String", new Object[0]);
                String s = (String)value;
                boolean found = false;
                String arr$[] = dp.strings();
                int len$ = arr$.length;
                int i$ = 0;
                do
                {
                    if(i$ >= len$)
                        break;
                    String alt = arr$[i$];
                    if(alt.equals(s))
                    {
                        found = true;
                        break;
                    }
                    i$++;
                } while(true);
                if(!found)
                    throw new InvalidParameterException("\"%s\" is not in the allowed values for %s", new Object[] {
                        value, dp.name()
                    });
            }
        }

        protected void checkNonOptionalParameters()
            throws MissingParameterException
        {
            for(Iterator i$ = fields.keySet().iterator(); i$.hasNext();)
            {
                Field f = (Field)i$.next();
                DefineParameter dp = (DefineParameter)f.getAnnotation(org/graphstream/algorithm/DefineParameter);
                if(!dp.optional() && !params.containsKey(dp.name()))
                    throw new MissingParameterException("parameter \"%s\" is missing", new Object[] {
                        dp.name()
                    });
            }

        }

        protected void callSetter(DefineParameter dp, Field f, Object value)
            throws InvalidParameterException
        {
            Object env = fields.get(f);
            Method setter = null;
label0:
            for(Class cls = env.getClass(); setter == null && cls != java/lang/Object; cls = cls.getSuperclass())
            {
                Method methods[] = cls.getDeclaredMethods();
                if(methods == null)
                    continue;
                Method arr$[] = methods;
                int len$ = arr$.length;
                int i$ = 0;
                do
                {
                    if(i$ >= len$)
                        continue label0;
                    Method m = arr$[i$];
                    if(m.getName().equals(dp.setter()))
                    {
                        setter = m;
                        continue label0;
                    }
                    i$++;
                } while(true);
            }

            if(setter == null)
                throw new InvalidParameterException("'setter' '%s()' can not be found for %s", new Object[] {
                    dp.setter(), dp.name()
                });
            Object args[] = null;
            switch(setter.getParameterTypes().length)
            {
            case 1: // '\001'
                args = (new Object[] {
                    value
                });
                break;

            case 2: // '\002'
                args = (new Object[] {
                    dp.name(), value
                });
                break;

            default:
                throw new InvalidParameterException("bad argument count in 'setter' '%s()' for %s", new Object[] {
                    dp.setter(), dp.name()
                });
            }
            try
            {
                setter.invoke(env, args);
            }
            catch(IllegalArgumentException e)
            {
                throw new InvalidParameterException("bad arguments in 'setter' '%s()'for %s", new Object[] {
                    dp.setter(), dp.name()
                });
            }
            catch(IllegalAccessException e)
            {
                throw new InvalidParameterException("illegal access to 'setter' '%s()' for %s", new Object[] {
                    dp.setter(), dp.name()
                });
            }
            catch(InvocationTargetException e)
            {
                throw new InvalidParameterException("invocation error of 'setter' '%s()' for %s", new Object[] {
                    dp.setter(), dp.name()
                });
            }
        }

        protected void callBeforeSetTrigger(DefineParameter dp, Field f, Object value)
            throws InvalidParameterException
        {
            if(dp.beforeSet().length() > 0)
            {
                Object env = fields.get(f);
                Method beforeSet = null;
label0:
                for(Class cls = env.getClass(); beforeSet == null && cls != java/lang/Object; cls = cls.getSuperclass())
                {
                    Method methods[] = cls.getDeclaredMethods();
                    if(methods == null)
                        continue;
                    Method arr$[] = methods;
                    int len$ = arr$.length;
                    int i$ = 0;
                    do
                    {
                        if(i$ >= len$)
                            continue label0;
                        Method m = arr$[i$];
                        if(m.getName().equals(dp.beforeSet()))
                        {
                            beforeSet = m;
                            continue label0;
                        }
                        i$++;
                    } while(true);
                }

                if(beforeSet == null)
                    throw new InvalidParameterException("'beforeSet' trigger '%s()' can not be found for %s", new Object[] {
                        dp.beforeSet(), dp.name()
                    });
                Object args[] = null;
                switch(beforeSet.getParameterTypes().length)
                {
                case 1: // '\001'
                    args = (new Object[] {
                        value
                    });
                    break;

                case 2: // '\002'
                    args = (new Object[] {
                        dp.name(), value
                    });
                    break;

                default:
                    throw new InvalidParameterException("two much arguments in 'beforeSet' trigger '%s()' for %s", new Object[] {
                        dp.beforeSet(), dp.name()
                    });

                case 0: // '\0'
                    break;
                }
                try
                {
                    beforeSet.invoke(env, args);
                }
                catch(IllegalArgumentException e)
                {
                    throw new InvalidParameterException("bad arguments in 'beforeSet' trigger '%s()'for %s", new Object[] {
                        dp.beforeSet(), dp.name()
                    });
                }
                catch(IllegalAccessException e)
                {
                    throw new InvalidParameterException("illegal access to 'beforeSet' trigger '%s()' for %s", new Object[] {
                        dp.beforeSet(), dp.name()
                    });
                }
                catch(InvocationTargetException e)
                {
                    throw new InvalidParameterException("invocation error of 'beforeSet' trigger '%s()' for %s", new Object[] {
                        dp.beforeSet(), dp.name()
                    });
                }
            }
        }

        protected void callAfterSetTrigger(DefineParameter dp, Field f, Object value)
            throws InvalidParameterException
        {
            Object env = fields.get(f);
            if(dp.afterSet().length() > 0)
            {
                Method afterSet = null;
label0:
                for(Class cls = env.getClass(); afterSet == null && cls != java/lang/Object; cls = cls.getSuperclass())
                {
                    Method methods[] = cls.getDeclaredMethods();
                    if(methods == null)
                        continue;
                    Method arr$[] = methods;
                    int len$ = arr$.length;
                    int i$ = 0;
                    do
                    {
                        if(i$ >= len$)
                            continue label0;
                        Method m = arr$[i$];
                        if(m.getName().equals(dp.afterSet()))
                        {
                            afterSet = m;
                            continue label0;
                        }
                        i$++;
                    } while(true);
                }

                if(afterSet == null)
                    throw new InvalidParameterException("'afterSet' trigger '%s()' can not be found for %s", new Object[] {
                        dp.afterSet(), dp.name()
                    });
                Object args[] = null;
                switch(afterSet.getParameterTypes().length)
                {
                case 1: // '\001'
                    args = (new Object[] {
                        value
                    });
                    break;

                case 2: // '\002'
                    args = (new Object[] {
                        dp.name(), value
                    });
                    break;

                default:
                    throw new InvalidParameterException("two much arguments in 'afterSet' trigger '%s()' for %s", new Object[] {
                        dp.afterSet(), dp.name()
                    });

                case 0: // '\0'
                    break;
                }
                try
                {
                    afterSet.invoke(env, args);
                }
                catch(IllegalArgumentException e)
                {
                    throw new InvalidParameterException("bad arguments in 'afterSet' trigger '%s()'for %s", new Object[] {
                        dp.afterSet(), dp.name()
                    });
                }
                catch(IllegalAccessException e)
                {
                    throw new InvalidParameterException("illegal access to 'afterSet' trigger '%s()' for %s", new Object[] {
                        dp.afterSet(), dp.name()
                    });
                }
                catch(InvocationTargetException e)
                {
                    throw new InvalidParameterException("invocation error of 'afterSet' trigger '%s()' for %s", new Object[] {
                        dp.afterSet(), dp.name()
                    });
                }
            }
        }

        HashMap definedParameters;
        HashMap fields;
        HashMap params;

        public ParametersProcessor(Object obj)
        {
            init(obj);
        }

        public ParametersProcessor(Object obj, Properties prop)
        {
            init(obj);
            buildParametersMap(prop);
        }

        public transient ParametersProcessor(Object obj, Parameter parameters[])
        {
            init(obj);
            if(parameters != null)
                buildParametersMap(parameters);
        }
    }


    public static final Parameter parameter(String key, Object value)
    {
        return new Parameter(key, value);
    }

    public static transient void processParameters(Object env, Parameter params[])
        throws InvalidParameterException, MissingParameterException
    {
        if(params == null || params.length == 0)
        {
            return;
        } else
        {
            ParametersProcessor pp = new ParametersProcessor(env, params);
            pp.process();
            return;
        }
    }

    public static void processParameters(Object env, Properties prop)
        throws InvalidParameterException, MissingParameterException
    {
        ParametersProcessor pp = new ParametersProcessor(env, prop);
        pp.process();
    }

    public static void processParameters(Object env, String propertiesPath)
        throws InvalidParameterException, MissingParameterException, InvalidPropertiesFormatException, IOException
    {
        boolean xml = propertiesPath.endsWith(".xml");
        FileInputStream in = new FileInputStream(propertiesPath);
        processParameters(env, ((InputStream) (in)), xml);
        in.close();
    }

    public static void processParameters(Object env, InputStream in, boolean xml)
        throws InvalidParameterException, MissingParameterException, InvalidPropertiesFormatException, IOException
    {
        Properties prop = new Properties();
        if(xml)
            prop.loadFromXML(in);
        else
            prop.load(in);
        processParameters(env, prop);
    }

    public static Properties exportParameters(Object env)
    {
        ParametersProcessor pp = new ParametersProcessor(env);
        Properties prop = new Properties();
        for(Iterator i$ = pp.fields.keySet().iterator(); i$.hasNext();)
        {
            Field f = (Field)i$.next();
            DefineParameter dp = (DefineParameter)f.getAnnotation(org/graphstream/algorithm/DefineParameter);
            try
            {
                f.setAccessible(true);
            }
            catch(Exception e) { }
            try
            {
                prop.setProperty(dp.name(), f.get(env).toString());
            }
            catch(IllegalArgumentException e)
            {
                e.printStackTrace();
            }
            catch(IllegalAccessException e)
            {
                e.printStackTrace();
            }
        }

        return prop;
    }

    public Parameter(String key, Object value)
    {
        this.key = key;
        this.value = value;
    }

    public String getKey()
    {
        return key;
    }

    public Object getValue()
    {
        return value;
    }

    protected String key;
    protected Object value;
}

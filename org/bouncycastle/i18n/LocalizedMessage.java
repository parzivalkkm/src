// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.util.*;
import org.bouncycastle.i18n.filter.Filter;
import org.bouncycastle.i18n.filter.TrustedInput;
import org.bouncycastle.i18n.filter.UntrustedInput;
import org.bouncycastle.i18n.filter.UntrustedUrlInput;

// Referenced classes of package org.bouncycastle.i18n:
//            MissingEntryException, LocaleString

public class LocalizedMessage
{
    protected class FilteredArguments
    {

        public boolean isEmpty()
        {
            return unpackedArgs.length == 0;
        }

        public Object[] getArguments()
        {
            return arguments;
        }

        public Object[] getFilteredArgs(Locale locale)
        {
            Object aobj[] = new Object[unpackedArgs.length];
            for(int i = 0; i < unpackedArgs.length; i++)
            {
                Object obj;
                if(filteredArgs[i] != null)
                {
                    obj = filteredArgs[i];
                } else
                {
                    obj = unpackedArgs[i];
                    if(isLocaleSpecific[i])
                    {
                        obj = ((LocaleString)obj).getLocaleString(locale);
                        obj = filter(argFilterType[i], obj);
                    } else
                    {
                        obj = filter(argFilterType[i], obj);
                        filteredArgs[i] = obj;
                    }
                }
                aobj[i] = obj;
            }

            return aobj;
        }

        private Object filter(int i, Object obj)
        {
            if(filter != null)
            {
                Object obj1 = null != obj ? obj : "null";
                switch(i)
                {
                case 0: // '\0'
                    return obj1;

                case 1: // '\001'
                    return filter.doFilter(obj1.toString());

                case 2: // '\002'
                    return filter.doFilterUrl(obj1.toString());
                }
                return null;
            } else
            {
                return obj;
            }
        }

        public Filter getFilter()
        {
            return filter;
        }

        public void setFilter(Filter filter1)
        {
            if(filter1 != filter)
            {
                for(int i = 0; i < unpackedArgs.length; i++)
                    filteredArgs[i] = null;

            }
            filter = filter1;
        }

        protected static final int NO_FILTER = 0;
        protected static final int FILTER = 1;
        protected static final int FILTER_URL = 2;
        protected Filter filter;
        protected boolean isLocaleSpecific[];
        protected int argFilterType[];
        protected Object arguments[];
        protected Object unpackedArgs[];
        protected Object filteredArgs[];

        FilteredArguments()
        {
            this(new Object[0]);
        }

        FilteredArguments(Object aobj[])
        {
            filter = null;
            arguments = aobj;
            unpackedArgs = new Object[aobj.length];
            filteredArgs = new Object[aobj.length];
            isLocaleSpecific = new boolean[aobj.length];
            argFilterType = new int[aobj.length];
            for(int i = 0; i < aobj.length; i++)
            {
                if(aobj[i] instanceof TrustedInput)
                {
                    unpackedArgs[i] = ((TrustedInput)aobj[i]).getInput();
                    argFilterType[i] = 0;
                } else
                if(aobj[i] instanceof UntrustedInput)
                {
                    unpackedArgs[i] = ((UntrustedInput)aobj[i]).getInput();
                    if(aobj[i] instanceof UntrustedUrlInput)
                        argFilterType[i] = 2;
                    else
                        argFilterType[i] = 1;
                } else
                {
                    unpackedArgs[i] = aobj[i];
                    argFilterType[i] = 1;
                }
                isLocaleSpecific[i] = unpackedArgs[i] instanceof LocaleString;
            }

        }
    }


    public LocalizedMessage(String s, String s1)
        throws NullPointerException
    {
        encoding = "ISO-8859-1";
        extraArgs = null;
        filter = null;
        loader = null;
        if(s == null || s1 == null)
        {
            throw new NullPointerException();
        } else
        {
            id = s1;
            resource = s;
            arguments = new FilteredArguments();
            return;
        }
    }

    public LocalizedMessage(String s, String s1, String s2)
        throws NullPointerException, UnsupportedEncodingException
    {
        encoding = "ISO-8859-1";
        extraArgs = null;
        filter = null;
        loader = null;
        if(s == null || s1 == null)
            throw new NullPointerException();
        id = s1;
        resource = s;
        arguments = new FilteredArguments();
        if(!Charset.isSupported(s2))
        {
            throw new UnsupportedEncodingException("The encoding \"" + s2 + "\" is not supported.");
        } else
        {
            encoding = s2;
            return;
        }
    }

    public LocalizedMessage(String s, String s1, Object aobj[])
        throws NullPointerException
    {
        encoding = "ISO-8859-1";
        extraArgs = null;
        filter = null;
        loader = null;
        if(s == null || s1 == null || aobj == null)
        {
            throw new NullPointerException();
        } else
        {
            id = s1;
            resource = s;
            arguments = new FilteredArguments(aobj);
            return;
        }
    }

    public LocalizedMessage(String s, String s1, String s2, Object aobj[])
        throws NullPointerException, UnsupportedEncodingException
    {
        encoding = "ISO-8859-1";
        extraArgs = null;
        filter = null;
        loader = null;
        if(s == null || s1 == null || aobj == null)
            throw new NullPointerException();
        id = s1;
        resource = s;
        arguments = new FilteredArguments(aobj);
        if(!Charset.isSupported(s2))
        {
            throw new UnsupportedEncodingException("The encoding \"" + s2 + "\" is not supported.");
        } else
        {
            encoding = s2;
            return;
        }
    }

    public String getEntry(String s, Locale locale, TimeZone timezone)
        throws MissingEntryException
    {
        String s1;
        s1 = id;
        if(s != null)
            s1 = s1 + "." + s;
        String s2;
        ResourceBundle resourcebundle;
        if(loader == null)
            resourcebundle = ResourceBundle.getBundle(resource, locale);
        else
            resourcebundle = ResourceBundle.getBundle(resource, locale, loader);
        s2 = resourcebundle.getString(s1);
        if(!encoding.equals("ISO-8859-1"))
            s2 = new String(s2.getBytes("ISO-8859-1"), encoding);
        if(!arguments.isEmpty())
            s2 = formatWithTimeZone(s2, arguments.getFilteredArgs(locale), locale, timezone);
        s2 = addExtraArgs(s2, locale);
        return s2;
        Object obj;
        obj;
        throw new MissingEntryException("Can't find entry " + s1 + " in resource file " + resource + ".", resource, s1, locale, loader == null ? getClassLoader() : loader);
        obj;
        throw new RuntimeException(((Throwable) (obj)));
    }

    protected String formatWithTimeZone(String s, Object aobj[], Locale locale, TimeZone timezone)
    {
        MessageFormat messageformat = new MessageFormat(" ");
        messageformat.setLocale(locale);
        messageformat.applyPattern(s);
        if(!timezone.equals(TimeZone.getDefault()))
        {
            java.text.Format aformat[] = messageformat.getFormats();
            for(int i = 0; i < aformat.length; i++)
                if(aformat[i] instanceof DateFormat)
                {
                    DateFormat dateformat = (DateFormat)aformat[i];
                    dateformat.setTimeZone(timezone);
                    messageformat.setFormat(i, dateformat);
                }

        }
        return messageformat.format(((Object) (aobj)));
    }

    protected String addExtraArgs(String s, Locale locale)
    {
        if(extraArgs != null)
        {
            StringBuffer stringbuffer = new StringBuffer(s);
            Object aobj[] = extraArgs.getFilteredArgs(locale);
            for(int i = 0; i < aobj.length; i++)
                stringbuffer.append(aobj[i]);

            s = stringbuffer.toString();
        }
        return s;
    }

    public void setFilter(Filter filter1)
    {
        arguments.setFilter(filter1);
        if(extraArgs != null)
            extraArgs.setFilter(filter1);
        filter = filter1;
    }

    public Filter getFilter()
    {
        return filter;
    }

    public void setClassLoader(ClassLoader classloader)
    {
        loader = classloader;
    }

    public ClassLoader getClassLoader()
    {
        return loader;
    }

    public String getId()
    {
        return id;
    }

    public String getResource()
    {
        return resource;
    }

    public Object[] getArguments()
    {
        return arguments.getArguments();
    }

    public void setExtraArgument(Object obj)
    {
        setExtraArguments(new Object[] {
            obj
        });
    }

    public void setExtraArguments(Object aobj[])
    {
        if(aobj != null)
        {
            extraArgs = new FilteredArguments(aobj);
            extraArgs.setFilter(filter);
        } else
        {
            extraArgs = null;
        }
    }

    public Object[] getExtraArgs()
    {
        return extraArgs != null ? extraArgs.getArguments() : null;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("Resource: \"").append(resource);
        stringbuffer.append("\" Id: \"").append(id).append("\"");
        stringbuffer.append(" Arguments: ").append(arguments.getArguments().length).append(" normal, ").append(extraArgs.getArguments().length).append(" extra");
        stringbuffer.append(" Encoding: ").append(encoding);
        stringbuffer.append(" ClassLoader: ").append(loader);
        return stringbuffer.toString();
    }

    protected final String id;
    protected final String resource;
    public static final String DEFAULT_ENCODING = "ISO-8859-1";
    protected String encoding;
    protected FilteredArguments arguments;
    protected FilteredArguments extraArgs;
    protected Filter filter;
    protected ClassLoader loader;
}

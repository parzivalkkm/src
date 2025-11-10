// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnitCommandLineParseResult.java

package org.junit.runner;

import java.util.*;
import org.junit.internal.Classes;
import org.junit.runners.model.InitializationError;

// Referenced classes of package org.junit.runner:
//            Request, FilterFactories, FilterFactory, Computer

class JUnitCommandLineParseResult
{
    public static class CommandLineParserError extends Exception
    {

        private static final long serialVersionUID = 1L;

        public CommandLineParserError(String message)
        {
            super(message);
        }
    }


    JUnitCommandLineParseResult()
    {
    }

    public List getFilterSpecs()
    {
        return Collections.unmodifiableList(filterSpecs);
    }

    public List getClasses()
    {
        return Collections.unmodifiableList(classes);
    }

    public static JUnitCommandLineParseResult parse(String args[])
    {
        JUnitCommandLineParseResult result = new JUnitCommandLineParseResult();
        result.parseArgs(args);
        return result;
    }

    private void parseArgs(String args[])
    {
        parseParameters(parseOptions(args));
    }

    transient String[] parseOptions(String args[])
    {
        for(int i = 0; i != args.length; i++)
        {
            String arg = args[i];
            if(arg.equals("--"))
                return copyArray(args, i + 1, args.length);
            if(arg.startsWith("--"))
            {
                if(arg.startsWith("--filter=") || arg.equals("--filter"))
                {
                    String filterSpec;
                    if(arg.equals("--filter"))
                    {
                        if(++i < args.length)
                        {
                            filterSpec = args[i];
                        } else
                        {
                            parserErrors.add(new CommandLineParserError((new StringBuilder()).append(arg).append(" value not specified").toString()));
                            break;
                        }
                    } else
                    {
                        filterSpec = arg.substring(arg.indexOf('=') + 1);
                    }
                    filterSpecs.add(filterSpec);
                } else
                {
                    parserErrors.add(new CommandLineParserError((new StringBuilder()).append("JUnit knows nothing about the ").append(arg).append(" option").toString()));
                }
            } else
            {
                return copyArray(args, i, args.length);
            }
        }

        return new String[0];
    }

    private String[] copyArray(String args[], int from, int to)
    {
        ArrayList result = new ArrayList();
        for(int j = from; j != to; j++)
            result.add(args[j]);

        return (String[])result.toArray(new String[result.size()]);
    }

    void parseParameters(String args[])
    {
        String arr$[] = args;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            String arg = arr$[i$];
            try
            {
                classes.add(Classes.getClass(arg));
            }
            catch(ClassNotFoundException e)
            {
                parserErrors.add(new IllegalArgumentException((new StringBuilder()).append("Could not find class [").append(arg).append("]").toString(), e));
            }
        }

    }

    private Request errorReport(Throwable cause)
    {
        return Request.errorReport(org/junit/runner/JUnitCommandLineParseResult, cause);
    }

    public Request createRequest(Computer computer)
    {
        if(parserErrors.isEmpty())
        {
            Request request = Request.classes(computer, (Class[])classes.toArray(new Class[classes.size()]));
            return applyFilterSpecs(request);
        } else
        {
            return errorReport(new InitializationError(parserErrors));
        }
    }

    private Request applyFilterSpecs(Request request)
    {
        try
        {
            for(Iterator i$ = filterSpecs.iterator(); i$.hasNext();)
            {
                String filterSpec = (String)i$.next();
                org.junit.runner.manipulation.Filter filter = FilterFactories.createFilterFromFilterSpec(request, filterSpec);
                request = request.filterWith(filter);
            }

            return request;
        }
        catch(FilterFactory.FilterNotCreatedException e)
        {
            return errorReport(e);
        }
    }

    private final List filterSpecs = new ArrayList();
    private final List classes = new ArrayList();
    private final List parserErrors = new ArrayList();
}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerFactory.java

package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOP_FallbackServiceProvider;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.SubstituteServiceProvider;
import org.slf4j.helpers.Util;
import org.slf4j.spi.SLF4JServiceProvider;

// Referenced classes of package org.slf4j:
//            ILoggerFactory, Logger

public final class LoggerFactory
{

    private static List findServiceProviders()
    {
        ServiceLoader serviceLoader = ServiceLoader.load(org/slf4j/spi/SLF4JServiceProvider);
        List providerList = new ArrayList();
        SLF4JServiceProvider provider;
        for(Iterator iterator = serviceLoader.iterator(); iterator.hasNext(); providerList.add(provider))
            provider = (SLF4JServiceProvider)iterator.next();

        return providerList;
    }

    private LoggerFactory()
    {
    }

    static void reset()
    {
        INITIALIZATION_STATE = 0;
    }

    private static final void performInitialization()
    {
        bind();
        if(INITIALIZATION_STATE == 3)
            versionSanityCheck();
    }

    private static final void bind()
    {
        try
        {
            List providersList = findServiceProviders();
            reportMultipleBindingAmbiguity(providersList);
            if(providersList != null && !providersList.isEmpty())
            {
                PROVIDER = (SLF4JServiceProvider)providersList.get(0);
                PROVIDER.initialize();
                INITIALIZATION_STATE = 3;
                reportActualBinding(providersList);
            } else
            {
                INITIALIZATION_STATE = 4;
                Util.report("No SLF4J providers were found.");
                Util.report("Defaulting to no-operation (NOP) logger implementation");
                Util.report("See https://www.slf4j.org/codes.html#noProviders for further details.");
                Set staticLoggerBinderPathSet = findPossibleStaticLoggerBinderPathSet();
                reportIgnoredStaticLoggerBinders(staticLoggerBinderPathSet);
            }
            postBindCleanUp();
        }
        catch(Exception e)
        {
            failedBinding(e);
            throw new IllegalStateException("Unexpected initialization failure", e);
        }
    }

    private static void reportIgnoredStaticLoggerBinders(Set staticLoggerBinderPathSet)
    {
        if(staticLoggerBinderPathSet.isEmpty())
            return;
        Util.report("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        URL path;
        for(Iterator iterator = staticLoggerBinderPathSet.iterator(); iterator.hasNext(); Util.report((new StringBuilder()).append("Ignoring binding found at [").append(path).append("]").toString()))
            path = (URL)iterator.next();

        Util.report("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    static Set findPossibleStaticLoggerBinderPathSet()
    {
        Set staticLoggerBinderPathSet = new LinkedHashSet();
        try
        {
            ClassLoader loggerFactoryClassLoader = org/slf4j/LoggerFactory.getClassLoader();
            Enumeration paths;
            if(loggerFactoryClassLoader == null)
                paths = ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class");
            else
                paths = loggerFactoryClassLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
            URL path;
            for(; paths.hasMoreElements(); staticLoggerBinderPathSet.add(path))
                path = (URL)paths.nextElement();

        }
        catch(IOException ioe)
        {
            Util.report("Error getting resources from path", ioe);
        }
        return staticLoggerBinderPathSet;
    }

    private static void postBindCleanUp()
    {
        fixSubstituteLoggers();
        replayEvents();
        SUBST_PROVIDER.getSubstituteLoggerFactory().clear();
    }

    private static void fixSubstituteLoggers()
    {
        synchronized(SUBST_PROVIDER)
        {
            SUBST_PROVIDER.getSubstituteLoggerFactory().postInitialization();
            SubstituteLogger substLogger;
            Logger logger;
            for(Iterator iterator = SUBST_PROVIDER.getSubstituteLoggerFactory().getLoggers().iterator(); iterator.hasNext(); substLogger.setDelegate(logger))
            {
                substLogger = (SubstituteLogger)iterator.next();
                logger = getLogger(substLogger.getName());
            }

        }
    }

    static void failedBinding(Throwable t)
    {
        INITIALIZATION_STATE = 2;
        Util.report("Failed to instantiate SLF4J LoggerFactory", t);
    }

    private static void replayEvents()
    {
        LinkedBlockingQueue queue = SUBST_PROVIDER.getSubstituteLoggerFactory().getEventQueue();
        int queueSize = queue.size();
        int count = 0;
        int maxDrain = 128;
        List eventList = new ArrayList(128);
        do
        {
            int numDrained = queue.drainTo(eventList, 128);
            if(numDrained != 0)
            {
                Iterator iterator = eventList.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    SubstituteLoggingEvent event = (SubstituteLoggingEvent)iterator.next();
                    replaySingleEvent(event);
                    if(count++ == 0)
                        emitReplayOrSubstituionWarning(event, queueSize);
                } while(true);
                eventList.clear();
            } else
            {
                return;
            }
        } while(true);
    }

    private static void emitReplayOrSubstituionWarning(SubstituteLoggingEvent event, int queueSize)
    {
        if(event.getLogger().isDelegateEventAware())
            emitReplayWarning(queueSize);
        else
        if(!event.getLogger().isDelegateNOP())
            emitSubstitutionWarning();
    }

    private static void replaySingleEvent(SubstituteLoggingEvent event)
    {
        if(event == null)
            return;
        SubstituteLogger substLogger = event.getLogger();
        String loggerName = substLogger.getName();
        if(substLogger.isDelegateNull())
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        if(!substLogger.isDelegateNOP())
            if(substLogger.isDelegateEventAware())
                substLogger.log(event);
            else
                Util.report(loggerName);
    }

    private static void emitSubstitutionWarning()
    {
        Util.report("The following set of substitute loggers may have been accessed");
        Util.report("during the initialization phase. Logging calls during this");
        Util.report("phase were not honored. However, subsequent logging calls to these");
        Util.report("loggers will work as normally expected.");
        Util.report("See also https://www.slf4j.org/codes.html#substituteLogger");
    }

    private static void emitReplayWarning(int eventCount)
    {
        Util.report((new StringBuilder()).append("A number (").append(eventCount).append(") of logging calls during the initialization phase have been intercepted and are").toString());
        Util.report("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Util.report("See also https://www.slf4j.org/codes.html#replay");
    }

    private static final void versionSanityCheck()
    {
        try
        {
            String requested = PROVIDER.getRequestedApiVersion();
            boolean match = false;
            String as[] = API_COMPATIBILITY_LIST;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String aAPI_COMPATIBILITY_LIST = as[j];
                if(requested.startsWith(aAPI_COMPATIBILITY_LIST))
                    match = true;
            }

            if(!match)
            {
                Util.report((new StringBuilder()).append("The requested version ").append(requested).append(" by your slf4j binding is not compatible with ").append(Arrays.asList(API_COMPATIBILITY_LIST).toString()).toString());
                Util.report("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        }
        catch(NoSuchFieldError nosuchfielderror) { }
        catch(Throwable e)
        {
            Util.report("Unexpected problem occured during version sanity check", e);
        }
    }

    private static boolean isAmbiguousProviderList(List providerList)
    {
        return providerList.size() > 1;
    }

    private static void reportMultipleBindingAmbiguity(List providerList)
    {
        if(isAmbiguousProviderList(providerList))
        {
            Util.report("Class path contains multiple SLF4J providers.");
            SLF4JServiceProvider provider;
            for(Iterator iterator = providerList.iterator(); iterator.hasNext(); Util.report((new StringBuilder()).append("Found provider [").append(provider).append("]").toString()))
                provider = (SLF4JServiceProvider)iterator.next();

            Util.report("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    private static void reportActualBinding(List providerList)
    {
        if(!providerList.isEmpty() && isAmbiguousProviderList(providerList))
            Util.report((new StringBuilder()).append("Actual provider is of type [").append(providerList.get(0)).append("]").toString());
    }

    public static Logger getLogger(String name)
    {
        ILoggerFactory iLoggerFactory = getILoggerFactory();
        return iLoggerFactory.getLogger(name);
    }

    public static Logger getLogger(Class clazz)
    {
        Logger logger = getLogger(clazz.getName());
        if(DETECT_LOGGER_NAME_MISMATCH)
        {
            Class autoComputedCallingClass = Util.getCallingClass();
            if(autoComputedCallingClass != null && nonMatchingClasses(clazz, autoComputedCallingClass))
            {
                Util.report(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", new Object[] {
                    logger.getName(), autoComputedCallingClass.getName()
                }));
                Util.report("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return logger;
    }

    private static boolean nonMatchingClasses(Class clazz, Class autoComputedCallingClass)
    {
        return !autoComputedCallingClass.isAssignableFrom(clazz);
    }

    public static ILoggerFactory getILoggerFactory()
    {
        return getProvider().getLoggerFactory();
    }

    static SLF4JServiceProvider getProvider()
    {
        if(INITIALIZATION_STATE == 0)
            synchronized(org/slf4j/LoggerFactory)
            {
                if(INITIALIZATION_STATE == 0)
                {
                    INITIALIZATION_STATE = 1;
                    performInitialization();
                }
            }
        switch(INITIALIZATION_STATE)
        {
        case 3: // '\003'
            return PROVIDER;

        case 4: // '\004'
            return NOP_FALLBACK_SERVICE_PROVIDER;

        case 2: // '\002'
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");

        case 1: // '\001'
            return SUBST_PROVIDER;
        }
        throw new IllegalStateException("Unreachable code");
    }

    static final String CODES_PREFIX = "https://www.slf4j.org/codes.html";
    static final String NO_PROVIDERS_URL = "https://www.slf4j.org/codes.html#noProviders";
    static final String IGNORED_BINDINGS_URL = "https://www.slf4j.org/codes.html#ignoredBindings";
    static final String NO_STATICLOGGERBINDER_URL = "https://www.slf4j.org/codes.html#StaticLoggerBinder";
    static final String MULTIPLE_BINDINGS_URL = "https://www.slf4j.org/codes.html#multiple_bindings";
    static final String NULL_LF_URL = "https://www.slf4j.org/codes.html#null_LF";
    static final String VERSION_MISMATCH = "https://www.slf4j.org/codes.html#version_mismatch";
    static final String SUBSTITUTE_LOGGER_URL = "https://www.slf4j.org/codes.html#substituteLogger";
    static final String LOGGER_NAME_MISMATCH_URL = "https://www.slf4j.org/codes.html#loggerNameMismatch";
    static final String REPLAY_URL = "https://www.slf4j.org/codes.html#replay";
    static final String UNSUCCESSFUL_INIT_URL = "https://www.slf4j.org/codes.html#unsuccessfulInit";
    static final String UNSUCCESSFUL_INIT_MSG = "org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit";
    static final int UNINITIALIZED = 0;
    static final int ONGOING_INITIALIZATION = 1;
    static final int FAILED_INITIALIZATION = 2;
    static final int SUCCESSFUL_INITIALIZATION = 3;
    static final int NOP_FALLBACK_INITIALIZATION = 4;
    static volatile int INITIALIZATION_STATE = 0;
    static final SubstituteServiceProvider SUBST_PROVIDER = new SubstituteServiceProvider();
    static final NOP_FallbackServiceProvider NOP_FALLBACK_SERVICE_PROVIDER = new NOP_FallbackServiceProvider();
    static final String DETECT_LOGGER_NAME_MISMATCH_PROPERTY = "slf4j.detectLoggerNameMismatch";
    static final String JAVA_VENDOR_PROPERTY = "java.vendor.url";
    static boolean DETECT_LOGGER_NAME_MISMATCH = Util.safeGetBooleanSystemProperty("slf4j.detectLoggerNameMismatch");
    static volatile SLF4JServiceProvider PROVIDER;
    private static final String API_COMPATIBILITY_LIST[] = {
        "2.0"
    };
    private static final String STATIC_LOGGER_BINDER_PATH = "org/slf4j/impl/StaticLoggerBinder.class";

}

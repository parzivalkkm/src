// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Logger.java

package com.sun.istack.logging;

import java.util.StringTokenizer;
import java.util.logging.Level;

public class Logger
{

    protected Logger(String systemLoggerName, String componentName)
    {
        componentClassName = (new StringBuilder()).append("[").append(componentName).append("] ").toString();
        logger = java.util.logging.Logger.getLogger(systemLoggerName);
    }

    public static Logger getLogger(Class componentClass)
    {
        return new Logger(getSystemLoggerName(componentClass), componentClass.getName());
    }

    public static Logger getLogger(String customLoggerName, Class componentClass)
    {
        return new Logger(customLoggerName, componentClass.getName());
    }

    static final String getSystemLoggerName(Class componentClass)
    {
        StringBuilder sb = new StringBuilder(componentClass.getPackage().getName());
        int lastIndexOfWsPackage = sb.lastIndexOf("com.sun.xml.ws.");
        if(lastIndexOfWsPackage > -1)
        {
            sb.replace(0, lastIndexOfWsPackage + "com.sun.xml.ws.".length(), "");
            StringTokenizer st = new StringTokenizer(sb.toString(), ".");
            sb = (new StringBuilder("com.sun.metro")).append(".");
            if(st.hasMoreTokens())
            {
                String token = st.nextToken();
                if("api".equals(token))
                    token = st.nextToken();
                sb.append(token);
            }
        }
        return sb.toString();
    }

    public void log(Level level, String message)
    {
        if(!logger.isLoggable(level))
        {
            return;
        } else
        {
            logger.logp(level, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void log(Level level, String message, Object param1)
    {
        if(!logger.isLoggable(level))
        {
            return;
        } else
        {
            logger.logp(level, componentClassName, getCallerMethodName(), message, param1);
            return;
        }
    }

    public void log(Level level, String message, Object params[])
    {
        if(!logger.isLoggable(level))
        {
            return;
        } else
        {
            logger.logp(level, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void log(Level level, String message, Throwable thrown)
    {
        if(!logger.isLoggable(level))
        {
            return;
        } else
        {
            logger.logp(level, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void finest(String message)
    {
        if(!logger.isLoggable(Level.FINEST))
        {
            return;
        } else
        {
            logger.logp(Level.FINEST, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void finest(String message, Object params[])
    {
        if(!logger.isLoggable(Level.FINEST))
        {
            return;
        } else
        {
            logger.logp(Level.FINEST, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void finest(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.FINEST))
        {
            return;
        } else
        {
            logger.logp(Level.FINEST, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void finer(String message)
    {
        if(!logger.isLoggable(Level.FINER))
        {
            return;
        } else
        {
            logger.logp(Level.FINER, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void finer(String message, Object params[])
    {
        if(!logger.isLoggable(Level.FINER))
        {
            return;
        } else
        {
            logger.logp(Level.FINER, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void finer(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.FINER))
        {
            return;
        } else
        {
            logger.logp(Level.FINER, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void fine(String message)
    {
        if(!logger.isLoggable(Level.FINE))
        {
            return;
        } else
        {
            logger.logp(Level.FINE, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void fine(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.FINE))
        {
            return;
        } else
        {
            logger.logp(Level.FINE, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void info(String message)
    {
        if(!logger.isLoggable(Level.INFO))
        {
            return;
        } else
        {
            logger.logp(Level.INFO, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void info(String message, Object params[])
    {
        if(!logger.isLoggable(Level.INFO))
        {
            return;
        } else
        {
            logger.logp(Level.INFO, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void info(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.INFO))
        {
            return;
        } else
        {
            logger.logp(Level.INFO, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void config(String message)
    {
        if(!logger.isLoggable(Level.CONFIG))
        {
            return;
        } else
        {
            logger.logp(Level.CONFIG, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void config(String message, Object params[])
    {
        if(!logger.isLoggable(Level.CONFIG))
        {
            return;
        } else
        {
            logger.logp(Level.CONFIG, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void config(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.CONFIG))
        {
            return;
        } else
        {
            logger.logp(Level.CONFIG, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void warning(String message)
    {
        if(!logger.isLoggable(Level.WARNING))
        {
            return;
        } else
        {
            logger.logp(Level.WARNING, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void warning(String message, Object params[])
    {
        if(!logger.isLoggable(Level.WARNING))
        {
            return;
        } else
        {
            logger.logp(Level.WARNING, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void warning(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.WARNING))
        {
            return;
        } else
        {
            logger.logp(Level.WARNING, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public void severe(String message)
    {
        if(!logger.isLoggable(Level.SEVERE))
        {
            return;
        } else
        {
            logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), message);
            return;
        }
    }

    public void severe(String message, Object params[])
    {
        if(!logger.isLoggable(Level.SEVERE))
        {
            return;
        } else
        {
            logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), message, params);
            return;
        }
    }

    public void severe(String message, Throwable thrown)
    {
        if(!logger.isLoggable(Level.SEVERE))
        {
            return;
        } else
        {
            logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), message, thrown);
            return;
        }
    }

    public boolean isMethodCallLoggable()
    {
        return logger.isLoggable(METHOD_CALL_LEVEL_VALUE);
    }

    public boolean isLoggable(Level level)
    {
        return logger.isLoggable(level);
    }

    public void setLevel(Level level)
    {
        logger.setLevel(level);
    }

    public void entering()
    {
        if(!logger.isLoggable(METHOD_CALL_LEVEL_VALUE))
        {
            return;
        } else
        {
            logger.entering(componentClassName, getCallerMethodName());
            return;
        }
    }

    public transient void entering(Object parameters[])
    {
        if(!logger.isLoggable(METHOD_CALL_LEVEL_VALUE))
        {
            return;
        } else
        {
            logger.entering(componentClassName, getCallerMethodName(), parameters);
            return;
        }
    }

    public void exiting()
    {
        if(!logger.isLoggable(METHOD_CALL_LEVEL_VALUE))
        {
            return;
        } else
        {
            logger.exiting(componentClassName, getCallerMethodName());
            return;
        }
    }

    public void exiting(Object result)
    {
        if(!logger.isLoggable(METHOD_CALL_LEVEL_VALUE))
        {
            return;
        } else
        {
            logger.exiting(componentClassName, getCallerMethodName(), result);
            return;
        }
    }

    public Throwable logSevereException(Throwable exception, Throwable cause)
    {
        if(logger.isLoggable(Level.SEVERE))
            if(cause == null)
            {
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage());
            } else
            {
                exception.initCause(cause);
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage(), cause);
            }
        return exception;
    }

    public Throwable logSevereException(Throwable exception, boolean logCause)
    {
        if(logger.isLoggable(Level.SEVERE))
            if(logCause && exception.getCause() != null)
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage(), exception.getCause());
            else
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage());
        return exception;
    }

    public Throwable logSevereException(Throwable exception)
    {
        if(logger.isLoggable(Level.SEVERE))
            if(exception.getCause() == null)
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage());
            else
                logger.logp(Level.SEVERE, componentClassName, getCallerMethodName(), exception.getMessage(), exception.getCause());
        return exception;
    }

    public Throwable logException(Throwable exception, Throwable cause, Level level)
    {
        if(logger.isLoggable(level))
            if(cause == null)
            {
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage());
            } else
            {
                exception.initCause(cause);
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage(), cause);
            }
        return exception;
    }

    public Throwable logException(Throwable exception, boolean logCause, Level level)
    {
        if(logger.isLoggable(level))
            if(logCause && exception.getCause() != null)
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage(), exception.getCause());
            else
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage());
        return exception;
    }

    public Throwable logException(Throwable exception, Level level)
    {
        if(logger.isLoggable(level))
            if(exception.getCause() == null)
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage());
            else
                logger.logp(level, componentClassName, getCallerMethodName(), exception.getMessage(), exception.getCause());
        return exception;
    }

    private static String getCallerMethodName()
    {
        return getStackMethodName(5);
    }

    private static String getStackMethodName(int methodIndexInStack)
    {
        StackTraceElement stack[] = Thread.currentThread().getStackTrace();
        String methodName;
        if(stack.length > methodIndexInStack + 1)
            methodName = stack[methodIndexInStack].getMethodName();
        else
            methodName = "UNKNOWN METHOD";
        return methodName;
    }

    private static final String WS_LOGGING_SUBSYSTEM_NAME_ROOT = "com.sun.metro";
    private static final String ROOT_WS_PACKAGE = "com.sun.xml.ws.";
    private static final Level METHOD_CALL_LEVEL_VALUE;
    private final String componentClassName;
    private final java.util.logging.Logger logger;

    static 
    {
        METHOD_CALL_LEVEL_VALUE = Level.FINEST;
    }
}

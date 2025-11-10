// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatusUtil.java

package ch.qos.logback.core.status;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Referenced classes of package ch.qos.logback.core.status:
//            StatusManager, Status, InfoStatus, WarnStatus, 
//            ErrorStatus

public class StatusUtil
{

    public StatusUtil(StatusManager sm)
    {
        this.sm = sm;
    }

    public StatusUtil(Context context)
    {
        sm = context.getStatusManager();
    }

    public static boolean contextHasStatusListener(Context context)
    {
        StatusManager sm = context.getStatusManager();
        if(sm == null)
            return false;
        List listeners = sm.getCopyOfStatusListenerList();
        return listeners != null && listeners.size() != 0;
    }

    public static List filterStatusListByTimeThreshold(List rawList, long threshold)
    {
        List filteredList = new ArrayList();
        Iterator iterator = rawList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Status s = (Status)iterator.next();
            if(s.getTimestamp() >= threshold)
                filteredList.add(s);
        } while(true);
        return filteredList;
    }

    public void addStatus(Status status)
    {
        if(sm != null)
            sm.add(status);
    }

    public void addInfo(Object caller, String msg)
    {
        addStatus(new InfoStatus(msg, caller));
    }

    public void addWarn(Object caller, String msg)
    {
        addStatus(new WarnStatus(msg, caller));
    }

    public void addError(Object caller, String msg, Throwable t)
    {
        addStatus(new ErrorStatus(msg, caller, t));
    }

    public boolean hasXMLParsingErrors(long threshold)
    {
        return containsMatch(threshold, 2, "XML_PARSING");
    }

    public boolean noXMLParsingErrorsOccurred(long threshold)
    {
        return !hasXMLParsingErrors(threshold);
    }

    public int getHighestLevel(long threshold)
    {
        List filteredList = filterStatusListByTimeThreshold(sm.getCopyOfStatusList(), threshold);
        int maxLevel = 0;
        Iterator iterator = filteredList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Status s = (Status)iterator.next();
            if(s.getLevel() > maxLevel)
                maxLevel = s.getLevel();
        } while(true);
        return maxLevel;
    }

    public boolean isErrorFree(long threshold)
    {
        return getHighestLevel(threshold) < 2;
    }

    public boolean isWarningOrErrorFree(long threshold)
    {
        return 1 > getHighestLevel(threshold);
    }

    public boolean containsMatch(long threshold, int level, String regex)
    {
        List filteredList = filterStatusListByTimeThreshold(sm.getCopyOfStatusList(), threshold);
        Pattern p = Pattern.compile(regex);
        for(Iterator iterator = filteredList.iterator(); iterator.hasNext();)
        {
            Status status = (Status)iterator.next();
            if(level == status.getLevel())
            {
                String msg = status.getMessage();
                Matcher matcher = p.matcher(msg);
                if(matcher.lookingAt())
                    return true;
            }
        }

        return false;
    }

    public boolean containsMatch(int level, String regex)
    {
        return containsMatch(0L, level, regex);
    }

    public boolean containsMatch(String regex)
    {
        Pattern p = Pattern.compile(regex);
        for(Iterator iterator = sm.getCopyOfStatusList().iterator(); iterator.hasNext();)
        {
            Status status = (Status)iterator.next();
            String msg = status.getMessage();
            Matcher matcher = p.matcher(msg);
            if(matcher.lookingAt())
                return true;
        }

        return false;
    }

    public int levelCount(int level, long threshold)
    {
        List filteredList = filterStatusListByTimeThreshold(sm.getCopyOfStatusList(), threshold);
        int count = 0;
        Iterator iterator = filteredList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Status status = (Status)iterator.next();
            if(status.getLevel() == level)
                count++;
        } while(true);
        return count;
    }

    public int matchCount(String regex)
    {
        int count = 0;
        Pattern p = Pattern.compile(regex);
        Iterator iterator = sm.getCopyOfStatusList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Status status = (Status)iterator.next();
            String msg = status.getMessage();
            Matcher matcher = p.matcher(msg);
            if(matcher.lookingAt())
                count++;
        } while(true);
        return count;
    }

    public boolean containsException(Class exceptionType)
    {
        return containsException(exceptionType, null);
    }

    public boolean containsException(Class exceptionType, String msgRegex)
    {
        for(Iterator iterator = sm.getCopyOfStatusList().iterator(); iterator.hasNext();)
        {
            Status status = (Status)iterator.next();
            Throwable t = status.getThrowable();
            while(t != null) 
            {
                if(t.getClass().getName().equals(exceptionType.getName()))
                {
                    if(msgRegex == null)
                        return true;
                    if(checkRegexMatch(t.getMessage(), msgRegex))
                        return true;
                }
                t = t.getCause();
            }
        }

        return false;
    }

    private boolean checkRegexMatch(String message, String msgRegex)
    {
        Pattern p = Pattern.compile(msgRegex);
        Matcher matcher = p.matcher(message);
        return matcher.lookingAt();
    }

    public long timeOfLastReset()
    {
        List statusList = sm.getCopyOfStatusList();
        if(statusList == null)
            return -1L;
        int len = statusList.size();
        for(int i = len - 1; i >= 0; i--)
        {
            Status s = (Status)statusList.get(i);
            if("Will reset and reconfigure context ".equals(s.getMessage()))
                return s.getTimestamp();
        }

        return -1L;
    }

    public static String diff(Status left, Status right)
    {
        StringBuilder sb = new StringBuilder();
        if(left.getLevel() != right.getLevel())
            sb.append(" left.level ").append(left.getLevel()).append(" != right.level ").append(right.getLevel());
        if(left.getTimestamp() != right.getTimestamp())
            sb.append(" left.timestamp ").append(left.getTimestamp()).append(" != right.timestamp ").append(right.getTimestamp());
        if(!Objects.equals(left.getMessage(), right.getMessage()))
            sb.append(" left.message ").append(left.getMessage()).append(" != right.message ").append(right.getMessage());
        return sb.toString();
    }

    StatusManager sm;
}

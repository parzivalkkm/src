// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MaxHistory.java

package org.junit.experimental.max;

import java.io.*;
import java.util.*;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

// Referenced classes of package org.junit.experimental.max:
//            CouldNotReadCoreException

public class MaxHistory
    implements Serializable
{
    private class TestComparator
        implements Comparator
    {

        public int compare(Description o1, Description o2)
        {
            if(isNewTest(o1))
                return -1;
            if(isNewTest(o2))
            {
                return 1;
            } else
            {
                int result = getFailure(o2).compareTo(getFailure(o1));
                return result == 0 ? getTestDuration(o1).compareTo(getTestDuration(o2)) : result;
            }
        }

        private Long getFailure(Description key)
        {
            Long result = getFailureTimestamp(key);
            if(result == null)
                return Long.valueOf(0L);
            else
                return result;
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Description)x0, (Description)x1);
        }

        final MaxHistory this$0;

        private TestComparator()
        {
            this$0 = MaxHistory.this;
            super();
        }

    }

    private final class RememberingListener extends RunListener
    {

        public void testStarted(Description description)
            throws Exception
        {
            starts.put(description, Long.valueOf(System.nanoTime()));
        }

        public void testFinished(Description description)
            throws Exception
        {
            long end = System.nanoTime();
            long start = ((Long)starts.get(description)).longValue();
            putTestDuration(description, end - start);
        }

        public void testFailure(Failure failure)
            throws Exception
        {
            putTestFailureTimestamp(failure.getDescription(), overallStart);
        }

        public void testRunFinished(Result result)
            throws Exception
        {
            save();
        }

        private long overallStart;
        private Map starts;
        final MaxHistory this$0;

        private RememberingListener()
        {
            this$0 = MaxHistory.this;
            super();
            overallStart = System.currentTimeMillis();
            starts = new HashMap();
        }

    }


    public static MaxHistory forFolder(File file)
    {
        if(file.exists())
        {
            try
            {
                return readHistory(file);
            }
            catch(CouldNotReadCoreException e)
            {
                e.printStackTrace();
            }
            file.delete();
        }
        return new MaxHistory(file);
    }

    private static MaxHistory readHistory(File storedResults)
        throws CouldNotReadCoreException
    {
        FileInputStream file = new FileInputStream(storedResults);
        ObjectInputStream stream = new ObjectInputStream(file);
        MaxHistory maxhistory = (MaxHistory)stream.readObject();
        stream.close();
        file.close();
        return maxhistory;
        Exception exception;
        exception;
        stream.close();
        throw exception;
        Exception exception1;
        exception1;
        file.close();
        throw exception1;
        Exception e;
        e;
        throw new CouldNotReadCoreException(e);
    }

    private MaxHistory(File storedResults)
    {
        fHistoryStore = storedResults;
    }

    private void save()
        throws IOException
    {
        ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(fHistoryStore));
        stream.writeObject(this);
        stream.close();
    }

    Long getFailureTimestamp(Description key)
    {
        return (Long)fFailureTimestamps.get(key.toString());
    }

    void putTestFailureTimestamp(Description key, long end)
    {
        fFailureTimestamps.put(key.toString(), Long.valueOf(end));
    }

    boolean isNewTest(Description key)
    {
        return !fDurations.containsKey(key.toString());
    }

    Long getTestDuration(Description key)
    {
        return (Long)fDurations.get(key.toString());
    }

    void putTestDuration(Description description, long duration)
    {
        fDurations.put(description.toString(), Long.valueOf(duration));
    }

    public RunListener listener()
    {
        return new RememberingListener();
    }

    public Comparator testComparator()
    {
        return new TestComparator();
    }

    private static final long serialVersionUID = 1L;
    private final Map fDurations = new HashMap();
    private final Map fFailureTimestamps = new HashMap();
    private final File fHistoryStore;

}

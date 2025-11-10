// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Result.java

package org.junit.runner;

import java.io.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

// Referenced classes of package org.junit.runner:
//            Description

public class Result
    implements Serializable
{
    private static class SerializedForm
        implements Serializable
    {

        public void serialize(ObjectOutputStream s)
            throws IOException
        {
            java.io.ObjectOutputStream.PutField fields = s.putFields();
            fields.put("fCount", fCount);
            fields.put("fIgnoreCount", fIgnoreCount);
            fields.put("fFailures", fFailures);
            fields.put("fRunTime", fRunTime);
            fields.put("fStartTime", fStartTime);
            s.writeFields();
        }

        public static SerializedForm deserialize(ObjectInputStream s)
            throws ClassNotFoundException, IOException
        {
            java.io.ObjectInputStream.GetField fields = s.readFields();
            return new SerializedForm(fields);
        }

        private static final long serialVersionUID = 1L;
        private final AtomicInteger fCount;
        private final AtomicInteger fIgnoreCount;
        private final List fFailures;
        private final long fRunTime;
        private final long fStartTime;






        public SerializedForm(Result result)
        {
            fCount = result.count;
            fIgnoreCount = result.ignoreCount;
            fFailures = Collections.synchronizedList(new ArrayList(result.failures));
            fRunTime = result.runTime.longValue();
            fStartTime = result.startTime.longValue();
        }

        private SerializedForm(java.io.ObjectInputStream.GetField fields)
            throws IOException
        {
            fCount = (AtomicInteger)fields.get("fCount", null);
            fIgnoreCount = (AtomicInteger)fields.get("fIgnoreCount", null);
            fFailures = (List)fields.get("fFailures", null);
            fRunTime = fields.get("fRunTime", 0L);
            fStartTime = fields.get("fStartTime", 0L);
        }
    }

    private class Listener extends RunListener
    {

        public void testRunStarted(Description description)
            throws Exception
        {
            startTime.set(System.currentTimeMillis());
        }

        public void testRunFinished(Result result)
            throws Exception
        {
            long endTime = System.currentTimeMillis();
            runTime.addAndGet(endTime - startTime.get());
        }

        public void testFinished(Description description)
            throws Exception
        {
            count.getAndIncrement();
        }

        public void testFailure(Failure failure)
            throws Exception
        {
            failures.add(failure);
        }

        public void testIgnored(Description description)
            throws Exception
        {
            ignoreCount.getAndIncrement();
        }

        public void testAssumptionFailure(Failure failure1)
        {
        }

        final Result this$0;

        private Listener()
        {
            this$0 = Result.this;
            super();
        }

    }


    public Result()
    {
        count = new AtomicInteger();
        ignoreCount = new AtomicInteger();
        failures = new CopyOnWriteArrayList();
        runTime = new AtomicLong();
        startTime = new AtomicLong();
    }

    private Result(SerializedForm serializedForm)
    {
        count = serializedForm.fCount;
        ignoreCount = serializedForm.fIgnoreCount;
        failures = new CopyOnWriteArrayList(serializedForm.fFailures);
        runTime = new AtomicLong(serializedForm.fRunTime);
        startTime = new AtomicLong(serializedForm.fStartTime);
    }

    public int getRunCount()
    {
        return count.get();
    }

    public int getFailureCount()
    {
        return failures.size();
    }

    public long getRunTime()
    {
        return runTime.get();
    }

    public List getFailures()
    {
        return failures;
    }

    public int getIgnoreCount()
    {
        return ignoreCount.get();
    }

    public boolean wasSuccessful()
    {
        return getFailureCount() == 0;
    }

    private void writeObject(ObjectOutputStream s)
        throws IOException
    {
        SerializedForm serializedForm = new SerializedForm(this);
        serializedForm.serialize(s);
    }

    private void readObject(ObjectInputStream s)
        throws ClassNotFoundException, IOException
    {
        serializedForm = SerializedForm.deserialize(s);
    }

    private Object readResolve()
    {
        return new Result(serializedForm);
    }

    public RunListener createListener()
    {
        return new Listener();
    }

    private static final long serialVersionUID = 1L;
    private static final ObjectStreamField serialPersistentFields[] = ObjectStreamClass.lookup(org/junit/runner/Result$SerializedForm).getFields();
    private final AtomicInteger count;
    private final AtomicInteger ignoreCount;
    private final CopyOnWriteArrayList failures;
    private final AtomicLong runTime;
    private final AtomicLong startTime;
    private SerializedForm serializedForm;






}

// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RunNotifier.java

package org.junit.runner.notification;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import org.junit.runner.Description;
import org.junit.runner.Result;

// Referenced classes of package org.junit.runner.notification:
//            SynchronizedRunListener, StoppedByUserException, Failure, RunListener

public class RunNotifier
{
    private abstract class SafeNotifier
    {

        void run()
        {
            int capacity = currentListeners.size();
            ArrayList safeListeners = new ArrayList(capacity);
            ArrayList failures = new ArrayList(capacity);
            for(Iterator i$ = currentListeners.iterator(); i$.hasNext();)
            {
                RunListener listener = (RunListener)i$.next();
                try
                {
                    notifyListener(listener);
                    safeListeners.add(listener);
                }
                catch(Exception e)
                {
                    failures.add(new Failure(Description.TEST_MECHANISM, e));
                }
            }

            fireTestFailures(safeListeners, failures);
        }

        protected abstract void notifyListener(RunListener runlistener)
            throws Exception;

        private final List currentListeners;
        final RunNotifier this$0;

        SafeNotifier()
        {
            this(listeners);
        }

        SafeNotifier(List currentListeners)
        {
            this$0 = RunNotifier.this;
            super();
            this.currentListeners = currentListeners;
        }
    }


    public RunNotifier()
    {
        pleaseStop = false;
    }

    public void addListener(RunListener listener)
    {
        if(listener == null)
        {
            throw new NullPointerException("Cannot add a null listener");
        } else
        {
            listeners.add(wrapIfNotThreadSafe(listener));
            return;
        }
    }

    public void removeListener(RunListener listener)
    {
        if(listener == null)
        {
            throw new NullPointerException("Cannot remove a null listener");
        } else
        {
            listeners.remove(wrapIfNotThreadSafe(listener));
            return;
        }
    }

    RunListener wrapIfNotThreadSafe(RunListener listener)
    {
        return ((RunListener) (listener.getClass().isAnnotationPresent(org/junit/runner/notification/RunListener$ThreadSafe) ? listener : new SynchronizedRunListener(listener, this)));
    }

    public void fireTestRunStarted(final Description description)
    {
        (new SafeNotifier() {

            protected void notifyListener(RunListener each)
                throws Exception
            {
                each.testRunStarted(description);
            }

            final Description val$description;
            final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                description = description1;
                super();
            }
        }
).run();
    }

    public void fireTestRunFinished(final Result result)
    {
        (new SafeNotifier() {

            protected void notifyListener(RunListener each)
                throws Exception
            {
                each.testRunFinished(result);
            }

            final Result val$result;
            final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                result = result1;
                super();
            }
        }
).run();
    }

    public void fireTestStarted(final Description description)
        throws StoppedByUserException
    {
        if(pleaseStop)
        {
            throw new StoppedByUserException();
        } else
        {
            (new SafeNotifier() {

                protected void notifyListener(RunListener each)
                    throws Exception
                {
                    each.testStarted(description);
                }

                final Description val$description;
                final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                description = description1;
                super();
            }
            }
).run();
            return;
        }
    }

    public void fireTestFailure(Failure failure)
    {
        fireTestFailures(listeners, Arrays.asList(new Failure[] {
            failure
        }));
    }

    private void fireTestFailures(final List listeners, List failures)
    {
        if(!failures.isEmpty())
            (new SafeNotifier(failures) {

                protected void notifyListener(RunListener listener)
                    throws Exception
                {
                    Failure each;
                    for(Iterator i$ = failures.iterator(); i$.hasNext(); listener.testFailure(each))
                        each = (Failure)i$.next();

                }

                final List val$failures;
                final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                failures = list;
                super(x0);
            }
            }
).run();
    }

    public void fireTestAssumptionFailed(final Failure failure)
    {
        (new SafeNotifier() {

            protected void notifyListener(RunListener each)
                throws Exception
            {
                each.testAssumptionFailure(failure);
            }

            final Failure val$failure;
            final RunNotifier this$0;

            
            {
                this$0 = RunNotifier.this;
                failure = failure1;
                super();
            }
        }
).run();
    }

    public void fireTestIgnored(final Description description)
    {
        (new SafeNotifier() {

            protected void notifyListener(RunListener each)
                throws Exception
            {
                each.testIgnored(description);
            }

            final Description val$description;
            final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                description = description1;
                super();
            }
        }
).run();
    }

    public void fireTestFinished(final Description description)
    {
        (new SafeNotifier() {

            protected void notifyListener(RunListener each)
                throws Exception
            {
                each.testFinished(description);
            }

            final Description val$description;
            final RunNotifier this$0;

            
                throws Exception
            {
                this$0 = RunNotifier.this;
                description = description1;
                super();
            }
        }
).run();
    }

    public void pleaseStop()
    {
        pleaseStop = true;
    }

    public void addFirstListener(RunListener listener)
    {
        if(listener == null)
        {
            throw new NullPointerException("Cannot add a null listener");
        } else
        {
            listeners.add(0, wrapIfNotThreadSafe(listener));
            return;
        }
    }

    private final List listeners = new CopyOnWriteArrayList();
    private volatile boolean pleaseStop;


}

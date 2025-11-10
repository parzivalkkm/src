// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filter.java

package org.junit.runner.manipulation;

import java.util.ArrayList;
import java.util.Iterator;
import org.junit.runner.Description;

// Referenced classes of package org.junit.runner.manipulation:
//            Filterable, NoTestsRemainException

public abstract class Filter
{

    public Filter()
    {
    }

    public static Filter matchMethodDescription(Description desiredDescription)
    {
        return new Filter(desiredDescription) {

            public boolean shouldRun(Description description)
            {
                if(description.isTest())
                    return desiredDescription.equals(description);
                for(Iterator i$ = description.getChildren().iterator(); i$.hasNext();)
                {
                    Description each = (Description)i$.next();
                    if(shouldRun(each))
                        return true;
                }

                return false;
            }

            public String describe()
            {
                return String.format("Method %s", new Object[] {
                    desiredDescription.getDisplayName()
                });
            }

            final Description val$desiredDescription;

            
            {
                desiredDescription = description;
                super();
            }
        }
;
    }

    public abstract boolean shouldRun(Description description);

    public abstract String describe();

    public void apply(Object child)
        throws NoTestsRemainException
    {
        if(!(child instanceof Filterable))
        {
            return;
        } else
        {
            Filterable filterable = (Filterable)child;
            filterable.filter(this);
            return;
        }
    }

    public Filter intersect(final Filter second)
    {
        if(second == this || second == ALL)
        {
            return this;
        } else
        {
            final Filter first = this;
            return new Filter() {

                public boolean shouldRun(Description description)
                {
                    return first.shouldRun(description) && second.shouldRun(description);
                }

                public String describe()
                {
                    return (new StringBuilder()).append(first.describe()).append(" and ").append(second.describe()).toString();
                }

                final Filter val$first;
                final Filter val$second;
                final Filter this$0;

            
            {
                this$0 = Filter.this;
                first = filter1;
                second = filter2;
                super();
            }
            }
;
        }
    }

    public static final Filter ALL = new Filter() {

        public boolean shouldRun(Description description)
        {
            return true;
        }

        public String describe()
        {
            return "all tests";
        }

        public void apply(Object obj)
            throws NoTestsRemainException
        {
        }

        public Filter intersect(Filter second)
        {
            return second;
        }

    }
;

}

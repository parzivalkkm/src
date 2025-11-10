// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Predicate.java

package soot.jimple.spark.ondemand.genericutil;


public abstract class Predicate
{

    public Predicate()
    {
    }

    public static Predicate truePred()
    {
        return TRUE;
    }

    public static Predicate falsePred()
    {
        return FALSE;
    }

    public abstract boolean test(Object obj);

    public Predicate not()
    {
        final Predicate originalPredicate = this;
        return new Predicate() {

            public boolean test(Object obj_)
            {
                return !originalPredicate.test(obj_);
            }

            final Predicate val$originalPredicate;
            final Predicate this$0;

            
            {
                this.this$0 = Predicate.this;
                originalPredicate = predicate;
                super();
            }
        }
;
    }

    public Predicate and(final Predicate conjunct_)
    {
        final Predicate originalPredicate = this;
        return new Predicate() {

            public boolean test(Object obj_)
            {
                return originalPredicate.test(obj_) && conjunct_.test(obj_);
            }

            final Predicate val$originalPredicate;
            final Predicate val$conjunct_;
            final Predicate this$0;

            
            {
                this.this$0 = Predicate.this;
                originalPredicate = predicate;
                conjunct_ = predicate1;
                super();
            }
        }
;
    }

    public Predicate or(final Predicate disjunct_)
    {
        final Predicate originalPredicate = this;
        return new Predicate() {

            public boolean test(Object obj_)
            {
                return originalPredicate.test(obj_) || disjunct_.test(obj_);
            }

            final Predicate val$originalPredicate;
            final Predicate val$disjunct_;
            final Predicate this$0;

            
            {
                this.this$0 = Predicate.this;
                originalPredicate = predicate;
                disjunct_ = predicate1;
                super();
            }
        }
;
    }

    public static final Predicate FALSE;
    public static final Predicate TRUE;

    static 
    {
        FALSE = new Predicate() {

            public boolean test(Object obj_)
            {
                return false;
            }

        }
;
        TRUE = FALSE.not();
    }
}

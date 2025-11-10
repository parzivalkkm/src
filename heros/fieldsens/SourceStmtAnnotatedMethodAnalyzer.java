// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceStmtAnnotatedMethodAnalyzer.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import heros.utilities.DefaultValueMap;

// Referenced classes of package heros.fieldsens:
//            PerAccessPathMethodAnalyzer, MethodAnalyzer, CallEdge, Context, 
//            Debugger

public class SourceStmtAnnotatedMethodAnalyzer
    implements MethodAnalyzer
{
    private static class Key
    {

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (fact != null ? fact.hashCode() : 0);
            result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            Key other = (Key)obj;
            if(fact == null)
            {
                if(other.fact != null)
                    return false;
            } else
            if(!fact.equals(other.fact))
                return false;
            if(stmt == null)
            {
                if(other.stmt != null)
                    return false;
            } else
            if(!stmt.equals(other.stmt))
                return false;
            return true;
        }

        private Object fact;
        private Object stmt;


        private Key(Object fact, Object stmt)
        {
            this.fact = fact;
            this.stmt = stmt;
        }

    }

    public static interface Synchronizer
    {

        public abstract void synchronizeOnStmt(Object obj, Runnable runnable);
    }


    public SourceStmtAnnotatedMethodAnalyzer(Object method, Context context, Synchronizer synchronizer, Debugger debugger)
    {
        perSourceAnalyzer = new DefaultValueMap() {

            protected PerAccessPathMethodAnalyzer createItem(Key key)
            {
                return new PerAccessPathMethodAnalyzer(method, key.fact, context, debugger);
            }

            protected volatile Object createItem(Object obj)
            {
                return createItem((Key)obj);
            }

            final SourceStmtAnnotatedMethodAnalyzer this$0;

            
            {
                this.this$0 = SourceStmtAnnotatedMethodAnalyzer.this;
                super();
            }
        }
;
        this.method = method;
        this.context = context;
        this.synchronizer = synchronizer;
        this.debugger = debugger;
    }

    public void addIncomingEdge(CallEdge incEdge)
    {
        WrappedFact calleeSourceFact = incEdge.getCalleeSourceFact();
        Key key = new Key(calleeSourceFact.getFact(), null);
        PerAccessPathMethodAnalyzer analyzer = (PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(key);
        analyzer.addIncomingEdge(incEdge);
    }

    public void addInitialSeed(Object startPoint, Object val)
    {
        Key key = new Key(val, startPoint);
        ((PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(key)).addInitialSeed(startPoint);
    }

    public void addUnbalancedReturnFlow(final WrappedFactAtStatement target, final Object callSite)
    {
        synchronizer.synchronizeOnStmt(callSite, new Runnable() {

            public void run()
            {
                Key key = new Key(context.zeroValue, callSite);
                ((PerAccessPathMethodAnalyzer)perSourceAnalyzer.getOrCreate(key)).scheduleUnbalancedReturnEdgeTo(target);
            }

            final Object val$callSite;
            final WrappedFactAtStatement val$target;
            final SourceStmtAnnotatedMethodAnalyzer this$0;

            
            {
                this.this$0 = SourceStmtAnnotatedMethodAnalyzer.this;
                callSite = obj;
                target = wrappedfactatstatement;
                super();
            }
        }
);
    }

    private Object method;
    private DefaultValueMap perSourceAnalyzer;
    private Context context;
    private Synchronizer synchronizer;
    private Debugger debugger;




}

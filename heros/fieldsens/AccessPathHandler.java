// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathHandler.java

package heros.fieldsens;

import heros.fieldsens.structs.WrappedFact;

// Referenced classes of package heros.fieldsens:
//            AccessPath, ZeroCallEdgeResolver, FlowFunction, Resolver, 
//            Debugger, ZeroHandler

public class AccessPathHandler
{
    public static interface ResultBuilder
    {

        public abstract FlowFunction.ConstrainedFact generate(Object obj);
    }


    public AccessPathHandler(AccessPath accessPath, Resolver resolver, Debugger debugger)
    {
        this.accessPath = accessPath;
        this.resolver = resolver;
        this.debugger = debugger;
    }

    public boolean canRead(Object field)
    {
        return accessPath.canRead(field);
    }

    public boolean mayCanRead(Object field)
    {
        return accessPath.canRead(field) || accessPath.hasEmptyAccessPath() && !accessPath.isAccessInExclusions(field);
    }

    public boolean mayBeEmpty()
    {
        return accessPath.hasEmptyAccessPath();
    }

    public FlowFunction.ConstrainedFact generate(Object fact)
    {
        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, accessPath, resolver));
    }

    public FlowFunction.ConstrainedFact generateWithEmptyAccessPath(Object fact, ZeroHandler zeroHandler)
    {
        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, new AccessPath(), new ZeroCallEdgeResolver(resolver.analyzer, zeroHandler, debugger)));
    }

    public ResultBuilder prepend(final Object field)
    {
        return new ResultBuilder() {

            public FlowFunction.ConstrainedFact generate(Object fact)
            {
                return new FlowFunction.ConstrainedFact(new WrappedFact(fact, accessPath.prepend(field), resolver));
            }

            final Object val$field;
            final AccessPathHandler this$0;

            
            {
                this.this$0 = AccessPathHandler.this;
                field = obj;
                super();
            }
        }
;
    }

    public ResultBuilder read(final Object field)
    {
        if(mayCanRead(field))
            return new ResultBuilder() {

                public FlowFunction.ConstrainedFact generate(Object fact)
                {
                    if(canRead(field))
                        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, accessPath.removeFirst(), resolver));
                    else
                        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, new AccessPath(), resolver), new FlowFunction.ReadFieldConstraint(field));
                }

                final Object val$field;
                final AccessPathHandler this$0;

            
            {
                this.this$0 = AccessPathHandler.this;
                field = obj;
                super();
            }
            }
;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Cannot read field ").append(field).toString());
    }

    public ResultBuilder overwrite(final Object field)
    {
        if(mayBeEmpty())
            return new ResultBuilder() {

                public FlowFunction.ConstrainedFact generate(Object fact)
                {
                    if(accessPath.isAccessInExclusions(field))
                        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, accessPath, resolver));
                    else
                        return new FlowFunction.ConstrainedFact(new WrappedFact(fact, accessPath.appendExcludedFieldReference(new Object[] {
                            field
                        }), resolver), new FlowFunction.WriteFieldConstraint(field));
                }

                final Object val$field;
                final AccessPathHandler this$0;

            
            {
                this.this$0 = AccessPathHandler.this;
                field = obj;
                super();
            }
            }
;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Cannot write field ").append(field).toString());
    }

    private AccessPath accessPath;
    private Resolver resolver;
    private Debugger debugger;


}

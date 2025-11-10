// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DB.java

package fj.control.db;

import fj.F;
import fj.Function;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.Callable;

public abstract class DB
{

    public DB()
    {
    }

    public abstract Object run(Connection connection)
        throws SQLException;

    public static DB db(F f)
    {
        return new DB(f) {

            public Object run(Connection c)
            {
                return f.f(c);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public final F asFunction()
    {
        return new F() {

            public Callable f(final Connection c)
            {
                return new Callable() {

                    public Object call()
                        throws Exception
                    {
                        return run(c);
                    }

                    final Connection val$c;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        c = connection;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Connection)obj);
            }

            final DB this$0;

            
            {
                this.this$0 = DB.this;
                super();
            }
        }
;
    }

    public final DB map(final F f)
    {
        return new DB() {

            public Object run(Connection c)
                throws SQLException
            {
                return f.f(DB.this.run(c));
            }

            final F val$f;
            final DB this$0;

            
            {
                this.this$0 = DB.this;
                f = f1;
                super();
            }
        }
;
    }

    public static F liftM(F f)
    {
        return new F(f) {

            public DB f(DB a)
            {
                return a.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((DB)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static DB unit(Object a)
    {
        return new DB(a) {

            public Object run(Connection c)
            {
                return a;
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
;
    }

    public final DB bind(final F f)
    {
        return new DB() {

            public Object run(Connection c)
                throws SQLException
            {
                return ((DB)f.f(DB.this.run(c))).run(c);
            }

            final F val$f;
            final DB this$0;

            
            {
                this.this$0 = DB.this;
                f = f1;
                super();
            }
        }
;
    }

    public static DB join(DB a)
    {
        return a.bind(Function.identity());
    }
}

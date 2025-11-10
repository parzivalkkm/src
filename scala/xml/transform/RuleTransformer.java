// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuleTransformer.scala

package scala.xml.transform;

import scala.Serializable;
import scala.collection.Seq;
import scala.runtime.AbstractFunction2;
import scala.xml.Node;

// Referenced classes of package scala.xml.transform:
//            BasicTransformer, RewriteRule

public class RuleTransformer extends BasicTransformer
{

    public Seq transform(Node n)
    {
        return (Seq)rules.foldLeft(super.transform(n), new Serializable() {

            public final Seq apply(Seq res, RewriteRule rule)
            {
                return rule.transform(res);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((Seq)v1, (RewriteRule)v2);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public RuleTransformer(Seq rules)
    {
        this.rules = rules;
        super();
    }

    private final Seq rules;
}

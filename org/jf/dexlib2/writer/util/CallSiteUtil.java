// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallSiteUtil.java

package org.jf.dexlib2.writer.util;

import com.google.common.collect.Lists;
import java.util.List;
import org.jf.dexlib2.base.value.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.immutable.value.ImmutableStringEncodedValue;

public class CallSiteUtil
{

    public CallSiteUtil()
    {
    }

    public static ArrayEncodedValue getEncodedCallSite(final CallSiteReference callSiteReference)
    {
        return new BaseArrayEncodedValue() {

            public List getValue()
            {
                List encodedCallSite = Lists.newArrayList();
                encodedCallSite.add(new BaseMethodHandleEncodedValue() {

                    public MethodHandleReference getValue()
                    {
                        return callSiteReference.getMethodHandle();
                    }

                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
                }
);
                encodedCallSite.add(new ImmutableStringEncodedValue(callSiteReference.getMethodName()));
                encodedCallSite.add(new BaseMethodTypeEncodedValue() {

                    public MethodProtoReference getValue()
                    {
                        return callSiteReference.getMethodProto();
                    }

                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                    }
                }
);
                encodedCallSite.addAll(callSiteReference.getExtraArguments());
                return encodedCallSite;
            }

            final CallSiteReference val$callSiteReference;

            
            {
                callSiteReference = callsitereference;
                super();
            }
        }
;
    }
}

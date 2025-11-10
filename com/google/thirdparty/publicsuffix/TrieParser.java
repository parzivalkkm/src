// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieParser.java

package com.google.thirdparty.publicsuffix;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.List;

// Referenced classes of package com.google.thirdparty.publicsuffix:
//            PublicSuffixType

final class TrieParser
{

    TrieParser()
    {
    }

    static ImmutableMap parseTrie(CharSequence encoded)
    {
        com.google.common.collect.ImmutableMap.Builder builder = ImmutableMap.builder();
        int encodedLen = encoded.length();
        for(int idx = 0; idx < encodedLen; idx += doParseTrieToBuilder(Lists.newLinkedList(), encoded, idx, builder));
        return builder.build();
    }

    private static int doParseTrieToBuilder(List stack, CharSequence encoded, int start, com.google.common.collect.ImmutableMap.Builder builder)
    {
        int encodedLen = encoded.length();
        int idx = start;
        char c = '\0';
        do
        {
            if(idx >= encodedLen)
                break;
            c = encoded.charAt(idx);
            if(c == '&' || c == '?' || c == '!' || c == ':' || c == ',')
                break;
            idx++;
        } while(true);
        stack.add(0, reverse(encoded.subSequence(start, idx)));
        if(c == '!' || c == '?' || c == ':' || c == ',')
        {
            String domain = PREFIX_JOINER.join(stack);
            if(domain.length() > 0)
                builder.put(domain, PublicSuffixType.fromCode(c));
        }
        idx++;
        if(c != '?' && c != ',')
            do
            {
                if(idx >= encodedLen)
                    break;
                idx += doParseTrieToBuilder(stack, encoded, idx, builder);
                if(encoded.charAt(idx) != '?' && encoded.charAt(idx) != ',')
                    continue;
                idx++;
                break;
            } while(true);
        stack.remove(0);
        return idx - start;
    }

    private static CharSequence reverse(CharSequence s)
    {
        return (new StringBuilder(s)).reverse();
    }

    private static final Joiner PREFIX_JOINER = Joiner.on("");

}

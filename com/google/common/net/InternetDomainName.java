// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InternetDomainName.java

package com.google.common.net;

import com.google.common.base.*;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.thirdparty.publicsuffix.PublicSuffixPatterns;
import com.google.thirdparty.publicsuffix.PublicSuffixType;
import java.util.List;

public final class InternetDomainName
{

    InternetDomainName(String name)
    {
        name = Ascii.toLowerCase(DOTS_MATCHER.replaceFrom(name, '.'));
        if(name.endsWith("."))
            name = name.substring(0, name.length() - 1);
        Preconditions.checkArgument(name.length() <= 253, "Domain name too long: '%s':", name);
        this.name = name;
        parts = ImmutableList.copyOf(DOT_SPLITTER.split(name));
        Preconditions.checkArgument(parts.size() <= 127, "Domain has too many parts: '%s'", name);
        Preconditions.checkArgument(validateSyntax(parts), "Not a valid domain name: '%s'", name);
        registrySuffixIndex = findSuffixOfType(Optional.of(PublicSuffixType.REGISTRY));
    }

    private int findSuffixOfType(Optional desiredType)
    {
        int partsSize = parts.size();
        for(int i = 0; i < partsSize; i++)
        {
            String ancestorName = DOT_JOINER.join(parts.subList(i, partsSize));
            if(matchesType(desiredType, Optional.fromNullable(PublicSuffixPatterns.EXACT.get(ancestorName))))
                return i;
            if(PublicSuffixPatterns.EXCLUDED.containsKey(ancestorName))
                return i + 1;
            if(matchesWildcardSuffixType(desiredType, ancestorName))
                return i;
        }

        return -1;
    }

    public static InternetDomainName from(String domain)
    {
        return new InternetDomainName((String)Preconditions.checkNotNull(domain));
    }

    private static boolean validateSyntax(List parts)
    {
        int lastIndex = parts.size() - 1;
        if(!validatePart((String)parts.get(lastIndex), true))
            return false;
        for(int i = 0; i < lastIndex; i++)
        {
            String part = (String)parts.get(i);
            if(!validatePart(part, false))
                return false;
        }

        return true;
    }

    private static boolean validatePart(String part, boolean isFinalPart)
    {
        if(part.length() < 1 || part.length() > 63)
            return false;
        String asciiChars = CharMatcher.ascii().retainFrom(part);
        if(!PART_CHAR_MATCHER.matchesAllOf(asciiChars))
            return false;
        if(DASH_MATCHER.matches(part.charAt(0)) || DASH_MATCHER.matches(part.charAt(part.length() - 1)))
            return false;
        return !isFinalPart || !CharMatcher.digit().matches(part.charAt(0));
    }

    public ImmutableList parts()
    {
        return parts;
    }

    public boolean isPublicSuffix()
    {
        return publicSuffixIndex == 0;
    }

    public boolean hasPublicSuffix()
    {
        return publicSuffixIndex != -1;
    }

    public InternetDomainName publicSuffix()
    {
        return hasPublicSuffix() ? ancestor(publicSuffixIndex) : null;
    }

    public boolean isUnderPublicSuffix()
    {
        return publicSuffixIndex > 0;
    }

    public boolean isTopPrivateDomain()
    {
        return publicSuffixIndex == 1;
    }

    public InternetDomainName topPrivateDomain()
    {
        if(isTopPrivateDomain())
        {
            return this;
        } else
        {
            Preconditions.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", name);
            return ancestor(publicSuffixIndex - 1);
        }
    }

    public boolean isRegistrySuffix()
    {
        return registrySuffixIndex == 0;
    }

    public boolean hasRegistrySuffix()
    {
        return registrySuffixIndex != -1;
    }

    public InternetDomainName registrySuffix()
    {
        return hasRegistrySuffix() ? ancestor(registrySuffixIndex) : null;
    }

    public boolean isUnderRegistrySuffix()
    {
        return registrySuffixIndex > 0;
    }

    public boolean isTopDomainUnderRegistrySuffix()
    {
        return registrySuffixIndex == 1;
    }

    public InternetDomainName topDomainUnderRegistrySuffix()
    {
        if(isTopDomainUnderRegistrySuffix())
        {
            return this;
        } else
        {
            Preconditions.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", name);
            return ancestor(registrySuffixIndex - 1);
        }
    }

    public boolean hasParent()
    {
        return parts.size() > 1;
    }

    public InternetDomainName parent()
    {
        Preconditions.checkState(hasParent(), "Domain '%s' has no parent", name);
        return ancestor(1);
    }

    private InternetDomainName ancestor(int levels)
    {
        return from(DOT_JOINER.join(parts.subList(levels, parts.size())));
    }

    public InternetDomainName child(String leftParts)
    {
        return from((new StringBuilder()).append((String)Preconditions.checkNotNull(leftParts)).append(".").append(name).toString());
    }

    public static boolean isValid(String name)
    {
        try
        {
            from(name);
            return true;
        }
        catch(IllegalArgumentException e)
        {
            return false;
        }
    }

    private static boolean matchesWildcardSuffixType(Optional desiredType, String domain)
    {
        List pieces = DOT_SPLITTER.limit(2).splitToList(domain);
        return pieces.size() == 2 && matchesType(desiredType, Optional.fromNullable(PublicSuffixPatterns.UNDER.get(pieces.get(1))));
    }

    private static boolean matchesType(Optional desiredType, Optional actualType)
    {
        return desiredType.isPresent() ? desiredType.equals(actualType) : actualType.isPresent();
    }

    public String toString()
    {
        return name;
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof InternetDomainName)
        {
            InternetDomainName that = (InternetDomainName)object;
            return name.equals(that.name);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    private static final CharMatcher DOTS_MATCHER = CharMatcher.anyOf(".\u3002\uFF0E\uFF61");
    private static final Splitter DOT_SPLITTER = Splitter.on('.');
    private static final Joiner DOT_JOINER = Joiner.on('.');
    private static final int NO_SUFFIX_FOUND = -1;
    private static final int MAX_PARTS = 127;
    private static final int MAX_LENGTH = 253;
    private static final int MAX_DOMAIN_PART_LENGTH = 63;
    private final String name;
    private final ImmutableList parts;
    private final int publicSuffixIndex = findSuffixOfType(Optional.absent());
    private final int registrySuffixIndex;
    private static final CharMatcher DASH_MATCHER;
    private static final CharMatcher PART_CHAR_MATCHER;

    static 
    {
        DASH_MATCHER = CharMatcher.anyOf("-_");
        PART_CHAR_MATCHER = CharMatcher.javaLetterOrDigit().or(DASH_MATCHER);
    }
}

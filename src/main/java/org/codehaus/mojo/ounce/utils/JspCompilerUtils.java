package org.codehaus.mojo.ounce.utils;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

import org.codehaus.plexus.util.StringUtils;

public class JspCompilerUtils
{
    private static final String JSP_COMPILER_MAPPING_BUNDLE = "jsp-compiler-mappings";

    private static ResourceBundle getBundle( Locale locale )
    {
        return ResourceBundle.getBundle( JSP_COMPILER_MAPPING_BUNDLE, locale,
            JspCompilerUtils.class.getClassLoader() );
    }

    public static String resolveJspCompilerName( String jspCompilerInfoName, String jspCompilerType )
    {
        if ( StringUtils.isNotEmpty( jspCompilerInfoName ) )
        {
            return jspCompilerInfoName;
        }

        if ( StringUtils.isNotEmpty( jspCompilerType ) )
        {
            try
            {
                ResourceBundle mappings = getBundle( Locale.ROOT );
                for ( String compilerName : mappings.keySet() )
                {
                    String compilerType = mappings.getString( compilerName );
                    if ( StringUtils.isNotEmpty( compilerType ) && compilerType.trim().equals( jspCompilerType.trim() ) )
                    {
                        return compilerName.trim();
                    }
                }
            }
            catch ( MissingResourceException e )
            {
                return jspCompilerInfoName;
            }
        }

        return jspCompilerInfoName;
    }

    public static String resolveJspCompilerType( String jspCompilerInfoName, String jspCompilerType )
    {
        if ( StringUtils.isNotEmpty( jspCompilerInfoName ) )
        {
            try
            {
                String compilerType = getBundle( Locale.ROOT ).getString( jspCompilerInfoName );
                if ( StringUtils.isNotEmpty( compilerType ) )
                {
                    return compilerType.trim();
                }
            }
            catch ( MissingResourceException e )
            {
                return jspCompilerType;
            }
        }

        return jspCompilerType;
    }
}
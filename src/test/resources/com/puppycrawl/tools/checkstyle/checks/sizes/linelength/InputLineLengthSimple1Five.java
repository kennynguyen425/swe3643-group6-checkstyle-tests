/*
LineLength
fileExtensions = (default)""
ignorePattern = ^.*is OK.*regexp.*$
max = (default)80
tabWidth = 4
message.maxLineLen = {0},{1}


*/

package com.puppycrawl.tools.checkstyle.checks.sizes.linelength;

/**
 * Contains simple mistakes:
 * - Long lines
 * - Tabs
 * - Format of variables and parameters
 * - Order of modifiers
 * @author Oliver Burn
 **/
final class InputLineLengthSimple1Five
{
    // Contains a tab ->	<-

    //  	    	    	    	    	    	        // violation, '80,81'
    //  	    	    	    	// no violation, 66 characters

    // Tests in order:
    // testTabLineExceedsMaxLength_customWidth
    // testTabLineWithinMaxLength_customWidth
}

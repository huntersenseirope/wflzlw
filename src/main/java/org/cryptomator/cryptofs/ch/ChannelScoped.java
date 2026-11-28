// free signals: https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs.ch;

import jakarta.inject.Scope;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Scope
@Documented
@Retention(RUNTIME)
@interface ChannelScoped {
}

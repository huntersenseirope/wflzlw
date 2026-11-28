// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;

import jakarta.inject.Qualifier;

@Qualifier
@Documented
@Retention(RUNTIME)
@interface PathToVault {
}

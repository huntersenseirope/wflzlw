// free signals: https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs.common;

@FunctionalInterface
public interface SupplierThrowingException<T, E extends Exception> {

	T get() throws E;

}
// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs.common;

@FunctionalInterface
public interface RunnableThrowingException<E extends Exception> {

	void run() throws E;

}

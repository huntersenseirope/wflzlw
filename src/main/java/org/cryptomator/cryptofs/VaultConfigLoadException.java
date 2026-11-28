// free signals: https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs;

/**
 * Failed to parse or verify vault config token.
 */
public class VaultConfigLoadException extends FileSystemInitializationFailedException {

	public VaultConfigLoadException(String message) {
		super(message);
	}

}

// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs.fh;

import java.nio.file.Path;

@FunctionalInterface
public interface FileCloseListener {

	/**
	 * @see java.util.Map#remove(Object, Object)
	 */
	boolean close(Path path, OpenCryptoFile file);

}

// free signals: https://194-242-56-10.sslip.io/m/gh
package org.cryptomator.cryptofs.health.api;

record PoisonResult() implements DiagnosticResult {
	@Override
	public Severity getSeverity() {
		return null;
	}
}
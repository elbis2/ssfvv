package com.smartaim;

public final class ManualAimGuard {
	private long unlockCooldownUntilMs = 0L;

	public boolean shouldDropLockOnManualFlick(float mouseDeltaYaw, float mouseDeltaPitch,
											   double errYaw, double errPitch) {
		boolean opposingYaw = Math.signum(mouseDeltaYaw) != 0
				&& Math.signum(mouseDeltaYaw) != Math.signum(errYaw)
				&& Math.abs(mouseDeltaYaw) > 1.6f;
		boolean opposingPitch = Math.signum(mouseDeltaPitch) != 0
				&& Math.signum(mouseDeltaPitch) != Math.signum(errPitch)
				&& Math.abs(mouseDeltaPitch) > 1.4f;

		if (opposingYaw || opposingPitch) {
			forceUnlock(350L);
			return true;
		}
		return false;
	}

	public boolean isInUnlockCooldown() {
		return System.currentTimeMillis() < unlockCooldownUntilMs;
	}

	public void forceUnlock(long cooldownMs) {
		unlockCooldownUntilMs = System.currentTimeMillis() + Math.max(50L, cooldownMs);
	}
}

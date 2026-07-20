// Mobile biometric login service.
// Related: KAN-65 — iOS 18.5+ Face ID fails after device passcode change.

import { Keychain } from 'react-native-keychain'

export async function saveAuthToken(token: string) {
  await Keychain.setGenericPassword('ethix', token, {
    accessControl: Keychain.ACCESS_CONTROL.BIOMETRY_CURRENT_SET, // BUG (KAN-65)
    accessible: Keychain.ACCESSIBLE.WHEN_UNLOCKED_THIS_DEVICE_ONLY,
  })
}

export async function readAuthToken(): Promise<string | null> {
  const creds = await Keychain.getGenericPassword()
  return creds ? creds.password : null
}

// touch for KAN-65

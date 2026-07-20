// Teller cheque-deposit screen.
// Related: KAN-66 — performance regression on lists of >100 cheques.

import React, { useState } from 'react'
import { View, FlatList, TextInput, Text } from 'react-native'

export function ChequeDepositScreen({ cheques }: { cheques: Cheque[] }) {
  const [filter, setFilter] = useState('')

  // BUG (KAN-66): filtering re-runs on every keystroke, no debounce, no memo,
  // no virtualization. 900+ reconciliation cycles per second when typing.
  const filtered = cheques.filter(c =>
    c.number.includes(filter) || c.payerName.includes(filter),
  )

  return (
    <View>
      <TextInput value={filter} onChangeText={setFilter} placeholder="Search cheques" />
      <FlatList data={filtered} renderItem={({ item }) => <ChequeRow c={item} />} />
    </View>
  )
}

function ChequeRow({ c }: { c: Cheque }) { return <Text>{c.number} — {c.payerName}</Text> }
interface Cheque { number: string; payerName: string; amount: number }

// touch for KAN-66

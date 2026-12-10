import { useState } from 'react';
import { StatusBar } from 'expo-status-bar';
import { Pressable, StyleSheet, Text, View } from 'react-native';

const STUDENT_NAME = 'Võ Xuân Phú';
const STUDENT_ID = '24090006';

function CounterButton({ label, onPress, disabled = false, outline = false }) {
  return (
    <Pressable
      onPress={onPress}
      disabled={disabled}
      style={({ pressed }) => [
        styles.button,
        outline && styles.buttonOutline,
        disabled && styles.buttonDisabled,
        pressed && styles.buttonPressed,
      ]}
    >
      <Text style={[styles.buttonText, outline && styles.buttonTextOutline]}>
        {label}
      </Text>
    </Pressable>
  );
}

export default function App() {
  // State được quản lý bằng useState()
  const [count, setCount] = useState(0);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Hello World – React Native 2026</Text>
      <Text style={styles.name}>{STUDENT_NAME}</Text>
      <Text style={styles.id}>MSSV: {STUDENT_ID}</Text>

      {/* Bonus: nhấn giữ con số để reset */}
      <Pressable onLongPress={() => setCount(0)}>
        <Text style={styles.count}>{count}</Text>
      </Pressable>
      <Text style={styles.hint}>Nhấn giữ con số để reset</Text>

      <View style={styles.row}>
        {/* Bonus: không cho giá trị âm */}
        <CounterButton
          label="−"
          disabled={count === 0}
          onPress={() => setCount((c) => Math.max(0, c - 1))}
        />
        <CounterButton label="Reset" outline onPress={() => setCount(0)} />
        <CounterButton label="+" onPress={() => setCount((c) => c + 1)} />
      </View>

      <StatusBar style="auto" />
    </View>
  );
}

const PRIMARY = '#6750A4';

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#fff',
    alignItems: 'center',
    justifyContent: 'center',
    padding: 24,
  },
  title: { fontSize: 26, fontWeight: 'bold', textAlign: 'center' },
  name: { fontSize: 18, marginTop: 8 },
  id: { fontSize: 16, color: '#555' },
  count: { fontSize: 96, fontWeight: 'bold', marginTop: 40 },
  hint: { fontSize: 12, color: '#777', marginBottom: 40 },
  row: { flexDirection: 'row', gap: 16 },
  button: {
    backgroundColor: PRIMARY,
    paddingVertical: 12,
    paddingHorizontal: 22,
    borderRadius: 24,
    minWidth: 64,
    alignItems: 'center',
  },
  buttonOutline: {
    backgroundColor: 'transparent',
    borderWidth: 1.5,
    borderColor: PRIMARY,
  },
  buttonDisabled: { opacity: 0.35 },
  buttonPressed: { opacity: 0.7 },
  buttonText: { color: '#fff', fontSize: 20, fontWeight: '600' },
  buttonTextOutline: { color: PRIMARY },
});